package androidx.lifecycle;

/* loaded from: classes11.dex */
final class SavedStateHandleController implements v {

    /* renamed from: d, reason: collision with root package name */
    public final String f7264d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7265e = false;

    /* renamed from: f, reason: collision with root package name */
    public final v0 f7266f;

    public SavedStateHandleController(String str, v0 v0Var) {
        this.f7264d = str;
        this.f7266f = v0Var;
    }

    public static void a(final h5.b bVar, final o oVar) {
        n nVarB = oVar.b();
        if (nVarB == n.INITIALIZED || nVarB.a(n.STARTED)) {
            bVar.c(w0.class);
        } else {
            oVar.a(new v() { // from class: androidx.lifecycle.SavedStateHandleController.1
                @Override // androidx.lifecycle.v
                public void onStateChanged(y yVar, m mVar) throws NoSuchMethodException, SecurityException {
                    if (mVar == m.ON_START) {
                        oVar.c(this);
                        bVar.c(w0.class);
                    }
                }
            });
        }
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y yVar, m mVar) {
        if (mVar == m.ON_DESTROY) {
            this.f7265e = false;
            yVar.getLifecycle().c(this);
        }
    }
}
