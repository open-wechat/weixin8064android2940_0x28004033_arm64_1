package wa5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes14.dex */
public abstract class u {
    public static final long a(float f16, float f17) {
        long jFloatToIntBits = (Float.floatToIntBits(f17) & KeyboardMap.kValueMask) | (Float.floatToIntBits(f16) << 32);
        int i16 = t.f390265c;
        return jFloatToIntBits;
    }

    public static final long b(long j16) {
        return m.a(t.b(j16) / 2.0f, t.a(j16) / 2.0f);
    }
}
