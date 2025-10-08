package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class gk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveInfiniteLoopView f111901d;

    public gk(FinderLiveInfiniteLoopView finderLiveInfiniteLoopView) {
        this.f111901d = finderLiveInfiniteLoopView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FinderLiveViewPager finderLiveViewPager = this.f111901d.f111141f;
        if (finderLiveViewPager != null) {
            finderLiveViewPager.setCurrentItem(r0.f111147o.size() - 2, false);
        } else {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
    }
}
