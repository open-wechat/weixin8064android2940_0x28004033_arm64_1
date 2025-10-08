package o2;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public abstract class w1 {
    public static final long a(float f16, float f17) {
        long jFloatToIntBits = (Float.floatToIntBits(f17) & KeyboardMap.kValueMask) | (Float.floatToIntBits(f16) << 32);
        int i16 = v1.f316057b;
        return jFloatToIntBits;
    }

    public static final long b(long j16, long j17) {
        float fD = z1.k.d(j16);
        long j18 = v1.f316056a;
        if (!(j17 != j18)) {
            throw new IllegalStateException("ScaleFactor is unspecified".toString());
        }
        float fIntBitsToFloat = fD * Float.intBitsToFloat((int) (j17 >> 32));
        float fB = z1.k.b(j16);
        if (j17 != j18) {
            return z1.l.a(fIntBitsToFloat, fB * Float.intBitsToFloat((int) (j17 & KeyboardMap.kValueMask)));
        }
        throw new IllegalStateException("ScaleFactor is unspecified".toString());
    }
}
