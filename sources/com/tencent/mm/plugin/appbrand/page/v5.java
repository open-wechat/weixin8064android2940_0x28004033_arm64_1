package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes6.dex */
public class v5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f82064d;

    public v5(p5 p5Var) {
        this.f82064d = p5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 p5Var = this.f82064d;
        if (p5Var.H == null) {
            return;
        }
        p5Var.K0(false);
        p5Var.H.setFullscreenMode(false);
    }
}
