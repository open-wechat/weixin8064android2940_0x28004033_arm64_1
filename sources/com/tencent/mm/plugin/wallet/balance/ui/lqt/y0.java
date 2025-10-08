package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.qi4;

/* loaded from: classes6.dex */
public class y0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168428d;

    public y0(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168428d = walletLqtDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "click top biz", null);
        WalletLqtDetailUI walletLqtDetailUI = this.f168428d;
        qi4 qi4Var = walletLqtDetailUI.f167923g.L;
        int i16 = qi4Var.f408299h;
        if (i16 == 2) {
            if (!x8.K0(qi4Var.f408297f)) {
                com.tencent.mm.wallet_core.ui.r1.a0(walletLqtDetailUI, walletLqtDetailUI.f167923g.L.f408297f, false);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16807, 1, 2, walletLqtDetailUI.f167923g.L.f408297f);
            }
        } else if (i16 == 3 && !x8.K0(qi4Var.f408300i) && !x8.K0(walletLqtDetailUI.f167923g.L.f408297f)) {
            qi4 qi4Var2 = walletLqtDetailUI.f167923g.L;
            com.tencent.mm.wallet_core.ui.r1.d0(qi4Var2.f408300i, qi4Var2.f408297f, 0, 1061);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            qi4 qi4Var3 = walletLqtDetailUI.f167923g.L;
            g0Var.c(16807, 1, 3, qi4Var3.f408297f, qi4Var3.f408300i);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
