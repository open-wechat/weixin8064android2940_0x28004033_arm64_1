package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class ek implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveInfiniteLoopView f111705d;

    public ek(FinderLiveInfiniteLoopView finderLiveInfiniteLoopView) {
        this.f111705d = finderLiveInfiniteLoopView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveInfiniteLoopView finderLiveInfiniteLoopView = this.f111705d;
        FinderLiveInfiniteLoopView.a(finderLiveInfiniteLoopView);
        FinderLiveInfiniteLoopView.b(finderLiveInfiniteLoopView);
        finderLiveInfiniteLoopView.g();
    }
}
