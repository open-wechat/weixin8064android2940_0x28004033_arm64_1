package rg4;

import android.view.View;
import com.tencent.mm.plugin.wallet_payu.security_question.ui.WalletPayUSecurityQuestionAnswerUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUSecurityQuestionAnswerUI f345907d;

    public b(WalletPayUSecurityQuestionAnswerUI walletPayUSecurityQuestionAnswerUI) {
        this.f345907d = walletPayUSecurityQuestionAnswerUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_payu/security_question/ui/WalletPayUSecurityQuestionAnswerUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletPayUSecurityQuestionAnswerUI walletPayUSecurityQuestionAnswerUI = this.f345907d;
        if (walletPayUSecurityQuestionAnswerUI.f171242f.n()) {
            walletPayUSecurityQuestionAnswerUI.getInput().putString("key_question_answer", walletPayUSecurityQuestionAnswerUI.f171242f.getText());
            walletPayUSecurityQuestionAnswerUI.getNetController().d(new Object[0]);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_payu/security_question/ui/WalletPayUSecurityQuestionAnswerUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
