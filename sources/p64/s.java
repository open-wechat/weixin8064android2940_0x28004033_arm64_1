package p64;

/* loaded from: classes5.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public boolean f325426a;

    /* renamed from: b, reason: collision with root package name */
    public s44.p1 f325427b;

    public s(boolean z16, s44.p1 p1Var, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        p1Var = (i16 & 2) != 0 ? null : p1Var;
        this.f325426a = z16;
        this.f325427b = p1Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f325426a == sVar.f325426a && kotlin.jvm.internal.o.b(this.f325427b, sVar.f325427b);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f325426a) * 31;
        s44.p1 p1Var = this.f325427b;
        return iHashCode + (p1Var == null ? 0 : p1Var.hashCode());
    }

    public String toString() {
        return "SquareRedDotResult(isShow=" + this.f325426a + ", durationData=" + this.f325427b + ')';
    }
}
