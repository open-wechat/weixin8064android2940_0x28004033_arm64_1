package com.tencent.mm.plugin.game.model;

/* loaded from: classes6.dex */
public class p3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc.o0 f131972d;

    public p3(zc.o0 o0Var) {
        this.f131972d = o0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        zc.o0 o0Var = this.f131972d;
        ((com.tencent.mm.plugin.game.luggage.page.b0) o0Var.h()).onResume();
        ((com.tencent.mm.plugin.game.luggage.page.b0) o0Var.h()).setBlockNetworkImage(false);
    }
}
