package com.tencent.mm.ui.tools;

import androidx.core.widget.NestedScrollView;

/* loaded from: classes10.dex */
public class r6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NestedScrollView f197389d;

    public r6(NestedScrollView nestedScrollView) {
        this.f197389d = nestedScrollView;
    }

    @Override // java.lang.Runnable
    public void run() {
        NestedScrollView nestedScrollView = this.f197389d;
        if (nestedScrollView != null) {
            nestedScrollView.t(0 - nestedScrollView.getScrollX(), nestedScrollView.getBottom() - nestedScrollView.getScrollY(), 250, false);
        }
    }
}
