package i3;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public abstract class x {
    public static final long a(float f16, float f17) {
        long jFloatToIntBits = (Float.floatToIntBits(f17) & KeyboardMap.kValueMask) | (Float.floatToIntBits(f16) << 32);
        int i16 = w.f266521c;
        return jFloatToIntBits;
    }
}
