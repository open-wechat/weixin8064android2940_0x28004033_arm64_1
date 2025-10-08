package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class ig implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUI f138407d;

    public ig(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI) {
        this.f138407d = luckyMoneyNewYearSendUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        int i16 = this.f138407d.L;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i16 == 1) {
            g4Var.a(1, R.string.gm6);
        }
        g4Var.a(2, R.string.gnk);
    }
}
