package androidx.lifecycle;

/* loaded from: classes11.dex */
class LiveData$LifecycleBoundObserver extends f0 implements v {

    /* renamed from: h, reason: collision with root package name */
    public final y f7260h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g0 f7261i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveData$LifecycleBoundObserver(g0 g0Var, y yVar, k0 k0Var) {
        super(g0Var, k0Var);
        this.f7261i = g0Var;
        this.f7260h = yVar;
    }

    @Override // androidx.lifecycle.f0
    public void b() {
        this.f7260h.getLifecycle().c(this);
    }

    @Override // androidx.lifecycle.f0
    public boolean c(y yVar) {
        return this.f7260h == yVar;
    }

    @Override // androidx.lifecycle.f0
    public boolean d() {
        return this.f7260h.getLifecycle().b().a(n.STARTED);
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y yVar, m mVar) {
        y yVar2 = this.f7260h;
        n nVarB = yVar2.getLifecycle().b();
        if (nVarB == n.DESTROYED) {
            this.f7261i.removeObserver(this.f7298d);
            return;
        }
        n nVar = null;
        while (nVar != nVarB) {
            a(d());
            nVar = nVarB;
            nVarB = yVar2.getLifecycle().b();
        }
    }
}
