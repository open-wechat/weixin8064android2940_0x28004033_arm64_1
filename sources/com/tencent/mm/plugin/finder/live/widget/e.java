package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f111634d;

    public e(f fVar) {
        this.f111634d = fVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        StringBuilder sb6 = new StringBuilder("onGlobalLayout height: ");
        f fVar = this.f111634d;
        sb6.append(fVar.f111735g.f389043d.getHeight());
        com.tencent.mm.sdk.platformtools.m2.j("BaseBottomPanelSheet", sb6.toString(), null);
        ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).Sa(fVar, fVar.f111735g.f389043d.getHeight());
        fVar.f111735g.f389043d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
