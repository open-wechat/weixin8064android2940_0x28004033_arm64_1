package q2;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public abstract class t {
    public static final long a(float f16, boolean z16) {
        return ((z16 ? 1L : 0L) & KeyboardMap.kValueMask) | (Float.floatToIntBits(f16) << 32);
    }
}
