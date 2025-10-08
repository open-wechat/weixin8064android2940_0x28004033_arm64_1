package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class sg implements i23.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138808a;

    public sg(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138808a = luckyMoneyNewYearSendUIV2;
    }

    public void a(int i16, String str) {
        Integer numValueOf = Integer.valueOf(i16);
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138808a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onDetectStop ret:%s useTime:%s filePath:%s", numValueOf, Long.valueOf(luckyMoneyNewYearSendUIV2.N.getF138957r()), str);
        View view = luckyMoneyNewYearSendUIV2.f137736i;
        if (view != null) {
            view.post(new rg(this, i16, str));
        }
    }
}
