package x3;

import android.graphics.Color;

/* loaded from: classes11.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f419666a = new ThreadLocal();

    public static void a(int i16, int i17, int i18, float[] fArr) {
        float f16;
        float fAbs;
        float f17 = i16 / 255.0f;
        float f18 = i17 / 255.0f;
        float f19 = i18 / 255.0f;
        float fMax = Math.max(f17, Math.max(f18, f19));
        float fMin = Math.min(f17, Math.min(f18, f19));
        float f26 = fMax - fMin;
        float f27 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            f16 = 0.0f;
            fAbs = 0.0f;
        } else {
            f16 = fMax == f17 ? ((f18 - f19) / f26) % 6.0f : fMax == f18 ? ((f19 - f17) / f26) + 2.0f : 4.0f + ((f17 - f18) / f26);
            fAbs = f26 / (1.0f - Math.abs((2.0f * f27) - 1.0f));
        }
        float f28 = (f16 * 60.0f) % 360.0f;
        if (f28 < 0.0f) {
            f28 += 360.0f;
        }
        fArr[0] = f28 < 0.0f ? 0.0f : Math.min(f28, 360.0f);
        fArr[1] = fAbs < 0.0f ? 0.0f : Math.min(fAbs, 1.0f);
        fArr[2] = f27 >= 0.0f ? Math.min(f27, 1.0f) : 0.0f;
    }

    public static int b(double d16, double d17, double d18) {
        double d19 = (((3.2406d * d16) + ((-1.5372d) * d17)) + ((-0.4986d) * d18)) / 100.0d;
        double d26 = ((((-0.9689d) * d16) + (1.8758d * d17)) + (0.0415d * d18)) / 100.0d;
        double d27 = (((0.0557d * d16) + ((-0.204d) * d17)) + (1.057d * d18)) / 100.0d;
        return Color.rgb(h((int) Math.round((d19 > 0.0031308d ? (Math.pow(d19, 0.4166666666666667d) * 1.055d) - 0.055d : d19 * 12.92d) * 255.0d), 0, 255), h((int) Math.round((d26 > 0.0031308d ? (Math.pow(d26, 0.4166666666666667d) * 1.055d) - 0.055d : d26 * 12.92d) * 255.0d), 0, 255), h((int) Math.round((d27 > 0.0031308d ? (Math.pow(d27, 0.4166666666666667d) * 1.055d) - 0.055d : d27 * 12.92d) * 255.0d), 0, 255));
    }

    public static int c(int i16, int i17, float f16) {
        float f17 = 1.0f - f16;
        return Color.argb((int) ((Color.alpha(i16) * f17) + (Color.alpha(i17) * f16)), (int) ((Color.red(i16) * f17) + (Color.red(i17) * f16)), (int) ((Color.green(i16) * f17) + (Color.green(i17) * f16)), (int) ((Color.blue(i16) * f17) + (Color.blue(i17) * f16)));
    }

    public static double d(int i16, int i17) {
        if (Color.alpha(i17) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i17));
        }
        if (Color.alpha(i16) < 255) {
            i16 = g(i16, i17);
        }
        double dE = e(i16) + 0.05d;
        double dE2 = e(i17) + 0.05d;
        return Math.max(dE, dE2) / Math.min(dE, dE2);
    }

    public static double e(int i16) {
        ThreadLocal threadLocal = f419666a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i16);
        int iGreen = Color.green(i16);
        int iBlue = Color.blue(i16);
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d16 = iRed / 255.0d;
        double dPow = d16 < 0.04045d ? d16 / 12.92d : Math.pow((d16 + 0.055d) / 1.055d, 2.4d);
        double d17 = iGreen / 255.0d;
        double dPow2 = d17 < 0.04045d ? d17 / 12.92d : Math.pow((d17 + 0.055d) / 1.055d, 2.4d);
        double d18 = iBlue / 255.0d;
        double dPow3 = d18 < 0.04045d ? d18 / 12.92d : Math.pow((d18 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.4124d * dPow) + (0.3576d * dPow2) + (0.1805d * dPow3)) * 100.0d;
        double d19 = ((0.2126d * dPow) + (0.7152d * dPow2) + (0.0722d * dPow3)) * 100.0d;
        dArr[1] = d19;
        dArr[2] = ((dPow * 0.0193d) + (dPow2 * 0.1192d) + (dPow3 * 0.9505d)) * 100.0d;
        return d19 / 100.0d;
    }

    public static int f(int i16, int i17, float f16) {
        int i18 = 255;
        if (Color.alpha(i17) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i17));
        }
        double d16 = f16;
        if (d(i(i16, 255), i17) < d16) {
            return -1;
        }
        int i19 = 0;
        for (int i26 = 0; i26 <= 10 && i18 - i19 > 1; i26++) {
            int i27 = (i19 + i18) / 2;
            if (d(i(i16, i27), i17) < d16) {
                i19 = i27;
            } else {
                i18 = i27;
            }
        }
        return i18;
    }

    public static int g(int i16, int i17) {
        int iAlpha = Color.alpha(i17);
        int iAlpha2 = Color.alpha(i16);
        int i18 = 255 - iAlpha2;
        int i19 = 255 - (((255 - iAlpha) * i18) / 255);
        return Color.argb(i19, i19 == 0 ? 0 : (((Color.red(i16) * 255) * iAlpha2) + ((Color.red(i17) * iAlpha) * i18)) / (i19 * 255), i19 == 0 ? 0 : (((Color.green(i16) * 255) * iAlpha2) + ((Color.green(i17) * iAlpha) * i18)) / (i19 * 255), i19 != 0 ? (((Color.blue(i16) * 255) * iAlpha2) + ((Color.blue(i17) * iAlpha) * i18)) / (i19 * 255) : 0);
    }

    public static int h(int i16, int i17, int i18) {
        return i16 < i17 ? i17 : Math.min(i16, i18);
    }

    public static int i(int i16, int i17) {
        if (i17 < 0 || i17 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i16 & 16777215) | (i17 << 24);
    }
}
