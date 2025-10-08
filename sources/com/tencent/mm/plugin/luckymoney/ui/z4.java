package com.tencent.mm.plugin.luckymoney.ui;

import androidx.recyclerview.widget.GridLayoutManager;

/* loaded from: classes10.dex */
public class z4 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b */
    public final /* synthetic */ GridLayoutManager f139082b;

    /* renamed from: c */
    public final /* synthetic */ LuckyMoneyHistoryEnvelopeUI f139083c;

    public z4(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI, GridLayoutManager gridLayoutManager) {
        this.f139083c = luckyMoneyHistoryEnvelopeUI;
        this.f139082b = gridLayoutManager;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        if (this.f139083c.f137443w.getItemViewType(i16) == 2) {
            return this.f139082b.f7537w;
        }
        return 1;
    }
}
