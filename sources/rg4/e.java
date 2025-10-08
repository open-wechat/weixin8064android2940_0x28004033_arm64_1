package rg4;

import android.view.MenuItem;
import com.tencent.mm.plugin.wallet_payu.security_question.model.PayUSecurityQuestion;
import com.tencent.mm.plugin.wallet_payu.security_question.ui.WalletPayUSecurityQuestionSettingUI;
import tw4.t4;

/* loaded from: classes10.dex */
public class e implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPayUSecurityQuestionSettingUI f345910d;

    public e(WalletPayUSecurityQuestionSettingUI walletPayUSecurityQuestionSettingUI) {
        this.f345910d = walletPayUSecurityQuestionSettingUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        WalletPayUSecurityQuestionSettingUI walletPayUSecurityQuestionSettingUI = this.f345910d;
        walletPayUSecurityQuestionSettingUI.f171246e.setQuestionText(((PayUSecurityQuestion) walletPayUSecurityQuestionSettingUI.getInput().getParcelableArrayList("key_security_question_list").get(i16)).f171240e);
        walletPayUSecurityQuestionSettingUI.f171250i = ((PayUSecurityQuestion) walletPayUSecurityQuestionSettingUI.getInput().getParcelableArrayList("key_security_question_list").get(i16)).f171239d;
        walletPayUSecurityQuestionSettingUI.f171247f.d();
        i.a(walletPayUSecurityQuestionSettingUI.f171251m);
    }
}
