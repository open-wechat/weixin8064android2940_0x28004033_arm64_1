package pg4;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.plugin.wallet_payu.pwd.ui.WalletPayUSetPasswordUI;
import com.tencent.mm.plugin.wallet_payu.security_question.ui.WalletPayUSecurityQuestionAnswerUI;
import com.tencent.mm.ui.MMActivity;
import w95.b0;

/* loaded from: classes10.dex */
public class g extends f {
    @Override // com.tencent.mm.wallet_core.h
    public com.tencent.mm.wallet_core.h A(Activity activity, Bundle bundle) {
        B(activity, WalletPayUSecurityQuestionAnswerUI.class, bundle);
        return this;
    }

    @Override // com.tencent.mm.wallet_core.h
    public String e() {
        return "PayUForgotPwdProcess";
    }

    @Override // pg4.f, com.tencent.mm.wallet_core.h
    public void o(Activity activity, int i16, Bundle bundle) {
        if (activity instanceof WalletPayUSecurityQuestionAnswerUI) {
            B(activity, WalletPayUSetPasswordUI.class, bundle);
        } else {
            super.o(activity, i16, bundle);
        }
    }

    @Override // pg4.f, com.tencent.mm.wallet_core.h
    public w95.g p(MMActivity mMActivity, b0 b0Var) {
        return mMActivity instanceof WalletPayUSecurityQuestionAnswerUI ? new qg4.a(mMActivity, b0Var, this.f200444c) : super.p(mMActivity, b0Var);
    }
}
