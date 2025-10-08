package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class zh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f139104d;

    public zh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f139104d = luckyMoneyNewYearSendUIV2;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f139104d;
        if (luckyMoneyNewYearSendUIV2.f137747o2) {
            int i16 = luckyMoneyNewYearSendUIV2.f137739k2;
            if (i16 == 4) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "afterUploadDoSend upload voice fail, tip retry", null);
                luckyMoneyNewYearSendUIV2.f137747o2 = false;
                Dialog dialog = luckyMoneyNewYearSendUIV2.A1;
                if (dialog != null && dialog.isShowing()) {
                    luckyMoneyNewYearSendUIV2.A1.dismiss();
                }
            } else if (i16 == 3) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "afterUploadDoSend upload voice success, now doSend", null);
                luckyMoneyNewYearSendUIV2.f137747o2 = false;
                luckyMoneyNewYearSendUIV2.R6(0);
            }
        }
        if (luckyMoneyNewYearSendUIV2.f137739k2 == 4) {
            tw4.u7.m(luckyMoneyNewYearSendUIV2.getContext(), luckyMoneyNewYearSendUIV2.getContext().getResources().getString(R.string.go_));
            luckyMoneyNewYearSendUIV2.f137760s2 = 1;
            luckyMoneyNewYearSendUIV2.h7();
        }
    }
}
