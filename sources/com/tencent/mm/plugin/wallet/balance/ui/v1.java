package com.tencent.mm.plugin.wallet.balance.ui;

import android.app.Dialog;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class v1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f168502d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(WalletBalanceSaveUI walletBalanceSaveUI) {
        super(false);
        this.f168502d = walletBalanceSaveUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.wallet.balance.model.lqt.u0 u0Var;
        WalletBalanceSaveUI walletBalanceSaveUI = this.f168502d;
        m2.j("MicroMsg.WalletBalanceSaveUI", "click lqt entrance: %s", Boolean.valueOf(walletBalanceSaveUI.f167814s.f279726c));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(17084, 5);
        jf4.m0 m0Var = walletBalanceSaveUI.f167814s;
        if (m0Var.f279726c) {
            walletBalanceSaveUI.hideWcKb();
            walletBalanceSaveUI.getClass();
            com.tencent.mm.plugin.wallet.balance.model.lqt.z0 z0Var = (com.tencent.mm.plugin.wallet.balance.model.lqt.z0) new y55.i().a(walletBalanceSaveUI, com.tencent.mm.plugin.wallet.balance.model.lqt.z0.class);
            Dialog dialogE = com.tencent.mm.wallet_core.ui.b2.e(walletBalanceSaveUI, false, false, null);
            if (z0Var == null || (u0Var = z0Var.f167729b) == null) {
                m2.j("MicroMsg.WalletBalanceSaveUI", "fetchDetail() interactorGlueApi == null || interactorGlueApi.fetchLqtDetail == null", null);
                return;
            } else {
                ((e65.q) u0Var.b().s(new y1(walletBalanceSaveUI, z0Var, dialogE))).p(new w1(walletBalanceSaveUI, dialogE));
                return;
            }
        }
        if (m0Var.f279727d != null) {
            g0Var.c(17084, 6);
            jf4.l0 l0Var = walletBalanceSaveUI.f167814s.f279727d;
            m2.j("MicroMsg.WalletBalanceSaveUI", "show open lqt alert", null);
            AppCompatActivity context = walletBalanceSaveUI.getContext();
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198335s = l0Var.f279716a;
            aVar.f198339w = c05.b.a(context).getString(R.string.f49311kr4);
            aVar.f198338v = c05.b.a(context).getString(R.string.kpr);
            aVar.E = new z1(walletBalanceSaveUI, l0Var);
            aVar.Z = true;
            aVar.F = new a2(walletBalanceSaveUI);
            com.tencent.mm.ui.widget.dialog.g0 g0Var2 = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
            g0Var2.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var2.f198412r);
            }
            g0Var2.show();
        }
    }
}
