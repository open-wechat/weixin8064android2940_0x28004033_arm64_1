package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class qb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveBubbleLayoutCompatSlideEnter f124833d;

    public qb(FinderLiveBubbleLayoutCompatSlideEnter finderLiveBubbleLayoutCompatSlideEnter) {
        this.f124833d = finderLiveBubbleLayoutCompatSlideEnter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBubbleLayoutCompatSlideEnter", "cancelTask", null);
        FinderLiveBubbleLayoutCompatSlideEnter.d(this.f124833d);
    }
}
