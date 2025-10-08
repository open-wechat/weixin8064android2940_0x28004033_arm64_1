package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class d5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyHistoryEnvelopeUI f138169d;

    public d5(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI) {
        this.f138169d = luckyMoneyHistoryEnvelopeUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI = this.f138169d;
        g4Var.d(0, luckyMoneyHistoryEnvelopeUI.getResources().getColor(R.color.f35373ac), luckyMoneyHistoryEnvelopeUI.getString(R.string.gmr));
    }
}
