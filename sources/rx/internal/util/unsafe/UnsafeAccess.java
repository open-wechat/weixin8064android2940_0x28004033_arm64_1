package rx.internal.util.unsafe;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes14.dex */
public final class UnsafeAccess {
    private static final boolean DISABLED_BY_USER;
    public static final Unsafe UNSAFE;

    static {
        DISABLED_BY_USER = System.getProperty("rx.unsafe-disable") != null;
        Unsafe unsafe = null;
        try {
            Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            unsafe = (Unsafe) declaredField.get(null);
        } catch (Throwable unused) {
        }
        UNSAFE = unsafe;
    }

    private UnsafeAccess() {
        throw new IllegalStateException("No instances!");
    }

    public static long addressOf(Class<?> cls, String str) throws NoSuchFieldException {
        try {
            return UNSAFE.objectFieldOffset(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e16) {
            InternalError internalError = new InternalError();
            internalError.initCause(e16);
            throw internalError;
        }
    }

    public static boolean compareAndSwapInt(Object obj, long j16, int i16, int i17) {
        return UNSAFE.compareAndSwapInt(obj, j16, i16, i17);
    }

    public static int getAndAddInt(Object obj, long j16, int i16) {
        Unsafe unsafe;
        int intVolatile;
        do {
            unsafe = UNSAFE;
            intVolatile = unsafe.getIntVolatile(obj, j16);
        } while (!unsafe.compareAndSwapInt(obj, j16, intVolatile, intVolatile + i16));
        return intVolatile;
    }

    public static int getAndIncrementInt(Object obj, long j16) {
        Unsafe unsafe;
        int intVolatile;
        do {
            unsafe = UNSAFE;
            intVolatile = unsafe.getIntVolatile(obj, j16);
        } while (!unsafe.compareAndSwapInt(obj, j16, intVolatile, intVolatile + 1));
        return intVolatile;
    }

    public static int getAndSetInt(Object obj, long j16, int i16) {
        Unsafe unsafe;
        int intVolatile;
        do {
            unsafe = UNSAFE;
            intVolatile = unsafe.getIntVolatile(obj, j16);
        } while (!unsafe.compareAndSwapInt(obj, j16, intVolatile, i16));
        return intVolatile;
    }

    public static boolean isUnsafeAvailable() {
        return (UNSAFE == null || DISABLED_BY_USER) ? false : true;
    }
}
