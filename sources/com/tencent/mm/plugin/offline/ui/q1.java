package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import com.tencent.mm.R;
import tw4.d5;

/* loaded from: classes10.dex */
public class q1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143899d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(false);
        this.f143899d = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        OfflineAlertView offlineAlertView;
        if (view.getId() == R.id.peu || view.getId() == R.id.pau || view.getId() == R.id.paw) {
            int id6 = view.getId();
            WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143899d;
            if (id6 == R.id.peu && (offlineAlertView = walletOfflineCoinPurseUI.L1) != null && offlineAlertView.e()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "offlineAlertView is showing", null);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            OfflineAlertView offlineAlertView2 = walletOfflineCoinPurseUI.L1;
            if ((offlineAlertView2 == null || !offlineAlertView2.e()) && jCurrentTimeMillis - walletOfflineCoinPurseUI.f143707e >= 400 && pd3.l.k()) {
                int i16 = walletOfflineCoinPurseUI.f143709f;
                if (i16 == 2 || i16 == 1 || i16 == 7) {
                    return;
                }
                if (view.getId() == R.id.peu) {
                    walletOfflineCoinPurseUI.f143735r1 = false;
                } else if (view.getId() == R.id.pau || view.getId() == R.id.paw) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13958, 4);
                    walletOfflineCoinPurseUI.f143735r1 = true;
                }
                com.tencent.mm.wallet_core.ui.w wVar = walletOfflineCoinPurseUI.I1;
                if (wVar != null) {
                    if (wVar != null) {
                        wVar.f200892e = walletOfflineCoinPurseUI.f143732q1;
                        wVar.f200889b = walletOfflineCoinPurseUI.f143721m;
                        wVar.f200890c = walletOfflineCoinPurseUI.f143723n;
                        d5 d5Var = wVar.f200895h;
                        if (d5Var != null && d5Var.isShowing()) {
                            wVar.d();
                        }
                    }
                    walletOfflineCoinPurseUI.I1.c(view, walletOfflineCoinPurseUI.f143735r1);
                }
                walletOfflineCoinPurseUI.f143707e = jCurrentTimeMillis;
            }
        }
    }
}
