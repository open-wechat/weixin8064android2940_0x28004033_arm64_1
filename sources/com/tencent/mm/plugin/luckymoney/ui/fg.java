package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;

/* loaded from: classes10.dex */
public class fg implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUI f138274a;

    public fg(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI) {
        this.f138274a = luckyMoneyNewYearSendUI;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a
    public void a() throws Resources.NotFoundException {
        LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI = this.f138274a;
        h23.j.a(luckyMoneyNewYearSendUI, luckyMoneyNewYearSendUI.Q);
        luckyMoneyNewYearSendUI.R.dismiss();
    }
}
