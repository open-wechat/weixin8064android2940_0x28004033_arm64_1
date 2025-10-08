package rg4;

import com.tencent.mm.plugin.wallet_payu.security_question.ui.WalletPayUSecurityQuestionSettingUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletPayUSecurityQuestionSettingUI f345914a;

    public i(WalletPayUSecurityQuestionSettingUI walletPayUSecurityQuestionSettingUI) {
        this.f345914a = walletPayUSecurityQuestionSettingUI;
    }

    public static void a(i iVar) {
        WalletPayUSecurityQuestionSettingUI walletPayUSecurityQuestionSettingUI = iVar.f345914a;
        boolean z16 = (x8.K0(walletPayUSecurityQuestionSettingUI.f171246e.f171255g) ^ true) && walletPayUSecurityQuestionSettingUI.f171247f.n();
        WalletPayUSecurityQuestionSettingUI walletPayUSecurityQuestionSettingUI2 = iVar.f345914a;
        if (z16) {
            walletPayUSecurityQuestionSettingUI2.f171248g.setEnabled(true);
        } else {
            walletPayUSecurityQuestionSettingUI2.f171248g.setEnabled(false);
        }
    }
}
