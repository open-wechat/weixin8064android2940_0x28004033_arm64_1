package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class d0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletForgotPwdSelectUI f168969d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(WalletForgotPwdSelectUI walletForgotPwdSelectUI) {
        super(false);
        this.f168969d = walletForgotPwdSelectUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletForgotPwdSelectUI walletForgotPwdSelectUI = this.f168969d;
        if (walletForgotPwdSelectUI.getProcess() != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15774, Integer.valueOf(walletForgotPwdSelectUI.getProcess().f200444c.getInt("key_forgot_scene", 1)), 3);
        }
        int i16 = WalletForgotPwdSelectUI.f168849g;
        walletForgotPwdSelectUI.L6();
    }
}
