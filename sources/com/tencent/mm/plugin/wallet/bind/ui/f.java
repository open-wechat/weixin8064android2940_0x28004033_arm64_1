package com.tencent.mm.plugin.wallet.bind.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBankcardDetailUI f168608d;

    public f(WalletBankcardDetailUI walletBankcardDetailUI) {
        this.f168608d = walletBankcardDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardDetailUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f168608d.showDialog(0);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardDetailUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
