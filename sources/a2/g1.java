package a2;

/* loaded from: classes12.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f717a;

    public static String a(int i16) {
        if (i16 == 0) {
            return "Miter";
        }
        if (i16 == 1) {
            return "Round";
        }
        return i16 == 2 ? "Bevel" : "Unknown";
    }

    public boolean equals(Object obj) {
        if (obj instanceof g1) {
            return this.f717a == ((g1) obj).f717a;
        }
        return false;
    }

    public int hashCode() {
        return Integer.hashCode(this.f717a);
    }

    public String toString() {
        return a(this.f717a);
    }
}
