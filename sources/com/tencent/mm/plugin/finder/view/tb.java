package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class tb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveBubbleLayoutCompatSlideEnter f125076d;

    /* renamed from: e */
    public final /* synthetic */ int f125077e;

    public tb(FinderLiveBubbleLayoutCompatSlideEnter finderLiveBubbleLayoutCompatSlideEnter, int i16) {
        this.f125076d = finderLiveBubbleLayoutCompatSlideEnter;
        this.f125077e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveBubbleLayoutCompatSlideEnter finderLiveBubbleLayoutCompatSlideEnter = this.f125076d;
        FinderLiveBubbleLayoutCompatSlideEnter.d(finderLiveBubbleLayoutCompatSlideEnter);
        if (this.f125077e == 1) {
            finderLiveBubbleLayoutCompatSlideEnter.postDelayed(new sb(finderLiveBubbleLayoutCompatSlideEnter), 0L);
        }
    }
}
