package com.tencent.mm.plugin.game.ui;

import android.app.Dialog;

/* loaded from: classes9.dex */
public class k0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.game.model.x1 f133001d;

    /* renamed from: e */
    public final /* synthetic */ l0 f133002e;

    public k0(l0 l0Var, com.tencent.mm.plugin.game.model.x1 x1Var) {
        this.f133002e = l0Var;
        this.f133001d = x1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l0 l0Var = this.f133002e;
        try {
            GameCenterUI5.Q6(l0Var.f133014f, this.f133001d, 2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCenterUI5", "GameCenter crash, %s", e16.getMessage());
            l0Var.f133014f.finish();
        }
        Dialog dialog = l0Var.f133014f.A;
        if (dialog != null) {
            dialog.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCenterUI5", "Server data parsing time: %d", Long.valueOf(System.currentTimeMillis() - l0Var.f133013e));
    }
}
