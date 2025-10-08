package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public class m4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v4 f84630d;

    public m4(v4 v4Var) {
        this.f84630d = v4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        v4 v4Var = this.f84630d;
        v4Var.R = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGameUILoadingSplash", "mCustomSplashScreenDelayTimeEnd", null);
        if (v4Var.Q) {
            v4.I(v4Var);
        }
    }
}
