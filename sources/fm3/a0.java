package fm3;

import c8.h0;

/* loaded from: classes15.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f231799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f231800e;

    public a0(e0 e0Var, y yVar) {
        this.f231799d = e0Var;
        this.f231800e = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e0 e0Var = this.f231799d;
        h0 h0Var = e0Var.f231812a;
        if (h0Var != null) {
            h0Var.l();
        }
        h0 h0Var2 = e0Var.f231812a;
        if (h0Var2 != null) {
            h0Var2.release();
        }
        y yVar = this.f231800e;
        if (yVar != null) {
            yVar.onCompletion();
        }
        if (yVar != null) {
            yVar.a();
        }
    }
}
