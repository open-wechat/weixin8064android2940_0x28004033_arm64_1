package rx.internal.util.unsafe;

/* loaded from: classes12.dex */
public final class Pow2 {
    private Pow2() {
        throw new IllegalStateException("No instances!");
    }

    public static boolean isPowerOfTwo(int i16) {
        return (i16 & (i16 + (-1))) == 0;
    }

    public static int roundToPowerOfTwo(int i16) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i16 - 1));
    }
}
