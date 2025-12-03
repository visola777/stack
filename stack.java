import java.util.Stack;

public class Example11 {
    public static void main(String[] args) {
        Stack<String> st = new Stack<>();
        st.push("A");
        st.push("B");
        st.push("C");
        System.out.println(st.pop());  // C
        System.out.println(st.peek()); // B
    }
}
