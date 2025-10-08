package vd4;

/* loaded from: classes12.dex */
public final class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f381034d;

    public i1(p1 p1Var) {
        this.f381034d = p1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var;
        p1 p1Var = this.f381034d;
        boolean z16 = true;
        if (p1Var.f381092f) {
            vn.e eVar = vn.v1.f384934b;
            if (eVar.f384772e != 1 && eVar.f384773f != 1) {
                return;
            }
        }
        pd4.a aVar = p1Var.f381089c;
        if (kotlin.jvm.internal.o.b(aVar != null ? Boolean.valueOf(((rd4.a) aVar).f344468j) : null, Boolean.TRUE)) {
            return;
        }
        pd4.a aVar2 = p1Var.f381089c;
        if (aVar2 != null) {
            if (!(aVar2 != null ? ((rd4.a) aVar2).f344459a : true)) {
                z16 = false;
            }
        }
        x1 x1Var = p1Var.f381093g;
        if (x1Var == null || (c0Var = x1Var.f381147b) == null) {
            return;
        }
        p1.a(p1Var, c0Var, z16);
    }
}
