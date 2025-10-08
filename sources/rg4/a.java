package rg4;

import com.tencent.mm.plugin.wallet_payu.security_question.ui.WalletPayUSecurityQuestionAnswerUI;
import z95.i0;

/* loaded from: classes10.dex */
public class a implements i0 {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUSecurityQuestionAnswerUI f345906d;

    public a(WalletPayUSecurityQuestionAnswerUI walletPayUSecurityQuestionAnswerUI) {
        this.f345906d = walletPayUSecurityQuestionAnswerUI;
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
        WalletPayUSecurityQuestionAnswerUI walletPayUSecurityQuestionAnswerUI = this.f345906d.f171244h.f345908a;
        if (walletPayUSecurityQuestionAnswerUI.f171242f.n()) {
            walletPayUSecurityQuestionAnswerUI.f171243g.setEnabled(true);
        } else {
            walletPayUSecurityQuestionAnswerUI.f171243g.setEnabled(false);
        }
    }
}
