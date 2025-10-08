package b25;

/* loaded from: classes3.dex */
public final class k0 implements a25.m {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f11412a;

    public k0(boolean z16) {
        this.f11412a = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && this.f11412a == ((k0) obj).f11412a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f11412a);
    }

    public String toString() {
        return "ImageScanData(hideButton=" + this.f11412a + ')';
    }
}
