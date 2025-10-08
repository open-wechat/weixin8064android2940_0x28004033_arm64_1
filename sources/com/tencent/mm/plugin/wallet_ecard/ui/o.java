package com.tencent.mm.plugin.wallet_ecard.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class o implements View.OnClickListener {
    public o(WalletECardLogoutUI walletECardLogoutUI) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_ecard/ui/WalletECardLogoutUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_ecard/ui/WalletECardLogoutUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
