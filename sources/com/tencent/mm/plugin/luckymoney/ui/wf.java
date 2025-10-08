package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class wf implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f138989d;

    public wf(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2) {
        this.f138989d = luckyMoneyNewYearReceiveUIV2;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = this.f138989d;
        tw4.u7.i(luckyMoneyNewYearReceiveUIV2.getContext(), luckyMoneyNewYearReceiveUIV2.getContext().getResources().getString(R.string.m63), R.raw.icons_outlined_volume_off);
    }
}
