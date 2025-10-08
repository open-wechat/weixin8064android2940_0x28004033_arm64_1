package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class n0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletForgotPwdVerifyIdUI f169023d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(WalletForgotPwdVerifyIdUI walletForgotPwdVerifyIdUI) {
        super(false);
        this.f169023d = walletForgotPwdVerifyIdUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletForgotPwdVerifyIdUI walletForgotPwdVerifyIdUI = this.f169023d;
        String text = walletForgotPwdVerifyIdUI.f168871h.getText();
        int iO = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().o();
        String string = walletForgotPwdVerifyIdUI.f168868e.getText().toString();
        if (x8.K0(text) || x8.K0(string)) {
            return;
        }
        walletForgotPwdVerifyIdUI.getInput().putString("key_identity", text);
        walletForgotPwdVerifyIdUI.getInput().putInt("key_id_type", iO);
        walletForgotPwdVerifyIdUI.getInput().putString("key_true_name", string);
        if (walletForgotPwdVerifyIdUI.getProcess() != null) {
            walletForgotPwdVerifyIdUI.getProcess().f200444c.putString("key_identity", text);
            walletForgotPwdVerifyIdUI.getProcess().f200444c.putInt("key_id_type", iO);
            walletForgotPwdVerifyIdUI.getProcess().f200444c.putString("key_true_name", string);
        }
        walletForgotPwdVerifyIdUI.getNetController().d(text, Integer.valueOf(iO), string);
    }
}
