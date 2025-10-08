package i3;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    public static final long f266505b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f266506c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f266507a;

    static {
        new l(null);
        f266505b = n.a(0, 0);
    }

    public static long a(long j16, int i16, int i17, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i16 = (int) (j16 >> 32);
        }
        if ((i18 & 2) != 0) {
            i17 = b(j16);
        }
        return n.a(i16, i17);
    }

    public static final int b(long j16) {
        return (int) (j16 & KeyboardMap.kValueMask);
    }

    public static String c(long j16) {
        return "(" + ((int) (j16 >> 32)) + ", " + b(j16) + ')';
    }

    public boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f266507a == ((m) obj).f266507a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f266507a);
    }

    public String toString() {
        return c(this.f266507a);
    }
}
