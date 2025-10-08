package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes.dex */
public final class zc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorWhiteListUI f104960d;

    public zc(FinderLiveVisitorWhiteListUI finderLiveVisitorWhiteListUI) {
        this.f104960d = finderLiveVisitorWhiteListUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveVisitorWhiteListUI finderLiveVisitorWhiteListUI = this.f104960d;
        int iH = com.tencent.mm.ui.nk.h(finderLiveVisitorWhiteListUI.getContext());
        View view = finderLiveVisitorWhiteListUI.titleGroup;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (!j45.t.b(finderLiveVisitorWhiteListUI) && marginLayoutParams != null) {
            marginLayoutParams.topMargin = iH;
        }
        View view2 = finderLiveVisitorWhiteListUI.titleGroup;
        ViewParent parent = view2 != null ? view2.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.updateViewLayout(finderLiveVisitorWhiteListUI.titleGroup, marginLayoutParams);
        }
    }
}
