package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import java.util.ArrayList;
import wq4.xu3;
import wq4.y45;

/* loaded from: classes10.dex */
public class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168070d;

    public a1(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168070d = walletLqtDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$24", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletLqtDetailUI walletLqtDetailUI = this.f168070d;
        y45 y45Var = walletLqtDetailUI.f167923g;
        xu3 xu3Var = y45Var.N;
        if (xu3Var != null && xu3Var.f414651g && y45Var.T != null) {
            com.tencent.mm.plugin.wallet.balance.model.lqt.d3.b(walletLqtDetailUI.getContext(), walletLqtDetailUI.f167923g.T);
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$24", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (walletLqtDetailUI.U6()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29559, "2", Long.valueOf(System.currentTimeMillis()));
        }
        com.tencent.mm.wallet_core.b bVarA = com.tencent.mm.wallet_core.b.a();
        bVarA.getClass();
        if (bVarA.d(iw1.d0.clicfg_wcpay_lqt_transfer_kinda_enable_android, false)) {
            walletLqtDetailUI.S6("");
        } else {
            com.tencent.mm.plugin.wallet.balance.model.lqt.y0 y0Var = walletLqtDetailUI.f167922f.f167731d;
            int i16 = walletLqtDetailUI.f167923g.C;
            y0Var.getClass();
            ((e65.q) e65.u.f(Integer.valueOf(i16), 1)).u(y0Var);
            WalletLqtDetailUI.M6(walletLqtDetailUI, false, walletLqtDetailUI.f167923g.N);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$24", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
