package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class yy implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewBottomSheetPanel f113737d;

    public yy(FinderLiveViewBottomSheetPanel finderLiveViewBottomSheetPanel) {
        this.f113737d = finderLiveViewBottomSheetPanel;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        StringBuilder sb6 = new StringBuilder("onGlobalLayout height: ");
        FinderLiveViewBottomSheetPanel finderLiveViewBottomSheetPanel = this.f113737d;
        sb6.append(finderLiveViewBottomSheetPanel.getHeight());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveViewBottomSheetPanel", sb6.toString(), null);
        ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).Sa(finderLiveViewBottomSheetPanel, finderLiveViewBottomSheetPanel.getHeight());
        finderLiveViewBottomSheetPanel.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
