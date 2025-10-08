package h3;

/* loaded from: classes12.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f258621a;

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f258621a == ((h) obj).f258621a;
        }
        return false;
    }

    public int hashCode() {
        return Integer.hashCode(this.f258621a);
    }

    public String toString() {
        int i16 = this.f258621a;
        if (i16 == 1) {
            return "Ltr";
        }
        if (i16 == 2) {
            return "Rtl";
        }
        if (i16 == 3) {
            return "Content";
        }
        if (i16 == 4) {
            return "ContentOrLtr";
        }
        return i16 == 5 ? "ContentOrRtl" : "Invalid";
    }
}
