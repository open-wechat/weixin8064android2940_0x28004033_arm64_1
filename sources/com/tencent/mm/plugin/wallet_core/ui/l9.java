package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class l9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletVerifyCodeUI f170379d;

    public l9(WalletVerifyCodeUI walletVerifyCodeUI) {
        this.f170379d = walletVerifyCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletVerifyCodeUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletVerifyCodeUI walletVerifyCodeUI = this.f170379d;
        walletVerifyCodeUI.hideVKB();
        com.tencent.mm.wallet_core.model.s0 s0Var = walletVerifyCodeUI.f170093w;
        boolean z16 = false;
        if (walletVerifyCodeUI.f170090t) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "isCertInstalled passed", null);
        } else {
            rf4.t tVar = walletVerifyCodeUI.f170092v;
            int i16 = tVar.f345133a;
            if ((i16 == 1) && tVar.f345136d == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "tryToinstallCert isBlockInstall %s", s0Var);
                if (com.tencent.mm.sdk.platformtools.x8.K0(walletVerifyCodeUI.f170079f.getText())) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "tryToinstallCert isBlockInstall sms error %s", s0Var);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13731, 6);
                    walletVerifyCodeUI.doSceneProgress(new com.tencent.mm.wallet_core.model.t0(walletVerifyCodeUI.f170079f.getText(), walletVerifyCodeUI.getPayReqKey(), s0Var, true, com.tencent.mm.wallet_core.model.p1.c().f200624f));
                    z16 = true;
                }
            } else {
                if (i16 == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "tryToinstallCert isNeedInstall %s", s0Var);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13731, 6);
                    walletVerifyCodeUI.doSceneProgress(new com.tencent.mm.wallet_core.model.t0(walletVerifyCodeUI.f170079f.getText(), walletVerifyCodeUI.getPayReqKey(), s0Var, false, com.tencent.mm.wallet_core.model.p1.c().f200624f));
                    z16 = true;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "no need installcert", null);
                }
            }
        }
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletVerifyCodeUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            walletVerifyCodeUI.L6();
            ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletVerifyCodeUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
