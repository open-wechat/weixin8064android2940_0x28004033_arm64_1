package com.tencent.mm.plugin.finder.live.widget;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class vx implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f113478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveTaskBannerViewNew f113479e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f113480f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f113481g;

    public vx(int i16, FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNew, di5.a aVar, String str) {
        this.f113478d = i16;
        this.f113479e = finderLiveTaskBannerViewNew;
        this.f113480f = aVar;
        this.f113481g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNew = this.f113479e;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f113478d, finderLiveTaskBannerViewNew.getEdge13A());
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new tx(finderLiveTaskBannerViewNew));
        valueAnimatorOfInt.addListener(new ux(this.f113480f, finderLiveTaskBannerViewNew, this.f113481g));
        valueAnimatorOfInt.start();
    }
}
