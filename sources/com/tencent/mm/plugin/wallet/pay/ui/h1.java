package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i1 f168753d;

    public h1(i1 i1Var) {
        this.f168753d = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$7$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f168753d.f168756a.f168759d.P6(true);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$7$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
