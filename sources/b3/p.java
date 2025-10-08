package b3;

/* loaded from: classes12.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f11478a;

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f11478a == ((p) obj).f11478a;
        }
        return false;
    }

    public int hashCode() {
        return Integer.hashCode(this.f11478a);
    }

    public String toString() {
        int i16 = this.f11478a;
        if (i16 == 0) {
            return "Normal";
        }
        return i16 == 1 ? "Italic" : "Invalid";
    }
}
