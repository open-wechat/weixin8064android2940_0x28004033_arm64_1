package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f167873d;

    public i0(WalletBalanceFetchUI walletBalanceFetchUI) {
        this.f167873d = walletBalanceFetchUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceFetchUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletBalanceFetchUI.L6(this.f167873d);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceFetchUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
