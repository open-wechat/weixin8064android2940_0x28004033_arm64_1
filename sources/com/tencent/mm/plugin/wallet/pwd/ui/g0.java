package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class g0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletForgotPwdUI f168985d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(WalletForgotPwdUI walletForgotPwdUI) {
        super(false);
        this.f168985d = walletForgotPwdUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11353, 2, 0);
        com.tencent.mm.wallet_core.ui.r1.E0(this.f168985d, me4.f1.aa().da().q());
    }
}
