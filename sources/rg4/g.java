package rg4;

import com.tencent.mm.plugin.wallet_payu.security_question.ui.WalletPayUSecurityQuestionSettingUI;
import z95.i0;

/* loaded from: classes10.dex */
public class g implements i0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPayUSecurityQuestionSettingUI f345912d;

    public g(WalletPayUSecurityQuestionSettingUI walletPayUSecurityQuestionSettingUI) {
        this.f345912d = walletPayUSecurityQuestionSettingUI;
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
        i.a(this.f345912d.f171251m);
    }
}
