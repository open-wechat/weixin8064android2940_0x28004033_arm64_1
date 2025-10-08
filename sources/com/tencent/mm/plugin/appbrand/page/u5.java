package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class u5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f82032d;

    public u5(p5 p5Var) {
        this.f82032d = p5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 p5Var = this.f82032d;
        if (!p5Var.isRunning()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPageView", "onInitReady but not running, return, appId[%s] url[%s]", p5Var.getAppId(), p5Var.e1());
            return;
        }
        wd1.g2 g2VarW = p5Var.getRuntime().W();
        ((t0.d) ((wd1.c0) g2VarW).f390603q).add(p5Var.f81872l1);
        if (p5Var.Y0() != null) {
            p5Var.Y0().z();
        }
        p5Var.E1();
        p5Var.o0();
    }
}
