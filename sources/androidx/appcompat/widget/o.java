package androidx.appcompat.widget;

/* loaded from: classes12.dex */
public class o implements l0.f0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f5522d;

    public o(q qVar) {
        this.f5522d = qVar;
    }

    @Override // l0.f0
    public void a(l0.r rVar, boolean z16) {
        if (rVar instanceof l0.o0) {
            rVar.k().c(false);
        }
        l0.f0 f0Var = this.f5522d.f294860h;
        if (f0Var != null) {
            f0Var.a(rVar, z16);
        }
    }

    @Override // l0.f0
    public boolean d(l0.r rVar) {
        if (rVar == null) {
            return false;
        }
        int i16 = ((l0.o0) rVar).G.f294969d;
        q qVar = this.f5522d;
        qVar.F = i16;
        l0.f0 f0Var = qVar.f294860h;
        if (f0Var != null) {
            return f0Var.d(rVar);
        }
        return false;
    }
}
