package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes10.dex */
public class LuckyMoneyEnvelopeTouchRecyclerView extends RecyclerView {
    public d4 U1;

    public LuckyMoneyEnvelopeTouchRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        d4 d4Var = this.U1;
        if (d4Var != null) {
            pl plVar = (pl) d4Var;
            plVar.getClass();
            if (motionEvent.getAction() == 0) {
                LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = plVar.f138690a;
                View viewN = luckyMoneyPickEnvelopeUI.E.n(luckyMoneyPickEnvelopeUI.f137864n);
                luckyMoneyPickEnvelopeUI.D = viewN;
                luckyMoneyPickEnvelopeUI.E.f137060f = viewN;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public LuckyMoneyEnvelopeTouchRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
