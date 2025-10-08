package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jx;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class l1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143858d;

    public l1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        this.f143858d = walletOfflineCoinPurseUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/offline/ui/WalletOfflineCoinPurseUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "click jump info layout", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14515, 6);
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143858d;
        m3 m3Var = walletOfflineCoinPurseUI.T;
        if (m3Var.f143876f == 1 && !x8.K0(m3Var.f143873c)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "jump to tinyapp, username : %s", walletOfflineCoinPurseUI.T.f143873c);
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            m3 m3Var2 = walletOfflineCoinPurseUI.T;
            String str = m3Var2.f143873c;
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = str;
            String str2 = m3Var2.f143874d;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            jxVar.f213337b = str2;
            jxVar.f213339d = 1137;
            jxVar.f213338c = 0;
            startAppBrandUIFromOuterEvent.e();
        } else {
            m3 m3Var3 = walletOfflineCoinPurseUI.T;
            if (m3Var3.f143876f == 2 && !x8.K0(m3Var3.f143875e)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "jump to h5 : %s", walletOfflineCoinPurseUI.T.f143875e);
                com.tencent.mm.wallet_core.ui.r1.a0(walletOfflineCoinPurseUI.getContext(), walletOfflineCoinPurseUI.T.f143875e, false);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/offline/ui/WalletOfflineCoinPurseUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
