package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class ec implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveTextIndicator f109918d;

    public ec(FinderLiveTextIndicator finderLiveTextIndicator) {
        this.f109918d = finderLiveTextIndicator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderLiveTextIndicator.f109741o;
        StringBuilder sb6 = new StringBuilder("post tab1Tv.measuredWidth:");
        FinderLiveTextIndicator finderLiveTextIndicator = this.f109918d;
        sb6.append(finderLiveTextIndicator.f109742d.getMeasuredWidth());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveTextIndicator", sb6.toString(), null);
        finderLiveTextIndicator.f109748m.getLayoutParams().width = finderLiveTextIndicator.f109742d.getMeasuredWidth();
    }
}
