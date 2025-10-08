package com.tencent.mm.plugin.finder.ui;

import android.view.View;

/* loaded from: classes13.dex */
public final class pe implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121923d;

    public pe(FinderSelectCoverUI finderSelectCoverUI) {
        this.f121923d = finderSelectCoverUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderSelectCoverUI finderSelectCoverUI = this.f121923d;
        View view = finderSelectCoverUI.f121025q;
        if (view == null) {
            kotlin.jvm.internal.o.o("contentLayout");
            throw null;
        }
        int measuredHeight = (view.getMeasuredHeight() - finderSelectCoverUI.f121036v1) / 2;
        View view2 = finderSelectCoverUI.f121045z;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("cropTopView");
            throw null;
        }
        view2.getLayoutParams().height = measuredHeight;
        View view3 = finderSelectCoverUI.A;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("cropBottomView");
            throw null;
        }
        view3.getLayoutParams().height = measuredHeight;
        View view4 = finderSelectCoverUI.f121025q;
        if (view4 != null) {
            view4.requestLayout();
        } else {
            kotlin.jvm.internal.o.o("contentLayout");
            throw null;
        }
    }
}
