package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class wh implements wk.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138991a;

    public wh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138991a = luckyMoneyNewYearSendUIV2;
    }

    @Override // wk.e
    public void onCompletion() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "voicePlayer onCompletion", null);
        View view = this.f138991a.f137736i;
        if (view != null) {
            view.post(new vh(this));
        }
    }
}
