package xf4;

import com.tencent.mm.plugin.wallet_core.ui.view.WalletPhoneInputView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes10.dex */
public class f1 implements aa5.b {

    /* renamed from: a */
    public final /* synthetic */ WalletPhoneInputView f423053a;

    public f1(WalletPhoneInputView walletPhoneInputView) {
        this.f423053a = walletPhoneInputView;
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
        WalletPhoneInputView walletPhoneInputView = this.f423053a;
        if (!(walletPhoneInputView.f170687h == 0)) {
            return (x8.K0(walletPhoneInputView.f170690n) || x8.K0(walletPhoneInputView.f170689m) || x8.K0(walletPhoneInputView.f170684e.getText())) ? false : true;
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
