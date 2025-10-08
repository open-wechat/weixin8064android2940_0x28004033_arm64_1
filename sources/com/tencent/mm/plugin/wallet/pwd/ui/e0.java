package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class e0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletForgotPwdUI f168975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(WalletForgotPwdUI walletForgotPwdUI) {
        super(false);
        this.f168975d = walletForgotPwdUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11353, 1, 0);
        int i16 = WalletForgotPwdUI.f168852u;
        this.f168975d.M6();
    }
}
