package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class em implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fm f111707d;

    public em(fm fmVar) {
        this.f111707d = fmVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        StringBuilder sb6 = new StringBuilder("onGlobalLayout height: ");
        fm fmVar = this.f111707d;
        View view = fmVar.f198618f;
        sb6.append(view != null ? Integer.valueOf(view.getHeight()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMMCustomHalfBottomDialog", sb6.toString(), null);
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        View view2 = fmVar.f198618f;
        ((f12.a1) qaVar).Sa(fmVar, view2 != null ? view2.getHeight() : 0);
        View view3 = fmVar.f198618f;
        if (view3 == null || (viewTreeObserver = view3.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this);
    }
}
