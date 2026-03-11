import java.util.*;

class Reservation {
    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

class BookingService {
    private Map<String, Integer> inventory = new HashMap<>();
    private Map<String, Set<String>> allocatedRooms = new HashMap<>();
    private int roomCounter = 101;

    public void initializeInventory(String type, int count) {
        inventory.put(type, count);
        allocatedRooms.put(type, new HashSet<>());
    }

    public void processBookings(Queue<Reservation> requests) {
        System.out.println("--- Processing Booking Allocations ---");

        while (!requests.isEmpty()) {
            Reservation res = requests.poll();
            int available = inventory.getOrDefault(res.roomType, 0);

            if (available > 0) {
                String roomId = res.roomType.substring(0, 1) + "-" + (roomCounter++);

                // Set ensures this ID cannot be added twice
                allocatedRooms.get(res.roomType).add(roomId);

                // Immediate inventory synchronization
                inventory.put(res.roomType, available - 1);

                System.out.println("CONFIRMED: " + res.guestName + " assigned to " + roomId + " [" + res.roomType + "]");
            } else {
                System.out.println("REJECTED: No availability for " + res.guestName + " (" + res.roomType + ")");
            }
        }
    }
}

public class BookMyStayApp {
    public static void main(String[] args) {
        System.out.println("Book My Stay App - Version 6.0");
        System.out.println("---------------------------------------");

        BookingService service = new BookingService();
        service.initializeInventory("Single Room", 2);
        service.initializeInventory("Suite Room", 1);

        Queue<Reservation> requests = new LinkedList<>();
        requests.add(new Reservation("Alice", "Single Room"));
        requests.add(new Reservation("Bob", "Single Room"));
        requests.add(new Reservation("Charlie", "Single Room")); // Should be rejected (only 2 available)
        requests.add(new Reservation("David", "Suite Room"));

        service.processBookings(requests);
    }
}