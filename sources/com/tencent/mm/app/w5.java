package com.tencent.mm.app;

/* loaded from: classes11.dex */
public class w5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g6 f51228d;

    public w5(g6 g6Var) {
        this.f51228d = g6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b5.e("MicroMsg.StartupCostReporter", "[tomys] All activity was destroyed, next startup may be warm.", new Object[0]);
        g6 g6Var = this.f51228d;
        g6Var.f50815t = false;
        g6Var.f50814s = false;
    }
}
