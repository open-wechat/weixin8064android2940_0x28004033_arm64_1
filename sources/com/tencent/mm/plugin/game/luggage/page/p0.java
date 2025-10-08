package com.tencent.mm.plugin.game.luggage.page;

import java.io.IOException;

/* loaded from: classes6.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f131512d;

    public p0(x0 x0Var) {
        this.f131512d = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        x0 x0Var = this.f131512d;
        x0Var.getClass();
        x0Var.f172146p.evaluateJavascript(zc1.h.e("game_performance.js"), new r0(x0Var, System.currentTimeMillis()));
    }
}
