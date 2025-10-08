package com.tencent.mm.plugin.finder.live.view;

import android.widget.Scroller;

/* loaded from: classes12.dex */
public final class t7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveMarqueeTextView f110293d;

    /* renamed from: e */
    public final /* synthetic */ int f110294e;

    /* renamed from: f */
    public final /* synthetic */ int f110295f;

    /* renamed from: g */
    public final /* synthetic */ int f110296g;

    public t7(FinderLiveMarqueeTextView finderLiveMarqueeTextView, int i16, int i17, int i18) {
        this.f110293d = finderLiveMarqueeTextView;
        this.f110294e = i16;
        this.f110295f = i17;
        this.f110296g = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        FinderLiveMarqueeTextView finderLiveMarqueeTextView = this.f110293d;
        Scroller scroller = finderLiveMarqueeTextView.f109654d;
        kotlin.jvm.internal.o.d(scroller);
        scroller.startScroll(this.f110294e, 0, this.f110295f, 0, this.f110296g);
        finderLiveMarqueeTextView.invalidate();
        finderLiveMarqueeTextView.f109657g = false;
    }
}
