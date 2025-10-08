package fi5;

/* loaded from: classes8.dex */
public abstract class d extends c {
    public static final int a(double d16) {
        if (Double.isNaN(d16)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d16 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d16 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d16);
    }

    public static final int b(float f16) {
        if (Float.isNaN(f16)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f16);
    }

    public static final long c(double d16) {
        if (Double.isNaN(d16)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d16);
    }

    public static final long d(float f16) {
        return c(f16);
    }
}
