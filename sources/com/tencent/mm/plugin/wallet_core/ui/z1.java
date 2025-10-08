package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class z1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardElementUI f170785d;

    public z1(WalletCardElementUI walletCardElementUI) {
        this.f170785d = walletCardElementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletCardElementUI walletCardElementUI = this.f170785d;
        ElementQuery elementQuery = walletCardElementUI.X;
        com.tencent.mm.wallet_core.ui.r1.U(walletCardElementUI, elementQuery.f169627s, elementQuery.f169616e, false, elementQuery.M);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
