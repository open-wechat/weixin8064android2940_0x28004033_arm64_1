package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168087d;

    public b4(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168087d = walletLqtPlanAddUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WalletLqtPlanAddUI.f167957l1;
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168087d;
        walletLqtPlanAddUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "show date picker", null);
        if (walletLqtPlanAddUI.f167975x.isShown()) {
            walletLqtPlanAddUI.hideWcKb();
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(walletLqtPlanAddUI, walletLqtPlanAddUI.Q);
        int i17 = walletLqtPlanAddUI.f167958J.f403510d - 1;
        if (i17 >= 0) {
            b0Var.i(i17);
        }
        b0Var.f198850t = new i3(walletLqtPlanAddUI, b0Var);
        b0Var.l();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
