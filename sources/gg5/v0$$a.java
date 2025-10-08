package gg5;

/* loaded from: classes6.dex */
public final /* synthetic */ class v0$$a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v0 f247083d;

    /* renamed from: e */
    public final /* synthetic */ Object f247084e;

    public /* synthetic */ v0$$a(v0 v0Var, Object obj) {
        this.f247083d = v0Var;
        this.f247084e = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v0 v0Var = this.f247083d;
        Object obj = this.f247084e;
        if (v0Var.f247081d.get()) {
            v0Var.f(obj);
        } else {
            v0Var.g(obj);
        }
        v0Var.f247080c = 2;
    }
}
