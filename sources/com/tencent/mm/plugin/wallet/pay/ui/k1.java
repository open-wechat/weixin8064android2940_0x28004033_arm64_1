package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.View;
import android.widget.CheckedTextView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class k1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CheckedTextView f168762d;

    /* renamed from: e */
    public final /* synthetic */ CheckedTextView f168763e;

    /* renamed from: f */
    public final /* synthetic */ WalletPayUI f168764f;

    public k1(WalletPayUI walletPayUI, CheckedTextView checkedTextView, CheckedTextView checkedTextView2) {
        this.f168764f = walletPayUI;
        this.f168762d = checkedTextView;
        this.f168763e = checkedTextView2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f168762d.setChecked(true);
        this.f168763e.setChecked(false);
        WalletPayUI walletPayUI = this.f168764f;
        walletPayUI.S = false;
        walletPayUI.k7();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
