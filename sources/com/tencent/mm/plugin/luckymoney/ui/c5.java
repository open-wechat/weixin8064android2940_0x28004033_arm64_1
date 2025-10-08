package com.tencent.mm.plugin.luckymoney.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes10.dex */
public class c5 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final int f138128d = ba5.c.a(4);

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyHistoryEnvelopeUI f138129e;

    public c5(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI) {
        this.f138129e = luckyMoneyHistoryEnvelopeUI;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        int iCeil = (int) Math.ceil(this.f138129e.f137444x.size() / 2.0f);
        int iT0 = recyclerView.t0(view);
        int iCeil2 = (int) Math.ceil((iT0 + 1) / 2.0f);
        int i16 = this.f138128d;
        if (iCeil2 == 0) {
            rect.top = i16 * 2;
            rect.bottom = i16 * 2;
        } else if (iCeil2 == iCeil) {
            rect.top = i16;
            rect.bottom = i16 * 2;
        } else {
            rect.top = i16;
            rect.bottom = i16;
        }
        if (iT0 % 2 == 0) {
            rect.left = i16 * 2;
            rect.right = i16;
        } else {
            rect.left = i16;
            rect.right = i16 * 2;
        }
    }
}
