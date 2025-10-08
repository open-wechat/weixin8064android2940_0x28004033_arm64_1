package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WCPaySaftyClickReportStruct;

/* loaded from: classes10.dex */
public class v0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletIdCardCheckUI f169076d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(WalletIdCardCheckUI walletIdCardCheckUI) {
        super(false);
        this.f169076d = walletIdCardCheckUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        boolean z16;
        WalletIdCardCheckUI walletIdCardCheckUI = this.f169076d;
        if (walletIdCardCheckUI.f168883e.c(walletIdCardCheckUI.f168884f)) {
            z16 = true;
        } else {
            walletIdCardCheckUI.f168884f.setText(R.string.kia);
            walletIdCardCheckUI.f168884f.setTextColor(walletIdCardCheckUI.getResources().getColor(R.color.a2y));
            z16 = false;
        }
        if (z16) {
            walletIdCardCheckUI.f168884f.setVisibility(4);
        } else {
            tw4.e1.x(walletIdCardCheckUI.getContext(), walletIdCardCheckUI.getContext().getString(R.string.kia), "", walletIdCardCheckUI.getContext().getString(R.string.kmf), new z0(walletIdCardCheckUI));
        }
        walletIdCardCheckUI.f168884f.setVisibility(4);
        if (z16) {
            WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct = new WCPaySaftyClickReportStruct();
            wCPaySaftyClickReportStruct.f59182d = 1L;
            wCPaySaftyClickReportStruct.f59183e = 1L;
            wCPaySaftyClickReportStruct.k();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13731, 2);
            walletIdCardCheckUI.doSceneProgress(new com.tencent.mm.wallet_core.model.t0(walletIdCardCheckUI.f168883e.getText(), walletIdCardCheckUI.f168888m, ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().q(), com.tencent.mm.wallet_core.model.p1.c().f200624f));
        }
    }
}
