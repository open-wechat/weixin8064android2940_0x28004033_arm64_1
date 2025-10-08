package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class w2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.game.model.v1 f133365d;

    /* renamed from: e */
    public final /* synthetic */ x2 f133366e;

    public w2(x2 x2Var, com.tencent.mm.plugin.game.model.v1 v1Var) {
        this.f133366e = x2Var;
        this.f133365d = v1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        x2 x2Var = this.f133366e;
        try {
            x2Var.f133392d.Q6(this.f133365d, 1);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameDownloadGuidanceUI", "GameDownloadGuidanceUI crash, %s", e16.getMessage());
            x2Var.f133392d.finish();
        }
    }
}
