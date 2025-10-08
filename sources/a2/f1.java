package a2;

/* loaded from: classes12.dex */
public final class f1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f712a;

    public static String a(int i16) {
        if (i16 == 0) {
            return "Butt";
        }
        if (i16 == 1) {
            return "Round";
        }
        return i16 == 2 ? "Square" : "Unknown";
    }

    public boolean equals(Object obj) {
        if (obj instanceof f1) {
            return this.f712a == ((f1) obj).f712a;
        }
        return false;
    }

    public int hashCode() {
        return Integer.hashCode(this.f712a);
    }

    public String toString() {
        return a(this.f712a);
    }
}
