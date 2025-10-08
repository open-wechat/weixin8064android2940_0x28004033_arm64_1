package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class nk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveInfiniteLoopView f112615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f112616e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f112617f;

    public nk(FinderLiveInfiniteLoopView finderLiveInfiniteLoopView, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.c0 c0Var) {
        this.f112615d = finderLiveInfiniteLoopView;
        this.f112616e = f0Var;
        this.f112617f = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FinderLiveViewPager finderLiveViewPager = this.f112615d.f111141f;
        if (finderLiveViewPager != null) {
            finderLiveViewPager.setCurrentItem(this.f112616e.f292775d, this.f112617f.f292771d);
        } else {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
    }
}
