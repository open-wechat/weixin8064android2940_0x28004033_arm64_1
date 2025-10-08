package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class y4 extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyHistoryEnvelopeUI f139049a;

    public y4(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI) {
        this.f139049a = luckyMoneyHistoryEnvelopeUI;
    }

    @Override // s65.o3
    public void b(int i16) {
        this.f139049a.runOnUiThread(new w4(this));
    }

    @Override // s65.o3
    public void c(s65.q3 q3Var) {
        LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI = this.f139049a;
        if (luckyMoneyHistoryEnvelopeUI.A) {
            return;
        }
        luckyMoneyHistoryEnvelopeUI.f137441u.H(null);
    }
}
