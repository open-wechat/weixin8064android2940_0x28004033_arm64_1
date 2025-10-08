package wa5;

import android.os.Looper;

/* loaded from: classes14.dex */
public abstract class b {
    public static final boolean a(float f16, float f17, float f18, int i16) {
        return c(Math.abs(f16 - f17), i16) <= f18;
    }

    public static final float b(float f16) {
        if (f16 == -0.0f) {
            return 0.0f;
        }
        return f16;
    }

    public static final float c(float f16, int i16) {
        if (Float.isNaN(f16)) {
            return f16;
        }
        double dPow = Math.pow(10.0d, i16);
        return (float) (Math.rint(f16 * dPow) / dPow);
    }

    public static final void d() {
        if (!kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("This method must be executed in the UI thread".toString());
        }
    }

    public static final String e(float f16, int i16) {
        int iMax = Math.max(i16, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f17 = f16 * fPow;
        int i17 = (int) f17;
        if (f17 - i17 >= 0.5f) {
            i17++;
        }
        float f18 = i17 / fPow;
        return iMax > 0 ? String.valueOf(f18) : String.valueOf((int) f18);
    }
}
