package rg4;

import android.view.View;
import com.tencent.mm.plugin.wallet_payu.security_question.ui.WalletPayUSecurityQuestionSettingUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPayUSecurityQuestionSettingUI f345913d;

    public h(WalletPayUSecurityQuestionSettingUI walletPayUSecurityQuestionSettingUI) {
        this.f345913d = walletPayUSecurityQuestionSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_payu/security_question/ui/WalletPayUSecurityQuestionSettingUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletPayUSecurityQuestionSettingUI walletPayUSecurityQuestionSettingUI = this.f345913d;
        WalletPayUSecurityQuestionSettingUI walletPayUSecurityQuestionSettingUI2 = walletPayUSecurityQuestionSettingUI.f171251m.f345914a;
        if ((x8.K0(walletPayUSecurityQuestionSettingUI2.f171246e.f171255g) ^ true) && walletPayUSecurityQuestionSettingUI2.f171247f.n()) {
            walletPayUSecurityQuestionSettingUI.getInput().putString("key_question_id", walletPayUSecurityQuestionSettingUI.f171250i);
            walletPayUSecurityQuestionSettingUI.getInput().putString("key_question_answer", walletPayUSecurityQuestionSettingUI.f171247f.getText());
            com.tencent.mm.wallet_core.a.d(walletPayUSecurityQuestionSettingUI, walletPayUSecurityQuestionSettingUI.getInput());
        } else {
            i.a(walletPayUSecurityQuestionSettingUI.f171251m);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_payu/security_question/ui/WalletPayUSecurityQuestionSettingUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
