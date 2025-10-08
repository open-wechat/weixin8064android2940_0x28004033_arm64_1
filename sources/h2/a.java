package h2;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f258080a;

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f258080a == ((a) obj).f258080a;
        }
        return false;
    }

    public int hashCode() {
        return Integer.hashCode(this.f258080a);
    }

    public String toString() {
        int i16 = this.f258080a;
        if (i16 == 1) {
            return "Touch";
        }
        return i16 == 2 ? "Keyboard" : "Error";
    }
}
