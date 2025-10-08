package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class tf implements wk.f {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f138839a;

    public tf(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2) {
        this.f138839a = luckyMoneyNewYearReceiveUIV2;
    }

    @Override // wk.f
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "voicePlayer onError", null);
        View view = this.f138839a.f137660i;
        if (view != null) {
            view.post(new sf(this));
        }
    }
}
