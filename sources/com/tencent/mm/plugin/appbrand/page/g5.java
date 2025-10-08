package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class g5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k5 f81580d;

    public g5(k5 k5Var) {
        this.f81580d = k5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w1 w1Var;
        k5 k5Var = this.f81580d;
        if (k5Var.f81712d && (w1Var = k5Var.f81713e.L) != null) {
            w1Var.cancel();
            k5Var.f81713e.L = null;
        }
        k5Var.f81709a.cancel();
    }
}
