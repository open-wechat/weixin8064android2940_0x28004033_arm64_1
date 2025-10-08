package u2;

/* loaded from: classes12.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f369020a;

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f369020a == ((h) obj).f369020a;
        }
        return false;
    }

    public int hashCode() {
        return Integer.hashCode(this.f369020a);
    }

    public String toString() {
        int i16 = this.f369020a;
        if (i16 == 0) {
            return "Button";
        }
        if (i16 == 1) {
            return "Checkbox";
        }
        if (i16 == 2) {
            return "Switch";
        }
        if (i16 == 3) {
            return "RadioButton";
        }
        if (i16 == 4) {
            return "Tab";
        }
        return i16 == 5 ? "Image" : "Unknown";
    }
}
