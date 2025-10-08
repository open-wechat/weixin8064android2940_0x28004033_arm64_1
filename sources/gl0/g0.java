package gl0;

/* loaded from: classes11.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f254097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f254098e;

    public g0(j0 j0Var, String str) {
        this.f254097d = j0Var;
        this.f254098e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j0 j0Var = this.f254097d;
        if (wg.t.f391875k == null) {
            synchronized ("Matrix.battery.LifeCycle") {
                if (wg.t.f391875k == null) {
                    throw new IllegalStateException("Call #init() first!".toString());
                }
            }
        }
        wg.t tVar = wg.t.f391875k;
        kotlin.jvm.internal.o.d(tVar);
        wg.c cVarC = tVar.c();
        String it = this.f254098e;
        kotlin.jvm.internal.o.f(it, "$it");
        j0Var.j(cVarC, it);
    }
}
