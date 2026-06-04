package LinkedList;

public class Linked_List_Cycle_141 {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public boolean hasCycle(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next; // move 1 step
            fast = fast.next.next; // move 2 steps

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        // Create nodes
        ListNode n1 = new ListNode(1);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(3);
        ListNode n4 = new ListNode(4);
        ListNode n5 = new ListNode(5);

        // Connect nodes
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        // List looks like: 1 -> 2 -> 3 -> 4 -> 5
        // Create cycle: 5 -> 2
        n5.next = n2;
        // what List looks like after creating cycle: 1 -> 2 -> 3 -> 4 -> 5-> 2 ->3 -> 4
        // -> 5

        Linked_List_Cycle_141 solution = new Linked_List_Cycle_141();

        System.out.println(solution.hasCycle(n1));
    }
}