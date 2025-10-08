package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class n0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.game.model.x1 f133216d;

    /* renamed from: e */
    public final /* synthetic */ o0 f133217e;

    public n0(o0 o0Var, com.tencent.mm.plugin.game.model.x1 x1Var) {
        this.f133217e = o0Var;
        this.f133216d = x1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameCenterUI5.Q6(this.f133217e.f133236d, this.f133216d, 1);
    }
}
