package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.plugin.luckymoney.scaledLayout.ScaleLayoutManager;

/* loaded from: classes10.dex */
public class rk implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138765d;

    public rk(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI) {
        this.f138765d = luckyMoneyPickEnvelopeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f138765d;
        int i16 = luckyMoneyPickEnvelopeUI.f137876w;
        if (i16 >= 0 && i16 < luckyMoneyPickEnvelopeUI.f137865o.getItemCount()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "normal scroll\uff0cpos: %s", Integer.valueOf(luckyMoneyPickEnvelopeUI.f137876w));
            LuckyMoneyEnvelopeTouchRecyclerView luckyMoneyEnvelopeTouchRecyclerView = luckyMoneyPickEnvelopeUI.f137863m;
            ScaleLayoutManager scaleLayoutManager = luckyMoneyPickEnvelopeUI.f137864n;
            int iB0 = scaleLayoutManager.b0(luckyMoneyPickEnvelopeUI.f137876w);
            if (scaleLayoutManager.f137053y == 1) {
                luckyMoneyEnvelopeTouchRecyclerView.scrollBy(0, iB0);
            } else {
                luckyMoneyEnvelopeTouchRecyclerView.scrollBy(iB0, 0);
            }
        }
        Math.max(luckyMoneyPickEnvelopeUI.f137876w, 0);
        androidx.recyclerview.widget.t2 t2Var = luckyMoneyPickEnvelopeUI.I;
        if (t2Var == null) {
            luckyMoneyPickEnvelopeUI.I = new qk(this);
        } else {
            luckyMoneyPickEnvelopeUI.f137863m.U0(t2Var);
        }
        luckyMoneyPickEnvelopeUI.f137863m.f(luckyMoneyPickEnvelopeUI.I);
    }
}
