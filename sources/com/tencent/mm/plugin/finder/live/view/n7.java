package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes6.dex */
public final class n7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveLinkIndicator f110166d;

    public n7(FinderLiveLinkIndicator finderLiveLinkIndicator) {
        this.f110166d = finderLiveLinkIndicator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveLinkIndicator finderLiveLinkIndicator = this.f110166d;
        finderLiveLinkIndicator.f109630d.getLayoutParams().width = finderLiveLinkIndicator.f109631e.getMeasuredWidth();
        finderLiveLinkIndicator.f109630d.requestLayout();
    }
}
