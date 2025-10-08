package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;

/* loaded from: classes9.dex */
public class j2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletSecuritySettingUI f169004d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(WalletSecuritySettingUI walletSecuritySettingUI) {
        super(false);
        this.f169004d = walletSecuritySettingUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f169004d.finish();
    }
}
