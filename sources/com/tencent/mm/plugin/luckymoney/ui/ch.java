package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ch implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138147d;

    public ch(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138147d = luckyMoneyNewYearSendUIV2;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138147d;
        tw4.u7.i(luckyMoneyNewYearSendUIV2.getContext(), luckyMoneyNewYearSendUIV2.getContext().getResources().getString(R.string.f48281m63), R.raw.icons_outlined_volume_off);
    }
}
