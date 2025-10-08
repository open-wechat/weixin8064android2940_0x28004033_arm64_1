package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import wq4.qi4;

/* loaded from: classes6.dex */
public class g5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLqtSaveFetchFinishUI f168167d;

    public g5(WalletLqtSaveFetchFinishUI walletLqtSaveFetchFinishUI) {
        this.f168167d = walletLqtSaveFetchFinishUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchFinishUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletLqtSaveFetchFinishUI walletLqtSaveFetchFinishUI = this.f168167d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchFinishUI", "url type is %s", Integer.valueOf(walletLqtSaveFetchFinishUI.f168019i.f408299h));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchFinishUI", "url is %s", walletLqtSaveFetchFinishUI.f168019i.f408297f);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(29559, "8", Long.valueOf(System.currentTimeMillis()));
        qi4 qi4Var = walletLqtSaveFetchFinishUI.f168019i;
        int i16 = qi4Var.f408299h;
        if (i16 == 1) {
            if ("wxpay://lqt/planindex".equals(qi4Var.f408297f)) {
                Intent intent = new Intent(walletLqtSaveFetchFinishUI.getContext(), (Class<?>) WalletLqtPlanBeforeHomeUI.class);
                WalletLqtSaveFetchFinishUI walletLqtSaveFetchFinishUI2 = this.f168167d;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(walletLqtSaveFetchFinishUI2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchFinishUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                walletLqtSaveFetchFinishUI2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(walletLqtSaveFetchFinishUI2, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchFinishUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if ("wxpay://lqt/preaddplan".equals(walletLqtSaveFetchFinishUI.f168019i.f408297f)) {
                Intent intent2 = new Intent(walletLqtSaveFetchFinishUI.getContext(), (Class<?>) WalletLqtPlanAddUI.class);
                intent2.putExtra("key_mode", 3);
                WalletLqtSaveFetchFinishUI walletLqtSaveFetchFinishUI3 = this.f168167d;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(intent2);
                Collections.reverse(arrayList3);
                ie0.a.d(walletLqtSaveFetchFinishUI3, arrayList3.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchFinishUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                walletLqtSaveFetchFinishUI3.startActivity((Intent) arrayList3.get(0));
                ie0.a.f(walletLqtSaveFetchFinishUI3, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchFinishUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if ("wxpay://lqt/fixeddeposit/makeplan".equals(walletLqtSaveFetchFinishUI.f168019i.f408297f)) {
                g0Var.c(22449, 2);
                ((mq4.p) bv4.n0.c(mq4.p.class)).startLqtFixedDepositMakePlanUseCase(walletLqtSaveFetchFinishUI.getContext(), new Bundle());
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LQT_FIXED_DEPOSIT_HAS_SHOW_ENTRANCE_TIPS_BOOLEAN_SYNC, Boolean.TRUE);
            } else if ("wxpay://lqt/fixeddeposit/planlist".equals(walletLqtSaveFetchFinishUI.f168019i.f408297f)) {
                g0Var.c(22449, 2);
                ((mq4.p) bv4.n0.c(mq4.p.class)).startLqtFixedDepositPlanListUseCase(walletLqtSaveFetchFinishUI.getContext(), new Bundle());
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LQT_FIXED_DEPOSIT_HAS_SHOW_ENTRANCE_TIPS_BOOLEAN_SYNC, Boolean.TRUE);
            }
        } else if (i16 == 2) {
            if (!x8.K0(qi4Var.f408297f)) {
                Intent intent3 = new Intent();
                intent3.putExtra("rawUrl", walletLqtSaveFetchFinishUI.f168019i.f408297f);
                intent3.putExtra("showShare", true);
                intent3.putExtra(com.tencent.mm.ui.x2.f199149r, true);
                com.tencent.mm.wallet_core.ui.r1.W(walletLqtSaveFetchFinishUI.getContext(), intent3);
            }
        } else if (i16 == 3 && !x8.K0(qi4Var.f408300i) && !x8.K0(walletLqtSaveFetchFinishUI.f168019i.f408297f)) {
            j11.w0 w0Var = new j11.w0();
            qi4 qi4Var2 = walletLqtSaveFetchFinishUI.f168019i;
            w0Var.f275950a = qi4Var2.f408300i;
            w0Var.f275960f = qi4Var2.f408297f;
            w0Var.f275967k = 1061;
            ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(walletLqtSaveFetchFinishUI.getContext(), w0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchFinishUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
