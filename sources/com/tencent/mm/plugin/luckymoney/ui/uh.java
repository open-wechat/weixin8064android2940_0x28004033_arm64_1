package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class uh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138888d;

    public uh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138888d = luckyMoneyNewYearSendUIV2;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = LuckyMoneyNewYearSendUIV2.E2;
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138888d;
        if (luckyMoneyNewYearSendUIV2.X6()) {
            luckyMoneyNewYearSendUIV2.Z.setChecked(false);
            luckyMoneyNewYearSendUIV2.f137749p0.setText(luckyMoneyNewYearSendUIV2.getResources().getString(R.string.f48276m62));
            luckyMoneyNewYearSendUIV2.f137774x0.setVisibility(0);
            luckyMoneyNewYearSendUIV2.S.setVisibility(8);
            return;
        }
        luckyMoneyNewYearSendUIV2.Z.setChecked(true);
        luckyMoneyNewYearSendUIV2.f137749p0.setText(luckyMoneyNewYearSendUIV2.getResources().getString(R.string.f48274m60));
        luckyMoneyNewYearSendUIV2.f137774x0.setVisibility(8);
        luckyMoneyNewYearSendUIV2.S.setVisibility(0);
    }
}
