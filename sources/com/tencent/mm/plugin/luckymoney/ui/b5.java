package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.em3;

/* loaded from: classes10.dex */
public class b5 implements c75.y {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyHistoryEnvelopeUI f138100d;

    public b5(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI) {
        this.f138100d = luckyMoneyHistoryEnvelopeUI;
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 c2Var, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "long click envelope: %s", Integer.valueOf(i16));
        c75.c cVar = (c75.c) ((c75.s0) h3Var).f20435i;
        if (cVar instanceof f5) {
            em3 em3Var = ((f5) cVar).f138257d;
            int i17 = LuckyMoneyHistoryEnvelopeUI.D;
            LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI = this.f138100d;
            luckyMoneyHistoryEnvelopeUI.getClass();
            if (em3Var != null) {
                if ("0".equals(em3Var.f398298f)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "can not delete default envelope", null);
                } else {
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) luckyMoneyHistoryEnvelopeUI.getContext(), 1, true);
                    TextView textView = new TextView(luckyMoneyHistoryEnvelopeUI.getContext());
                    textView.setPadding(0, 0, 0, is4.a.b(luckyMoneyHistoryEnvelopeUI.getContext(), 9));
                    textView.setMinHeight(is4.a.h(luckyMoneyHistoryEnvelopeUI.getContext(), R.dimen.v));
                    textView.setTextSize(14.0f);
                    textView.setTextColor(luckyMoneyHistoryEnvelopeUI.getResources().getColor(R.color.t_));
                    textView.setText(R.string.gms);
                    textView.setGravity(81);
                    i1Var.r(textView, true);
                    i1Var.f198461i = new d5(luckyMoneyHistoryEnvelopeUI);
                    i1Var.f198469q = new e5(luckyMoneyHistoryEnvelopeUI, em3Var);
                    i1Var.u();
                }
            }
        }
        return false;
    }
}
