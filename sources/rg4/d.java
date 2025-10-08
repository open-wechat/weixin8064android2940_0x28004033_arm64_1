package rg4;

import com.tencent.mm.plugin.wallet_payu.security_question.model.PayUSecurityQuestion;
import com.tencent.mm.plugin.wallet_payu.security_question.ui.WalletPayUSecurityQuestionSettingUI;
import java.util.ArrayList;
import tw4.g4;
import tw4.o4;

/* loaded from: classes10.dex */
public class d implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPayUSecurityQuestionSettingUI f345909d;

    public d(WalletPayUSecurityQuestionSettingUI walletPayUSecurityQuestionSettingUI) {
        this.f345909d = walletPayUSecurityQuestionSettingUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        int i16 = WalletPayUSecurityQuestionSettingUI.f171245n;
        ArrayList parcelableArrayList = this.f345909d.getInput().getParcelableArrayList("key_security_question_list");
        if (parcelableArrayList != null) {
            for (int i17 = 0; i17 < parcelableArrayList.size(); i17++) {
                g4Var.add(((PayUSecurityQuestion) parcelableArrayList.get(i17)).f171240e);
            }
        }
    }
}
