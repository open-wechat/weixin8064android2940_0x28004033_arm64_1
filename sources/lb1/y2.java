package lb1;

import wq4.c00;

/* loaded from: classes8.dex */
public final class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k3 f297326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c00 f297327e;

    public y2(k3 k3Var, c00 c00Var) {
        this.f297326d = k3Var;
        this.f297327e = c00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k3 k3Var = this.f297326d;
        c00 c00Var = this.f297327e;
        k3.b(k3Var, c00Var.f396018d, c00Var.f396019e, c00Var.f396020f, c00Var.f396022h, c00Var.f396023i);
    }
}
