package com.tencent.mm.ui.tools;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public class xa implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197512d;

    public xa(ShowVideoUI showVideoUI) {
        this.f197512d = showVideoUI;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ShowVideoUI showVideoUI = this.f197512d;
        showVideoUI.f196978o.getViewTreeObserver().removeOnPreDrawListener(this);
        showVideoUI.f196987x.c(showVideoUI.f196978o, showVideoUI.f196977n, new wa(this));
        return true;
    }
}
