package com.tencent.mm.plugin.wallet_core.ui;

import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.oj;

/* loaded from: classes8.dex */
public class j5 implements s44.g1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k5 f170327a;

    public j5(k5 k5Var) {
        this.f170327a = k5Var;
    }

    @Override // s44.g1
    public void onFinishAction(int i16, String str, e64.r0 r0Var) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "onFinishAction result :%s", Integer.valueOf(i16));
        k5 k5Var = this.f170327a;
        if (i16 != 0) {
            if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "onFinishAction click error", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24498, 4, k5Var.f170346m.f169997q);
                tw4.e1.x(k5Var.f170346m.getContext(), k5Var.f170346m.getContext().getString(R.string.ksj), "", k5Var.f170346m.getContext().getString(R.string.ke6), new i5(this));
                return;
            } else if (i16 != 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "onFinishAction default", null);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "onFinishAction click cancel", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24498, 2, k5Var.f170346m.f169997q);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "onFinishAction click ok", null);
        if (r0Var == null || r0Var.f219322d != 2) {
            return;
        }
        if (!oj.C() || com.tencent.mm.sdk.platformtools.x8.K0(k5Var.f170343g)) {
            CdnImageView cdnImageView = k5Var.f170346m.f170000r1;
            String str2 = k5Var.f170345i;
            int i17 = k5Var.f170344h;
            cdnImageView.b(str2, i17, i17, -1);
        } else {
            CdnImageView cdnImageView2 = k5Var.f170346m.f170000r1;
            String str3 = k5Var.f170343g;
            int i18 = k5Var.f170344h;
            cdnImageView2.b(str3, i18, i18, -1);
        }
        String str4 = r0Var.f219323e.f219361d;
        WalletOrderInfoNewUI walletOrderInfoNewUI = k5Var.f170346m;
        walletOrderInfoNewUI.f170002s1.setText(walletOrderInfoNewUI.getString(R.string.ksi, str4));
        k5Var.f170346m.f170004t1.setVisibility(8);
        k5Var.f170346m.f169998q1.setOnClickListener(null);
        k5Var.f170346m.f169998q1.setBackground(null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24498, 3, k5Var.f170346m.f169997q);
    }
}
