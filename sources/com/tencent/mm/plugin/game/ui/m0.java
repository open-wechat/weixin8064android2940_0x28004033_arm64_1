package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o0 f133026d;

    public m0(o0 o0Var) {
        this.f133026d = o0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        o0 o0Var = this.f133026d;
        if (o0Var.f133236d.isFinishing()) {
            return;
        }
        GameCenterUI5 gameCenterUI5 = o0Var.f133236d;
        gameCenterUI5.A = aw2.f.e(gameCenterUI5);
        o0Var.f133236d.A.show();
    }
}
