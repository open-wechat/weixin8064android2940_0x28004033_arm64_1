package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class og implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sg f138636d;

    public og(sg sgVar) {
        this.f138636d = sgVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        sg sgVar = this.f138636d;
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = sgVar.f138808a;
        luckyMoneyNewYearSendUIV2.f137735h2 = 10;
        luckyMoneyNewYearSendUIV2.L.setText(luckyMoneyNewYearSendUIV2.getContext().getString(R.string.goa, Integer.valueOf(sgVar.f138808a.f137735h2)));
        sgVar.f138808a.L.setVisibility(0);
        sgVar.f138808a.f137776x2.c(1000L, 1000L);
    }
}
