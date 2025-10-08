package v45;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f378340a;

    /* renamed from: b, reason: collision with root package name */
    public final int f378341b;

    public a(int i16, int i17) {
        this.f378340a = i16;
        this.f378341b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f378340a == aVar.f378340a && this.f378341b == aVar.f378341b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f378340a) * 31) + Integer.hashCode(this.f378341b);
    }

    public String toString() {
        return "ViewRootImplWindowInfo(privateFlags=" + this.f378340a + ", insetsFlagAppearance=" + this.f378341b + ')';
    }
}
