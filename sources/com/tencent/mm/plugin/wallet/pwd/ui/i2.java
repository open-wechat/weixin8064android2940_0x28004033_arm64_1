package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class i2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletSecuritySettingUI f169000d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(WalletSecuritySettingUI walletSecuritySettingUI) {
        super(false);
        this.f169000d = walletSecuritySettingUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletSecuritySettingUI walletSecuritySettingUI = this.f169000d;
        q2 q2Var = walletSecuritySettingUI.f168933p;
        if (q2Var != null) {
            q2Var.getClass();
            if (x8.K0(null)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletSecuritySettingUI", "alivnluo jump h5 url is null", null);
                return;
            }
        }
        q2 q2Var2 = walletSecuritySettingUI.f168933p;
        if (q2Var2 != null) {
            q2Var2.getClass();
        }
        q2 q2Var3 = walletSecuritySettingUI.f168933p;
        if (q2Var3 != null) {
            q2Var3.getClass();
        }
    }
}
