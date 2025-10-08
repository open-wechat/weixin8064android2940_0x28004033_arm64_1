package com.tencent.mm.plugin.wallet_core.id_verify;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes10.dex */
public class t1 implements aa5.b {

    /* renamed from: a */
    public final /* synthetic */ WcPayRealnameVerifyCodeUI f169476a;

    public t1(WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI) {
        this.f169476a = wcPayRealnameVerifyCodeUI;
    }

    @Override // aa5.b
    public boolean a(WalletFormView walletFormView, String str) {
        return false;
    }

    @Override // aa5.b
    public boolean b() {
        return false;
    }

    @Override // aa5.b
    public boolean c(WalletFormView walletFormView) {
        WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI = this.f169476a;
        if (!"+86".equals(wcPayRealnameVerifyCodeUI.f169257p)) {
            return (x8.K0(wcPayRealnameVerifyCodeUI.f169257p) || x8.K0(wcPayRealnameVerifyCodeUI.f169249e.getText())) ? false : true;
        }
        TenpaySecureEditText tenpaySecureEditText = walletFormView.f200804h;
        if (tenpaySecureEditText == null) {
            return false;
        }
        return tenpaySecureEditText.isPhoneNum();
    }

    @Override // aa5.b
    public boolean d(WalletFormView walletFormView, String str) {
        return false;
    }

    @Override // aa5.b
    public String e(WalletFormView walletFormView, String str) {
        return null;
    }
}
