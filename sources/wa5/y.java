package wa5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes14.dex */
public final class y {

    /* renamed from: b */
    public static final x f390273b = new x(null);

    /* renamed from: a */
    public final long f390274a;

    static {
        a0.a(0.5f, 0.5f);
    }

    public /* synthetic */ y(long j16) {
        this.f390274a = j16;
    }

    public static final boolean a(long j16, long j17) {
        return j16 == j17;
    }

    public static String b(long j16) {
        return "TransformOriginCompat(" + b.c(Float.intBitsToFloat((int) (j16 >> 32)), 2) + ", " + b.c(Float.intBitsToFloat((int) (j16 & KeyboardMap.kValueMask)), 2) + "))";
    }

    public boolean equals(Object obj) {
        if (obj instanceof y) {
            return this.f390274a == ((y) obj).f390274a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f390274a);
    }

    public String toString() {
        return b(this.f390274a);
    }
}
