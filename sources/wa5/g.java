package wa5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes14.dex */
public final class g {

    /* renamed from: b */
    public static final long f390238b = h.a(0, 0);

    /* renamed from: c */
    public static final /* synthetic */ int f390239c = 0;

    /* renamed from: a */
    public final long f390240a;

    public /* synthetic */ g(long j16) {
        this.f390240a = j16;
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
        if (obj instanceof g) {
            return this.f390240a == ((g) obj).f390240a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f390240a);
    }

    public String toString() {
        return c(this.f390240a);
    }
}
