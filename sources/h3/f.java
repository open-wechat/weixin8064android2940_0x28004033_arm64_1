package h3;

/* loaded from: classes12.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f258616a;

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f258616a == ((f) obj).f258616a;
        }
        return false;
    }

    public int hashCode() {
        return Integer.hashCode(this.f258616a);
    }

    public String toString() {
        int i16 = this.f258616a;
        if (i16 == 1) {
            return "Left";
        }
        if (i16 == 2) {
            return "Right";
        }
        if (i16 == 3) {
            return "Center";
        }
        if (i16 == 4) {
            return "Justify";
        }
        if (i16 == 5) {
            return "Start";
        }
        return i16 == 6 ? "End" : "Invalid";
    }
}
