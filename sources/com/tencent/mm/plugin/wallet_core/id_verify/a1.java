package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletRealNameVerifyUI f169313d;

    public a1(WalletRealNameVerifyUI walletRealNameVerifyUI) {
        this.f169313d = walletRealNameVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WalletRealNameVerifyUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletRealNameVerifyUI walletRealNameVerifyUI = this.f169313d;
        walletRealNameVerifyUI.doSceneProgress(new pf4.g(walletRealNameVerifyUI.f169211e.getText(), walletRealNameVerifyUI.f169212f.getText(), walletRealNameVerifyUI.getInput().getInt("entry_scene", -1)), true);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WalletRealNameVerifyUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
