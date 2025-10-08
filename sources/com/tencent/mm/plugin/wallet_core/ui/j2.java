package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class j2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardElementUI f170321d;

    public j2(WalletCardElementUI walletCardElementUI) {
        this.f170321d = walletCardElementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletCardElementUI walletCardElementUI = this.f170321d;
        List listA = walletCardElementUI.X.a();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList2.add(((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.b(walletCardElementUI.getContext(), ((Integer) it.next()).intValue()));
        }
        c2 c2Var = new c2(walletCardElementUI);
        walletCardElementUI.f169873g2 = -1;
        walletCardElementUI.f169875h2 = listA.indexOf(Integer.valueOf(walletCardElementUI.f169897v1));
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(walletCardElementUI.getContext());
        r1Var.t(walletCardElementUI.getString(R.string.khn));
        r1Var.s(arrayList2, c2Var, walletCardElementUI.f169875h2);
        r1Var.b(new d2(walletCardElementUI));
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
