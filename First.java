public class First{
    static boolean is_even(int n){
        return (n % 2 == 0) ? true : false;
    }
    public static void main(String[] args){
        int number = 4;
        System.out.println(is_even(number));
    }
}