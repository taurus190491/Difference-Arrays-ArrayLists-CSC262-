import java.util.Arrays;
import java.util.ArrayList;

/**
    The purpose of this program is to demonstrate the difference between
    arrays and array lists in Java.
*/

public class Arrays_And_Array_Lists 
{
    public static void main(String[] args)
    {
        /*
            Intro statement.
        */
        
        System.out.println("The purpose of this program is to demonstrate the differences between arrays and array lists.");
        System.out.println();

        /* ------------ ARRAY DEMONSTRATION ------------ */

        /*
            Creating two empty arrays of different types with a size of 5.
        */
        
        final int MAX = 5; // Size of both arrays is constant.
        int[] integers = new int[MAX]; // "new arr[]" method required when initializing an array with no values.
        String[] strings = new String[MAX];

        /*
            Store values in each array. Storing values is as easy as using
            the name of the array and index number you want to store the
            value in.
        */
        
        integers[0] = 5;
        integers[1] = 10;
        integers[2] = 15;
        integers[3] = 20;
        integers[4] = 25;

        strings[0] = "Hello";
        strings[1] = "my";
        strings[2] = "name";
        strings[3] = "is";
        strings[4] = "Bob";

        /*
            You can display the contents of the arrays using for loops.
        */
        
        System.out.println("----- The following are the contents of the array of integers using \"for\" loops: -----");
        
        for (int i = 0; i < MAX; i++)
        {
            System.out.print(integers[i]); // pipe symbol included to separate values.
            System.out.print(" | ");
        }
        System.out.println();
        for (int i = 0; i < 5;i++)
        {
            System.out.print(strings[i]); // pipe symbol included to separate values.
            System.out.print(" | ");
        }
        System.out.println();
        System.out.println();

        /*
            The easier way to display the contents of an array is just to
            use a helper. The following takes the values from the array
            then creates a string based on those values.
        */
        
        System.out.println("------- The following are the same arrays, but using a different method to display the contents.");
        System.out.println(Arrays.toString(integers));
        System.out.println(Arrays.toString(strings));
        System.out.println();
        System.out.println();
        
        /*
            NOTE: attempting to add a value to an array using an index that doesn't 
            exist will result in the value not being stored.
        */

        /* ------------ ARRAY LIST DEMONSTRATION ------------ */

        /* 
            Create a new array list. Since array lists are dynamic, we don't specify the size.
        */

        ArrayList<Integer> ints = new ArrayList<>();

        /*
            Add "integer objects" to the array list. Notice how this is similar to vectors in C++.
            In C++, to add values to a vector, you use a member function such as "vector.push_back();"
        */

        ints.add(10);
        ints.add(20);
        ints.add(30);
        ints.add(9000);

        /*
            Unlike arrays, you only need to call the name of the array list itself in a print call.
        */

        System.out.println("----- The following are the contents of the array list: -----");
        System.out.println(ints);


    }
    
}
