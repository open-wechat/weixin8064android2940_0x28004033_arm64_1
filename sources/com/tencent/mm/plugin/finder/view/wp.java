package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class wp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveMarqueeTextView f125286d;

    public wp(LiveMarqueeTextView liveMarqueeTextView) {
        this.f125286d = liveMarqueeTextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LiveMarqueeTextView.a(this.f125286d);
    }
}
