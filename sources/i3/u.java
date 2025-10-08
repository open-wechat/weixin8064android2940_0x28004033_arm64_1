package i3;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public abstract class u {
    public static final long a(double d16) {
        return d(4294967296L, (float) d16);
    }

    public static final long b(int i16) {
        return d(4294967296L, i16);
    }

    public static final boolean c(long j16) {
        v[] vVarArr = t.f266516b;
        return (j16 & 1095216660480L) == 0;
    }

    public static final long d(long j16, float f16) {
        long jFloatToIntBits = j16 | (Float.floatToIntBits(f16) & KeyboardMap.kValueMask);
        v[] vVarArr = t.f266516b;
        return jFloatToIntBits;
    }
}
