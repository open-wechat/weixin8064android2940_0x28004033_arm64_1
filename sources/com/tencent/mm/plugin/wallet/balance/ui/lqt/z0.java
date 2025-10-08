package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.xu3;
import wq4.y45;

/* loaded from: classes10.dex */
public class z0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168445d;

    public z0(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168445d = walletLqtDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$23", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WalletLqtDetailUI.L1;
        WalletLqtDetailUI walletLqtDetailUI = this.f168445d;
        if (walletLqtDetailUI.U6()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29559, "1", Long.valueOf(System.currentTimeMillis()));
        }
        boolean z16 = yy0.o1.f440449a;
        y45 y45Var = walletLqtDetailUI.f167923g;
        xu3 xu3Var = y45Var.M;
        if (xu3Var != null && xu3Var.f414651g && y45Var.T != null) {
            com.tencent.mm.plugin.wallet.balance.model.lqt.d3.b(walletLqtDetailUI.getContext(), walletLqtDetailUI.f167923g.T);
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$23", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        walletLqtDetailUI.f167922f.f167732e.b(y45Var.C, 1);
        if (x8.K0(walletLqtDetailUI.f167923g.f414922w)) {
            WalletLqtDetailUI.M6(walletLqtDetailUI, true, walletLqtDetailUI.f167923g.M);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "click save button, go to block url: %s", walletLqtDetailUI.f167923g.f414922w);
            com.tencent.mm.wallet_core.ui.r1.a0(walletLqtDetailUI, walletLqtDetailUI.f167923g.f414922w, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$23", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
