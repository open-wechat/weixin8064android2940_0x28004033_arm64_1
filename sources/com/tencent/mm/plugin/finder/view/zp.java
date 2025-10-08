package com.tencent.mm.plugin.finder.view;

import android.animation.ValueAnimator;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class zp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveMarqueeTextView f125443d;

    public zp(LiveMarqueeTextView liveMarqueeTextView) {
        this.f125443d = liveMarqueeTextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LiveMarqueeTextView liveMarqueeTextView = this.f125443d;
        if (!liveMarqueeTextView.f123720d.isEmpty()) {
            liveMarqueeTextView.f123723g = 0.0f;
            if (liveMarqueeTextView.f123721e >= ((ArrayList) liveMarqueeTextView.f123720d).size() - 1) {
                liveMarqueeTextView.f123721e++;
                liveMarqueeTextView.b();
                return;
            }
            liveMarqueeTextView.f123721e++;
            ValueAnimator valueAnimator = liveMarqueeTextView.f123726m;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        }
    }
}
