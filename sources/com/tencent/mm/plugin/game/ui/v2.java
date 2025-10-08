package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class v2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x2 f133344d;

    public v2(x2 x2Var) {
        this.f133344d = x2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        x2 x2Var = this.f133344d;
        if (x2Var.f133392d.isFinishing()) {
            return;
        }
        GameDownloadGuidanceUI gameDownloadGuidanceUI = x2Var.f133392d;
        gameDownloadGuidanceUI.f132323s = aw2.f.e(gameDownloadGuidanceUI);
        x2Var.f133392d.f132323s.show();
    }
}
