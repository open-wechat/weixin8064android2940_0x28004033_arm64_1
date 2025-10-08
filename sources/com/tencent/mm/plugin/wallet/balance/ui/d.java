package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBalanceFetchResultUI f167848d;

    public d(WalletBalanceFetchResultUI walletBalanceFetchResultUI) {
        this.f167848d = walletBalanceFetchResultUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceFetchResultUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletBalanceFetchResultUI.L6(this.f167848d);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceFetchResultUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
