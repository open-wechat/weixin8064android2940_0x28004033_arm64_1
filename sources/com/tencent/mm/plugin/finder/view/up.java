package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class up implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveMarqueeTextView f125148d;

    public up(LiveMarqueeTextView liveMarqueeTextView) {
        this.f125148d = liveMarqueeTextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LiveMarqueeTextView.a(this.f125148d);
    }
}
