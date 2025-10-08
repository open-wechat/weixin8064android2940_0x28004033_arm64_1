package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import java.util.ArrayList;
import wq4.qi4;

/* loaded from: classes6.dex */
public class d2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168115d;

    public d2(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168115d = walletLqtDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$48", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(29559, "13", Long.valueOf(System.currentTimeMillis()));
        qi4 qi4Var = this.f168115d.f167923g.Y.f415563e;
        com.tencent.mm.wallet_core.ui.r1.d0(qi4Var.f408300i, qi4Var.f408297f, 0, 1061);
        g0Var.c(17084, 11);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$48", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
