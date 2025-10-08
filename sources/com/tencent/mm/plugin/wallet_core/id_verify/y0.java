package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.WalletSelectProfessionUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class y0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletRealNameVerifyUI f169511d;

    public y0(WalletRealNameVerifyUI walletRealNameVerifyUI) {
        this.f169511d = walletRealNameVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WalletRealNameVerifyUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletRealNameVerifyUI walletRealNameVerifyUI = this.f169511d;
        Intent intent = new Intent(walletRealNameVerifyUI.getContext(), (Class<?>) WalletSelectProfessionUI.class);
        intent.putExtra("key_profession_list", walletRealNameVerifyUI.f169220q);
        walletRealNameVerifyUI.startActivityForResult(intent, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WalletRealNameVerifyUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
