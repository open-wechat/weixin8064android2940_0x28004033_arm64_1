package u0;

/* loaded from: classes12.dex */
public final class p1 {

    /* renamed from: a, reason: collision with root package name */
    public final b1 f368644a;

    /* renamed from: b, reason: collision with root package name */
    public final i1 f368645b;

    /* renamed from: c, reason: collision with root package name */
    public final r f368646c;

    public p1(b1 b1Var, i1 i1Var, r rVar, g1 g1Var) {
        this.f368644a = b1Var;
        this.f368645b = i1Var;
        this.f368646c = rVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return kotlin.jvm.internal.o.b(this.f368644a, p1Var.f368644a) && kotlin.jvm.internal.o.b(this.f368645b, p1Var.f368645b) && kotlin.jvm.internal.o.b(this.f368646c, p1Var.f368646c) && kotlin.jvm.internal.o.b(null, null);
    }

    public int hashCode() {
        b1 b1Var = this.f368644a;
        int iHashCode = (b1Var == null ? 0 : b1Var.hashCode()) * 31;
        i1 i1Var = this.f368645b;
        int iHashCode2 = (iHashCode + (i1Var == null ? 0 : i1Var.hashCode())) * 31;
        r rVar = this.f368646c;
        return ((iHashCode2 + (rVar == null ? 0 : rVar.hashCode())) * 31) + 0;
    }

    public String toString() {
        return "TransitionData(fade=" + this.f368644a + ", slide=" + this.f368645b + ", changeSize=" + this.f368646c + ", scale=null)";
    }

    public /* synthetic */ p1(b1 b1Var, i1 i1Var, r rVar, g1 g1Var, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? null : b1Var, (i16 & 2) != 0 ? null : i1Var, (i16 & 4) != 0 ? null : rVar, (i16 & 8) != 0 ? null : g1Var);
    }
}
