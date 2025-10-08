package b1;

/* loaded from: classes12.dex */
public final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public final int f10594a;

    public b(int i16) {
        this.f10594a = i16;
        if (!(i16 > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            if (this.f10594a == ((b) obj).f10594a) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return -this.f10594a;
    }
}
