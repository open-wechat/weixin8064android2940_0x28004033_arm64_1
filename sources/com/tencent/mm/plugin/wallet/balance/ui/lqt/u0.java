package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import java.util.ArrayList;
import wq4.x30;

/* loaded from: classes10.dex */
public class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168372d;

    public u0(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168372d = walletLqtDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletLqtDetailUI walletLqtDetailUI = this.f168372d;
        x30 x30Var = walletLqtDetailUI.f167923g.f414903l1;
        if (x30Var.f413969f == 2) {
            com.tencent.mm.wallet_core.ui.r1.Y(walletLqtDetailUI, x30Var.f413970g, false);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 5);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
