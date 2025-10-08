package com.tencent.mm.app;

/* loaded from: classes11.dex */
public class v5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g6 f51224d;

    public v5(g6 g6Var) {
        this.f51224d = g6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b5.e("MicroMsg.StartupCostReporter", "[tomys] Switch out too long, skip report this time.", new Object[0]);
        this.f51224d.f50815t = true;
    }
}
