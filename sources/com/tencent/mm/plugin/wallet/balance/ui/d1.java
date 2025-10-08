package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBalanceResultUI f167851d;

    public d1(WalletBalanceResultUI walletBalanceResultUI) {
        this.f167851d = walletBalanceResultUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceResultUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.WalletBalanceResultUI", "click finish btn", null);
        WalletBalanceResultUI.L6(this.f167851d);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceResultUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
