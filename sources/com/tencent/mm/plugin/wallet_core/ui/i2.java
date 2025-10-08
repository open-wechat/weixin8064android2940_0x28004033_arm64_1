package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class i2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardElementUI f170295d;

    public i2(WalletCardElementUI walletCardElementUI) {
        this.f170295d = walletCardElementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArrayList arrayList2 = new ArrayList();
        WalletCardElementUI walletCardElementUI = this.f170295d;
        arrayList2.add(walletCardElementUI.getString(R.string.kl8));
        arrayList2.add(walletCardElementUI.getString(R.string.kki));
        List list = walletCardElementUI.P1;
        if (((ArrayList) list).size() == 1) {
            ElementQuery elementQuery = (ElementQuery) ((ArrayList) list).get(0);
            if (elementQuery.b()) {
                arrayList2.remove(1);
            } else {
                if (2 == elementQuery.f169626r) {
                    arrayList2.remove(0);
                }
            }
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(walletCardElementUI.getContext(), arrayList2);
        b0Var.i(walletCardElementUI.Q1);
        b0Var.f198850t = new h2(this, b0Var);
        b0Var.l();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
