package wa5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes14.dex */
public abstract class d {
    public static final long a(int i16, int i17) {
        long j16 = (i17 & KeyboardMap.kValueMask) | (i16 << 32);
        int i18 = c.f390231c;
        return j16;
    }

    public static final String b(long j16) {
        StringBuilder sb6 = new StringBuilder();
        int i16 = c.f390231c;
        sb6.append((int) (j16 >> 32));
        sb6.append('x');
        sb6.append(c.a(j16));
        return sb6.toString();
    }
}
