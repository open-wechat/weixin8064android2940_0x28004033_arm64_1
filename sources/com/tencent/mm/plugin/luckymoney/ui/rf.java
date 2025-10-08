package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class rf implements wk.e {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f138757a;

    public rf(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2) {
        this.f138757a = luckyMoneyNewYearReceiveUIV2;
    }

    @Override // wk.e
    public void onCompletion() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "voicePlayer onCompletion", null);
        View view = this.f138757a.f137660i;
        if (view != null) {
            view.post(new qf(this));
        }
    }
}
