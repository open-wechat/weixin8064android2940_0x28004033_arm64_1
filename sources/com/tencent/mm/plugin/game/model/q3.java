package com.tencent.mm.plugin.game.model;

/* loaded from: classes6.dex */
public class q3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f131990d;

    public q3(r3 r3Var) {
        this.f131990d = r3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r3 r3Var = this.f131990d;
        zc.o0 o0VarC = com.tencent.mm.plugin.game.luggage.p1.c(r3Var.f131995a);
        if (o0VarC != null) {
            ((com.tencent.mm.plugin.game.luggage.page.b0) o0VarC.h()).setBlockNetworkImage(true);
            ((com.tencent.mm.plugin.game.luggage.page.b0) o0VarC.h()).onPause();
        }
        r3Var.f131996b.f64193x = System.currentTimeMillis();
        String str = NotifyGameWebviewOperationListener.f131753h;
        com.tencent.mm.ipcinvoker.r rVar = r3Var.f131997c;
        if (rVar != null) {
            rVar.a(r3Var.f131998d);
        }
    }
}
