package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyDetailUI;
import com.tencent.mm.plugin.luckymoney.ui.d7;
import com.tencent.mm.plugin.luckymoney.ui.l3;

/* loaded from: classes10.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137185d;

    public h(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137185d = envelopeAppBarLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        c75.s0 s0Var;
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137185d;
        if (!envelopeAppBarLayout.f137098w.g1(envelopeAppBarLayout.f137093t1) || (s0Var = (c75.s0) envelopeAppBarLayout.f137098w.o0(envelopeAppBarLayout.f137093t1)) == null) {
            return;
        }
        envelopeAppBarLayout.p(s0Var, envelopeAppBarLayout.f137093t1, true);
        if (envelopeAppBarLayout.i()) {
            d7 d7Var = (d7) envelopeAppBarLayout.U.component(d7.class);
            View view = s0Var.itemView;
            d7Var.getClass();
            View viewFindViewById = view != null ? view.findViewById(R.id.j0c) : null;
            if (viewFindViewById != null) {
                viewFindViewById.sendAccessibilityEvent(32768);
            }
            if (viewFindViewById != null) {
                viewFindViewById.announceForAccessibility(d7Var.getString(R.string.gjx));
                return;
            }
            return;
        }
        LuckyMoneyDetailUI luckyMoneyDetailUI = envelopeAppBarLayout.V;
        if (luckyMoneyDetailUI != null) {
            l3 l3Var = (l3) luckyMoneyDetailUI.component(l3.class);
            View view2 = s0Var.itemView;
            l3Var.getClass();
            View viewFindViewById2 = view2.findViewById(R.id.j0c);
            viewFindViewById2.sendAccessibilityEvent(32768);
            viewFindViewById2.announceForAccessibility(l3Var.getString(R.string.gjx));
        }
    }
}
