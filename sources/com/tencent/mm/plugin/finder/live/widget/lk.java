package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class lk implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveInfiniteLoopView f112428d;

    public lk(FinderLiveInfiniteLoopView finderLiveInfiniteLoopView) {
        this.f112428d = finderLiveInfiniteLoopView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveInfiniteLoopView finderLiveInfiniteLoopView = this.f112428d;
        FinderLiveInfiniteLoopView.a(finderLiveInfiniteLoopView);
        FinderLiveInfiniteLoopView.b(finderLiveInfiniteLoopView);
        finderLiveInfiniteLoopView.g();
    }
}
