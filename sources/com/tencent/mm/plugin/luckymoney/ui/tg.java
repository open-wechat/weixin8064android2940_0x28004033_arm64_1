package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class tg implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ug f138840d;

    public tg(ug ugVar) {
        this.f138840d = ugVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ug ugVar = this.f138840d;
        if (ugVar.f138887d.f137747o2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "wait upload out of time", null);
            LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = ugVar.f138887d;
            luckyMoneyNewYearSendUIV2.f137747o2 = false;
            Dialog dialog = luckyMoneyNewYearSendUIV2.A1;
            if (dialog != null && dialog.isShowing()) {
                luckyMoneyNewYearSendUIV2.A1.dismiss();
            }
            tw4.u7.m(luckyMoneyNewYearSendUIV2.getContext(), luckyMoneyNewYearSendUIV2.getContext().getResources().getString(R.string.go_));
            luckyMoneyNewYearSendUIV2.f137739k2 = 1;
            luckyMoneyNewYearSendUIV2.f137760s2 = 1;
            luckyMoneyNewYearSendUIV2.h7();
        }
    }
}
