package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class ai implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138049d;

    public ai(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138049d = luckyMoneyNewYearSendUIV2;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138049d;
        int i16 = luckyMoneyNewYearSendUIV2.f137735h2 - 1;
        luckyMoneyNewYearSendUIV2.f137735h2 = i16;
        if (i16 > 0) {
            luckyMoneyNewYearSendUIV2.L.setText(luckyMoneyNewYearSendUIV2.getContext().getString(R.string.goa, Integer.valueOf(luckyMoneyNewYearSendUIV2.f137735h2)));
            return true;
        }
        luckyMoneyNewYearSendUIV2.f137776x2.d();
        luckyMoneyNewYearSendUIV2.L.setVisibility(8);
        luckyMoneyNewYearSendUIV2.N.d();
        return true;
    }
}
