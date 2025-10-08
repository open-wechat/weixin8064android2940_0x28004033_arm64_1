package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes10.dex */
public class f7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPwdConfirmUI f170241d;

    public f7(WalletPwdConfirmUI walletPwdConfirmUI) {
        this.f170241d = walletPwdConfirmUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletPwdConfirmUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletPwdConfirmUI walletPwdConfirmUI = this.f170241d;
        String string = walletPwdConfirmUI.getInput().getString("key_new_pwd1");
        String md5Value = walletPwdConfirmUI.f170043e.getMd5Value();
        String string2 = walletPwdConfirmUI.getInput().getString("kreq_token");
        String string3 = walletPwdConfirmUI.getInput().getString("key_verify_code");
        Objects.toString(walletPwdConfirmUI.f170045g);
        if (string == null || !string.equals(md5Value)) {
            com.tencent.mm.wallet_core.a.b(walletPwdConfirmUI, TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR);
        } else {
            rf4.z0 z0Var = new rf4.z0();
            z0Var.f345194b = walletPwdConfirmUI.f170043e.getText();
            z0Var.f345206n = walletPwdConfirmUI.f170045g;
            z0Var.f345196d = string2;
            z0Var.f345195c = string3;
            z0Var.f345199g = walletPwdConfirmUI.getInput().getBoolean("key_is_bind_bankcard", true);
            if (com.tencent.mm.wallet_core.a.g(walletPwdConfirmUI).r()) {
                z0Var.f345193a = "4";
            } else {
                z0Var.f345193a = "1";
            }
            FavorPayInfo favorPayInfo = (FavorPayInfo) walletPwdConfirmUI.getInput().getParcelable("key_favor_pay_info");
            if (favorPayInfo != null) {
                z0Var.f345201i = favorPayInfo.f169638g;
                z0Var.f345202j = favorPayInfo.f169635d;
            }
            walletPwdConfirmUI.getNetController().d(z0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdConfirmUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
