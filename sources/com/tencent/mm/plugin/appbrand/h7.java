package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class h7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e7 f73838d;

    public h7(e7 e7Var) {
        this.f73838d = e7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h21.r rVarP;
        e7 e7Var = this.f73838d;
        if (e7Var.f73565h.q0() || (rVarP = e7Var.f73565h.P()) == null) {
            return;
        }
        e7Var.f73565h.f79172t2.onAppConfigGot(rVarP);
    }
}
