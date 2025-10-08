package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTransferToPhoneActionReportStruct;

/* loaded from: classes10.dex */
public class f3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f143816d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(g3 g3Var) {
        super(false);
        this.f143816d = g3Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        g3 g3Var = this.f143816d;
        g3Var.f143825g.V1 = false;
        WCPayTransferToPhoneActionReportStruct wCPayTransferToPhoneActionReportStruct = new WCPayTransferToPhoneActionReportStruct();
        wCPayTransferToPhoneActionReportStruct.f59187d = 3L;
        wCPayTransferToPhoneActionReportStruct.k();
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(20);
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = g3Var.f143825g;
        int i16 = walletOfflineCoinPurseUI.f143744u1;
        if (i16 == 1) {
            al3.b.f4143a = 1;
        } else if (i16 != 2) {
            al3.b.f4143a = 0;
        } else {
            al3.b.f4143a = 21;
        }
        if (walletOfflineCoinPurseUI.Q1) {
            oq4.l.h(walletOfflineCoinPurseUI.getContext(), "remittance", ".mobile.ui.BankMobileRemittanceChooseUI");
        } else {
            if (((mq4.p) bv4.n0.c(mq4.p.class)).tryStartTransferToBankUseCase(null, null)) {
                return;
            }
            oq4.l.h(walletOfflineCoinPurseUI.getContext(), "remittance", ".bankcard.ui.BankRemitBankcardInputUI");
        }
    }
}
