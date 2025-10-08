package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w0 f73733d;

    public v0(w0 w0Var) {
        this.f73733d = w0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.s("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "loadAlbum, only updateCustomViewInMMProcess", null);
        w0 w0Var = this.f73733d;
        c1 c1Var = w0Var.f73735a;
        c1Var.f87720d.G.putBoolean("onlyCover", c1Var.F);
        c1 c1Var2 = w0Var.f73735a;
        BallInfo ballInfo = c1Var2.f87720d;
        zh1.x xVar = c1Var2.f87724h;
        if (xVar != null) {
            xVar.W(ballInfo);
        }
    }
}
