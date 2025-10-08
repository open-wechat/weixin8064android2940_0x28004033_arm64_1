package com.tencent.mapsdk.internal;

/* loaded from: classes11.dex */
public final class jj {
    public static double a(long j16, float f16) {
        float f17 = j16 / 5000.0f;
        return ((-f16) * f17 * (f17 - 2.0f)) + 0.0f;
    }

    private static double b(long j16, float f16, float f17, long j17) {
        float f18 = j16 / j17;
        return (f17 * f18 * f18) + f16;
    }

    private static double c(long j16, float f16, float f17, long j17) {
        float f18;
        float f19;
        long j18 = (long) (j16 / (j17 / 2.0f));
        if (j18 < 1) {
            f19 = j18;
            f18 = (f17 / 2.0f) * f19;
        } else {
            f18 = (-f17) / 2.0f;
            long j19 = j18 - 1;
            f19 = (j19 * (j19 - 2)) - 1;
        }
        return (f18 * f19) + f16;
    }

    private static double d(long j16, float f16, float f17, long j17) {
        return (f17 * Math.pow(j16 / j17, 3.0d)) + f16;
    }

    private static double e(long j16, float f16, float f17, long j17) {
        return (f17 * (Math.pow((j16 / j17) - 1.0f, 3.0d) + 1.0d)) + f16;
    }

    private static double f(long j16, float f16, float f17, long j17) {
        double d16;
        double dPow;
        long j18 = j16 / (j17 / 2);
        if (j18 < 1) {
            d16 = f17 / 2.0f;
            dPow = Math.pow(j18, 3.0d);
        } else {
            d16 = f17 / 2.0f;
            dPow = Math.pow(j18 - 2, 3.0d) + 2.0d;
        }
        return (d16 * dPow) + f16;
    }

    private static double g(long j16, float f16, float f17, long j17) {
        float f18 = j16 / j17;
        return (f17 * f18 * f18 * f18 * f18) + f16;
    }

    private static double h(long j16, float f16, float f17, long j17) {
        float f18 = j16 / (j17 - 1);
        return ((-f17) * ((((f18 * f18) * f18) * f18) - 1.0f)) + f16;
    }

    private static double i(long j16, float f16, float f17, long j17) {
        float f18;
        float f19;
        long j18 = j16 / (j17 / 2);
        if (j18 < 1) {
            f19 = j18;
            f18 = (f17 / 2.0f) * f19 * f19 * f19;
        } else {
            f18 = (-f17) / 2.0f;
            long j19 = j18 - 2;
            f19 = (((j19 * j19) * j19) * j19) - 2;
        }
        return (f18 * f19) + f16;
    }

    private static double j(long j16, float f16, float f17, long j17) {
        float f18 = j16 / j17;
        return (f17 * f18 * f18 * f18 * f18 * f18) + f16;
    }

    private static double k(long j16, float f16, float f17, long j17) {
        long j18 = (j16 / j17) - 1;
        return (f17 * ((j18 * j18 * j18 * j18 * j18) + 1)) + f16;
    }

    private static double l(long j16, float f16, float f17, long j17) {
        float f18;
        float f19;
        long j18 = j16 / (j17 / 2);
        if (j18 < 1) {
            f19 = j18;
            f18 = (f17 / 2.0f) * f19 * f19 * f19 * f19;
        } else {
            f18 = f17 / 2.0f;
            long j19 = j18 - 2;
            f19 = (j19 * j19 * j19 * j19 * j19) + 2;
        }
        return (f18 * f19) + f16;
    }

    private static double m(long j16, float f16, float f17, long j17) {
        return (f17 * (1.0d - Math.cos((j16 / j17) * 1.5707963267948966d))) + f16;
    }

    private static double n(long j16, float f16, float f17, long j17) {
        return (f17 * Math.sin((j16 / j17) * 1.5707963267948966d)) + f16;
    }

    private static double o(long j16, float f16, float f17, long j17) {
        return ((f17 / 2.0f) * (1.0d - Math.cos((j16 * 3.141592653589793d) / j17))) + f16;
    }

    private static double p(long j16, float f16, float f17, long j17) {
        return (f17 * Math.pow(2.0d, ((j16 / j17) - 1) * 10)) + f16;
    }

    private static double q(long j16, float f16, float f17, long j17) {
        return (f17 * ((-Math.pow(2.0d, (j16 * (-10)) / j17)) + 1.0d)) + f16;
    }

    private static double r(long j16, float f16, float f17, long j17) {
        long j18 = j16 / j17;
        return (f17 * (1.0d - Math.sqrt(1 - (j18 * j18)))) + f16;
    }

    private static double s(long j16, float f16, float f17, long j17) {
        long j18 = j16 / (j17 - 1);
        return (f17 * Math.sqrt(1 - (j18 * j18))) + f16;
    }

    private static double t(long j16, float f16, float f17, long j17) {
        long j18 = j16 / (j17 / 2);
        if (j18 < 1) {
            return ((f17 / 2.0f) * (1.0d - Math.sqrt(1 - (j18 * j18)))) + f16;
        }
        long j19 = j18 - 2;
        return ((f17 / 2.0f) * (Math.sqrt(1 - (j19 * j19)) + 1.0d)) + f16;
    }

    private static double u(long j16, float f16, float f17, long j17) {
        float f18;
        long j18;
        long j19 = j16 / (j17 / 2);
        if (j19 < 1) {
            f18 = f17 / 2.0f;
            j18 = j19 * j19 * ((j19 * 4) - 3);
        } else {
            f18 = f17 / 2.0f;
            long j26 = j19 - 2;
            j18 = (j26 * j26 * ((j26 * 4) + 3)) + 2;
        }
        return (f18 * j18) + f16;
    }

    private static double v(long j16, float f16, float f17, long j17) {
        float f18 = j16 / j17;
        return (f17 * f18 * f18 * ((r0 * 21) - 20)) + f16;
    }

    private static double w(long j16, float f16, float f17, long j17) {
        long j18 = (j16 / j17) - 1;
        return (f17 * ((j18 * j18 * ((j18 * 21) + 20)) + 1)) + f16;
    }

    public static double a(long j16, float f16, float f17, long j17) {
        return ((f17 * j16) / j17) + f16;
    }
}
