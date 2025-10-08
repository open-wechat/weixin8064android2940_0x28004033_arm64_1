package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f131510d;

    public o0(x0 x0Var) {
        this.f131510d = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        x0 x0Var = this.f131510d;
        x0Var.getClass();
        m2.j("MicroMsg.GameWebPage", "continueBackground, __Time__, time: %d", Long.valueOf(System.currentTimeMillis()));
        x0Var.T1 += System.currentTimeMillis() - x0Var.U1;
        x0Var.U1 = System.currentTimeMillis();
    }
}
