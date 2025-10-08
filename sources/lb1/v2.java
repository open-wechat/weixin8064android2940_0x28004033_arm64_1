package lb1;

import wq4.c00;

/* loaded from: classes8.dex */
public final class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k3 f297287d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c00 f297288e;

    public v2(k3 k3Var, c00 c00Var) {
        this.f297287d = k3Var;
        this.f297288e = c00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k3 k3Var = this.f297287d;
        c00 c00Var = this.f297288e;
        k3.b(k3Var, c00Var.f396018d, c00Var.f396019e, c00Var.f396020f, c00Var.f396022h, c00Var.f396023i);
    }
}
