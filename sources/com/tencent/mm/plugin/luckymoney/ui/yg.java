package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class yg implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f139065d;

    public yg(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f139065d = luckyMoneyNewYearSendUIV2;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        int i16 = this.f139065d.I1;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i16 == 1) {
            g4Var.a(1, R.string.gm6);
        }
        g4Var.a(2, R.string.gnk);
    }
}
