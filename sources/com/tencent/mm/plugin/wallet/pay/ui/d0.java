package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUI f168740d;

    public d0(WalletPayUI walletPayUI) {
        this.f168740d = walletPayUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f168740d.P6(true);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
