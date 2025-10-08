package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes.dex */
public final class ld implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveWhiteListUI f104508d;

    public ld(FinderLiveWhiteListUI finderLiveWhiteListUI) {
        this.f104508d = finderLiveWhiteListUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveWhiteListUI finderLiveWhiteListUI = this.f104508d;
        int iH = com.tencent.mm.ui.nk.h(finderLiveWhiteListUI.getContext());
        View view = finderLiveWhiteListUI.f103661s;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = iH;
        }
        View view2 = finderLiveWhiteListUI.f103661s;
        ViewParent parent = view2 != null ? view2.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.updateViewLayout(finderLiveWhiteListUI.f103661s, marginLayoutParams);
        }
    }
}
