package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class ga implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHomeTabFeedBackBubbleView f124242d;

    public ga(FinderHomeTabFeedBackBubbleView finderHomeTabFeedBackBubbleView) {
        this.f124242d = finderHomeTabFeedBackBubbleView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f124242d.a("timeout");
    }
}
