package qe0;

/* loaded from: classes3.dex */
public final class c1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f335850a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f335851b;

    public c1(int i16, boolean z16) {
        this.f335850a = i16;
        this.f335851b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return this.f335850a == c1Var.f335850a && this.f335851b == c1Var.f335851b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f335850a) * 31) + Boolean.hashCode(this.f335851b);
    }

    public String toString() {
        return "ViewState(viewId=" + this.f335850a + ", isShow=" + this.f335851b + ')';
    }
}
