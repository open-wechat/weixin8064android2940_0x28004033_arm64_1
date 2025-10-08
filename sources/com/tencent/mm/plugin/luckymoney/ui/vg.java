package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class vg implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138923d;

    public vg(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138923d = luckyMoneyNewYearSendUIV2;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138923d;
        if (luckyMoneyNewYearSendUIV2.f137732f2) {
            g4Var.f(3, luckyMoneyNewYearSendUIV2.getContext().getResources().getString(R.string.m5z));
        } else {
            g4Var.f(1, luckyMoneyNewYearSendUIV2.getContext().getResources().getString(R.string.f48267gn0));
        }
        g4Var.d(2, -65536, luckyMoneyNewYearSendUIV2.getContext().getResources().getString(R.string.gjs));
    }
}
