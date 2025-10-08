package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.view.MMPAGView;

/* loaded from: classes10.dex */
public final class ei implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f138226d;

    /* renamed from: e */
    public final /* synthetic */ String f138227e;

    /* renamed from: f */
    public final /* synthetic */ LuckyMoneyNewYearStateReceiveUI f138228f;

    public ei(String str, String str2, LuckyMoneyNewYearStateReceiveUI luckyMoneyNewYearStateReceiveUI) {
        this.f138226d = str;
        this.f138227e = str2;
        this.f138228f = luckyMoneyNewYearStateReceiveUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f138226d;
        String str2 = this.f138227e;
        LuckyMoneyNewYearStateReceiveUI luckyMoneyNewYearStateReceiveUI = this.f138228f;
        MMPAGView mMPAGView = luckyMoneyNewYearStateReceiveUI.f137798w;
        if (mMPAGView != null) {
            com.tencent.mm.plugin.luckymoney.model.r4.m(str, str2, mMPAGView, null, luckyMoneyNewYearStateReceiveUI.C, luckyMoneyNewYearStateReceiveUI.D);
        } else {
            kotlin.jvm.internal.o.o("pagVideoView");
            throw null;
        }
    }
}
