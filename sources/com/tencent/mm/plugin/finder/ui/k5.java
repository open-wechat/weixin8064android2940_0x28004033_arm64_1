package com.tencent.mm.plugin.finder.ui;

import android.view.View;

/* loaded from: classes.dex */
public final class k5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderFansListUI f121742d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(FinderFansListUI finderFansListUI) {
        super(2);
        this.f121742d = finderFansListUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean z16;
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(view, "view");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (!z16) {
            FinderFansListUI finderFansListUI = this.f121742d;
            finderFansListUI.f120890y = w5.a(finderFansListUI.f120884s.getItem(iIntValue), finderFansListUI, new j5(finderFansListUI));
        }
        return oh5.f0.f319900a;
    }
}
