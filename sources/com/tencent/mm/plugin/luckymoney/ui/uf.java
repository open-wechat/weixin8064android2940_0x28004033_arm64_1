package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class uf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f138886d;

    public uf(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2) {
        this.f138886d = luckyMoneyNewYearReceiveUIV2;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = this.f138886d;
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var = luckyMoneyNewYearReceiveUIV2.L1;
        if (y5Var == null || y5Var.f137012s == 5) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "mReceiveScene is null or expired, no neet play", null);
        } else if (luckyMoneyNewYearReceiveUIV2.H1) {
            int i16 = luckyMoneyNewYearReceiveUIV2.G1;
            if (i16 == 4) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "afterDownloadPlay download voice fail, tip retry", null);
                luckyMoneyNewYearReceiveUIV2.H1 = false;
                com.tencent.mm.ui.widget.dialog.r3 r3Var = luckyMoneyNewYearReceiveUIV2.B;
                if (r3Var != null && r3Var.isShowing()) {
                    luckyMoneyNewYearReceiveUIV2.B.dismiss();
                }
                tw4.u7.m(luckyMoneyNewYearReceiveUIV2.getContext(), luckyMoneyNewYearReceiveUIV2.getContext().getResources().getString(R.string.f48253gk4));
            } else if (i16 == 3) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "afterUploadDoSend upload voice success, now doSend", null);
                LuckyMoneyNewYearReceiveUIV2.M6(luckyMoneyNewYearReceiveUIV2);
            }
        }
        if (luckyMoneyNewYearReceiveUIV2.G1 == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "download voice fail, tip retry", null);
        }
    }
}
