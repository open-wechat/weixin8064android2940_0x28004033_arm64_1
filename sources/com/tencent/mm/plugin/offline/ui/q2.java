package com.tencent.mm.plugin.offline.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import tw4.t4;

/* loaded from: classes10.dex */
public class q2 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f143900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143901e;

    public q2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI, List list) {
        this.f143901e = walletOfflineCoinPurseUI;
        this.f143900d = list;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Throwable {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143901e;
        if (walletOfflineCoinPurseUI.B1 != null) {
            walletOfflineCoinPurseUI.f143704b2 = null;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_OFFLINE_PREFER_CARD_CHANGE_WORDING_STRING_SYNC, "");
            walletOfflineCoinPurseUI.l7();
            final Bankcard bankcard = (Bankcard) this.f143900d.get(i16);
            if (bankcard.field_bindSerial.equals(walletOfflineCoinPurseUI.f143740t)) {
                walletOfflineCoinPurseUI.B1.c();
            } else {
                walletOfflineCoinPurseUI.S6(bankcard, true, new Runnable() { // from class: com.tencent.mm.plugin.offline.ui.q2$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI2 = this.f143902d.f143901e;
                        walletOfflineCoinPurseUI2.B1.c();
                        Bankcard bankcard2 = bankcard;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "click mmBottomSheet card\uff1a%s,status\uff1a%s", bankcard2.field_bindSerial, Integer.valueOf(bankcard2.field_defaultCardState));
                        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var.c(14515, 3);
                        if (!x8.K0(bankcard2.field_forbid_title) || !x8.K0(bankcard2.field_forbidWord) || !bankcard2.field_support_micropay) {
                            g0Var.c(14515, 4);
                        }
                        if (bankcard2.I0()) {
                            walletOfflineCoinPurseUI2.f143755y1 = false;
                            WalletOfflineCoinPurseUI.W6(3);
                        }
                    }
                });
            }
        }
    }
}
