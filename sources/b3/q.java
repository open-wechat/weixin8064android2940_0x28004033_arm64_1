package b3;

/* loaded from: classes12.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final int f11479a;

    public static String a(int i16) {
        if (i16 == 0) {
            return "None";
        }
        if (i16 == 1) {
            return "All";
        }
        if (i16 == 2) {
            return "Weight";
        }
        return i16 == 3 ? "Style" : "Invalid";
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f11479a == ((q) obj).f11479a;
        }
        return false;
    }

    public int hashCode() {
        return Integer.hashCode(this.f11479a);
    }

    public String toString() {
        return a(this.f11479a);
    }
}
