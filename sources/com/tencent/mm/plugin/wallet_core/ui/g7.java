package com.tencent.mm.plugin.wallet_core.ui;

import com.tencent.live.TXLivePluginDef;

/* loaded from: classes10.dex */
public class g7 implements z95.t {

    /* renamed from: a */
    public final /* synthetic */ WalletPwdConfirmUI f170257a;

    public g7(WalletPwdConfirmUI walletPwdConfirmUI) {
        this.f170257a = walletPwdConfirmUI;
    }

    @Override // z95.t
    public void onInputValidChange(boolean z16) {
        WalletPwdConfirmUI walletPwdConfirmUI = this.f170257a;
        if (!z16) {
            walletPwdConfirmUI.f170044f.setEnabled(z16);
            walletPwdConfirmUI.f170044f.setClickable(z16);
            return;
        }
        String string = walletPwdConfirmUI.getInput().getString("key_new_pwd1");
        String md5Value = walletPwdConfirmUI.f170043e.getMd5Value();
        if (string == null || !string.equals(md5Value)) {
            com.tencent.mm.wallet_core.a.b(walletPwdConfirmUI, TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR);
        } else {
            walletPwdConfirmUI.f170044f.setEnabled(z16);
            walletPwdConfirmUI.f170044f.setClickable(z16);
        }
    }
}
