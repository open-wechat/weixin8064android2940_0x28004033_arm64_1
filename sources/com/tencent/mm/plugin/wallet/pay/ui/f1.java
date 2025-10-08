package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class f1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i1 f168747d;

    public f1(i1 i1Var) {
        this.f168747d = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$7$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i1 i1Var = this.f168747d;
        m2.j(i1Var.f168756a.f168759d.f168695e, "mDefaultBankcard null or needToPayWithBankcard after favor selection! payWithNewBankcard", null);
        i1Var.f168756a.f168759d.e7(false, 0, "");
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$7$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
