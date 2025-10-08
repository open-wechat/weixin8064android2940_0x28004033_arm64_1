package i3;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final long f266512a;

    static {
        new p(null);
    }

    public static final boolean a(long j16, long j17) {
        return j16 == j17;
    }

    public static final int b(long j16) {
        return (int) (j16 & KeyboardMap.kValueMask);
    }

    public static String c(long j16) {
        return ((int) (j16 >> 32)) + " x " + b(j16);
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f266512a == ((q) obj).f266512a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f266512a);
    }

    public String toString() {
        return c(this.f266512a);
    }
}
