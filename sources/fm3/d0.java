package fm3;

import c8.h0;

/* loaded from: classes15.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f231808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f231809e;

    public d0(e0 e0Var, y yVar) {
        this.f231808d = e0Var;
        this.f231809e = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e0 e0Var = this.f231808d;
        h0 h0Var = e0Var.f231812a;
        if (h0Var != null) {
            h0Var.l();
        }
        h0 h0Var2 = e0Var.f231812a;
        if (h0Var2 != null) {
            h0Var2.release();
        }
        y yVar = this.f231809e;
        if (yVar != null) {
            yVar.a();
        }
    }
}
