package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class j0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletForgotPwdUI f169002d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(WalletForgotPwdUI walletForgotPwdUI) {
        super(false);
        this.f169002d = walletForgotPwdUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletForgotPwdUI walletForgotPwdUI = this.f169002d;
        walletForgotPwdUI.f168862q = true;
        walletForgotPwdUI.M6();
    }
}
