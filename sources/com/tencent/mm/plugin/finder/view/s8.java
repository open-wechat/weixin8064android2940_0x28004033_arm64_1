package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class s8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedAlbumView f124994d;

    public s8(FinderFeedAlbumView finderFeedAlbumView) {
        this.f124994d = finderFeedAlbumView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f124994d.requestLayout();
    }
}
