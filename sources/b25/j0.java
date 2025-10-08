package b25;

/* loaded from: classes3.dex */
public final class j0 implements a25.m {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f11410a;

    public j0(boolean z16) {
        this.f11410a = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j0) && this.f11410a == ((j0) obj).f11410a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f11410a);
    }

    public String toString() {
        return "ImageOCRHelperBindData(hideButton=" + this.f11410a + ')';
    }
}
