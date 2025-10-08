package w0;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public a2.g0 f387838a;

    /* renamed from: b, reason: collision with root package name */
    public a2.u f387839b;

    /* renamed from: c, reason: collision with root package name */
    public c2.c f387840c;

    /* renamed from: d, reason: collision with root package name */
    public a2.p0 f387841d;

    public c(a2.g0 g0Var, a2.u uVar, c2.c cVar, a2.p0 p0Var, int i16, kotlin.jvm.internal.i iVar) {
        g0Var = (i16 & 1) != 0 ? null : g0Var;
        uVar = (i16 & 2) != 0 ? null : uVar;
        cVar = (i16 & 4) != 0 ? null : cVar;
        p0Var = (i16 & 8) != 0 ? null : p0Var;
        this.f387838a = g0Var;
        this.f387839b = uVar;
        this.f387840c = cVar;
        this.f387841d = p0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f387838a, cVar.f387838a) && kotlin.jvm.internal.o.b(this.f387839b, cVar.f387839b) && kotlin.jvm.internal.o.b(this.f387840c, cVar.f387840c) && kotlin.jvm.internal.o.b(this.f387841d, cVar.f387841d);
    }

    public int hashCode() {
        a2.g0 g0Var = this.f387838a;
        int iHashCode = (g0Var == null ? 0 : g0Var.hashCode()) * 31;
        a2.u uVar = this.f387839b;
        int iHashCode2 = (iHashCode + (uVar == null ? 0 : uVar.hashCode())) * 31;
        c2.c cVar = this.f387840c;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        a2.p0 p0Var = this.f387841d;
        return iHashCode3 + (p0Var != null ? p0Var.hashCode() : 0);
    }

    public String toString() {
        return "BorderCache(imageBitmap=" + this.f387838a + ", canvas=" + this.f387839b + ", canvasDrawScope=" + this.f387840c + ", borderPath=" + this.f387841d + ')';
    }
}
