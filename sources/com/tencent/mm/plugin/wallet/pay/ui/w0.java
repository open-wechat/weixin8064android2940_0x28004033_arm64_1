package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class w0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CheckBox f168800d;

    public w0(WalletPayUI walletPayUI, CheckBox checkBox) {
        this.f168800d = checkBox;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$29", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f168800d.setChecked(!r7.isChecked());
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$29", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
