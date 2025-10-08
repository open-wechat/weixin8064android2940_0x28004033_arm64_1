package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class yh implements wk.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f139066a;

    public yh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f139066a = luckyMoneyNewYearSendUIV2;
    }

    @Override // wk.f
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "voicePlayer onError", null);
        View view = this.f139066a.f137736i;
        if (view != null) {
            view.post(new xh(this));
        }
    }
}
