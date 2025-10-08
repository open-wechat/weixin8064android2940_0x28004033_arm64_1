package ri0;

/* loaded from: classes13.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f346150d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f346151e;

    public f(j0 j0Var, boolean z16) {
        this.f346150d = j0Var;
        this.f346151e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vh0.f fVar;
        um0.h hVarL = um0.g.l(um0.i.f374260a, null, null, 1, 1, null, 16, null);
        j0 j0Var = this.f346150d;
        j0Var.f346178i = hVarL;
        vh0.i iVar = j0Var.f346183q;
        boolean z16 = (iVar == null || (fVar = iVar.f381706d) == null) ? false : fVar.f381678c;
        j0Var.f346182p = j0Var.h(z16, this.f346151e, j0Var.f346173d);
        j1 j1Var = j0Var.f346182p;
        kotlin.jvm.internal.o.d(j1Var);
        j0Var.u(j1Var, z16);
    }
}
