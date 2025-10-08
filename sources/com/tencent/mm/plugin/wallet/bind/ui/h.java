package com.tencent.mm.plugin.wallet.bind.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBankcardDetailUI f168611d;

    public h(WalletBankcardDetailUI walletBankcardDetailUI) {
        this.f168611d = walletBankcardDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardDetailUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletBankcardDetailUI walletBankcardDetailUI = this.f168611d;
        com.tencent.mm.wallet_core.a.d(walletBankcardDetailUI, walletBankcardDetailUI.getInput());
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardDetailUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
