package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class fk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveInfiniteLoopView f111818d;

    public fk(FinderLiveInfiniteLoopView finderLiveInfiniteLoopView) {
        this.f111818d = finderLiveInfiniteLoopView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FinderLiveViewPager finderLiveViewPager = this.f111818d.f111141f;
        if (finderLiveViewPager != null) {
            finderLiveViewPager.setCurrentItem(1, false);
        } else {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
    }
}
