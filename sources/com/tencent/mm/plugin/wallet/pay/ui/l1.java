package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.View;
import android.widget.CheckedTextView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class l1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CheckedTextView f168767d;

    /* renamed from: e */
    public final /* synthetic */ CheckedTextView f168768e;

    /* renamed from: f */
    public final /* synthetic */ WalletPayUI f168769f;

    public l1(WalletPayUI walletPayUI, CheckedTextView checkedTextView, CheckedTextView checkedTextView2) {
        this.f168769f = walletPayUI;
        this.f168767d = checkedTextView;
        this.f168768e = checkedTextView2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f168767d.setChecked(false);
        this.f168768e.setChecked(true);
        WalletPayUI walletPayUI = this.f168769f;
        walletPayUI.S = true;
        walletPayUI.k7();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
