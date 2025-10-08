package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.view.FinderHomeTabRedDotTipsBubbleView;

/* loaded from: classes2.dex */
public final class mf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHomeTabRedDotTipsBubbleView f98335d;

    public mf(FinderHomeTabRedDotTipsBubbleView finderHomeTabRedDotTipsBubbleView) {
        this.f98335d = finderHomeTabRedDotTipsBubbleView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f98335d.requestLayout();
    }
}
