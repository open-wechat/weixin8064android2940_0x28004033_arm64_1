package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;

/* loaded from: classes10.dex */
public class sh implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138809a;

    public sh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138809a = luckyMoneyNewYearSendUIV2;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a
    public void a() throws Resources.NotFoundException {
        int i16 = LuckyMoneyNewYearSendUIV2.E2;
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138809a;
        h23.j.a(luckyMoneyNewYearSendUIV2.getContext(), luckyMoneyNewYearSendUIV2.M1);
        luckyMoneyNewYearSendUIV2.N1.dismiss();
    }
}
