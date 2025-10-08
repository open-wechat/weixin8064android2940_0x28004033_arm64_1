package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.qi4;

/* loaded from: classes6.dex */
public class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qi4 f168329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168330e;

    public r0(WalletLqtDetailUI walletLqtDetailUI, qi4 qi4Var) {
        this.f168330e = walletLqtDetailUI;
        this.f168329d = qi4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qi4 qi4Var = this.f168329d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "click lqt refactor fixed deposit view with urltype : %d", Integer.valueOf(qi4Var.f408299h));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(29559, "4", Long.valueOf(System.currentTimeMillis()));
        int i16 = qi4Var.f408299h;
        WalletLqtDetailUI walletLqtDetailUI = this.f168330e;
        if (i16 == 2) {
            String str = qi4Var.f408297f;
            if (!x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "open fixed deposit h5 with url : %s", str);
                com.tencent.mm.wallet_core.ui.r1.a0(walletLqtDetailUI, str, false);
            }
        } else if (i16 == 3) {
            String str2 = qi4Var.f408300i;
            if (!x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "open fixed deposit tinyapp with username : %s", str2);
                com.tencent.mm.wallet_core.ui.r1.d0(str2, qi4Var.f408297f, 0, 1061);
            }
        } else if (i16 == 1) {
            String str3 = qi4Var.f408297f;
            if (!x8.K0(str3)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "open native fixed deposit with url: %s", str3);
                if ("wxpay://lqt/fixeddeposit/makeplan".equals(qi4Var.f408297f)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "go to lqt make plan", null);
                    int i17 = WalletLqtDetailUI.L1;
                    WalletLqtDetailUI.L6(walletLqtDetailUI, walletLqtDetailUI.R6(), qi4Var, walletLqtDetailUI.f167945w);
                    g0Var.c(22449, 2);
                    ((mq4.p) bv4.n0.c(mq4.p.class)).startLqtFixedDepositMakePlanUseCase(walletLqtDetailUI.getContext(), new Bundle());
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LQT_FIXED_DEPOSIT_HAS_SHOW_ENTRANCE_TIPS_BOOLEAN_SYNC, Boolean.TRUE);
                } else if ("wxpay://lqt/fixeddeposit/planlist".equals(qi4Var.f408297f)) {
                    g0Var.c(22449, 2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "go to lqt plan list", null);
                    int i18 = WalletLqtDetailUI.L1;
                    WalletLqtDetailUI.L6(walletLqtDetailUI, walletLqtDetailUI.R6(), qi4Var, walletLqtDetailUI.f167945w);
                    ((mq4.p) bv4.n0.c(mq4.p.class)).startLqtFixedDepositPlanListUseCase(walletLqtDetailUI.getContext(), new Bundle());
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LQT_FIXED_DEPOSIT_HAS_SHOW_ENTRANCE_TIPS_BOOLEAN_SYNC, Boolean.TRUE);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
