package i3;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public abstract class r {
    public static final long a(int i16, int i17) {
        return (i17 & KeyboardMap.kValueMask) | (i16 << 32);
    }

    public static final long b(long j16) {
        return z1.l.a((int) (j16 >> 32), q.b(j16));
    }
}
