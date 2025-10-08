package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class jl extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138446b;

    public jl(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI) {
        this.f138446b = luckyMoneyPickEnvelopeUI;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f138446b;
        if (luckyMoneyPickEnvelopeUI.f137872s.getItemViewType(i16) == 2) {
            return luckyMoneyPickEnvelopeUI.f137871r.f7537w;
        }
        return 1;
    }
}
