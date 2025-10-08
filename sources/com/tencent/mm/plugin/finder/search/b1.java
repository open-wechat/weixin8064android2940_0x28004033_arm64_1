package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class b1 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedSearchUI f118195d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f118196e;

    public b1(FinderFeedSearchUI finderFeedSearchUI, BaseFinderFeed baseFinderFeed) {
        this.f118195d = finderFeedSearchUI;
        this.f118196e = baseFinderFeed;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        BaseFinderFeed baseFinderFeed = this.f118196e;
        FinderFeedSearchUI finderFeedSearchUI = this.f118195d;
        if (FinderFeedSearchUI.T6(finderFeedSearchUI, baseFinderFeed)) {
            return;
        }
        g4Var.j(99, finderFeedSearchUI.getContext().getString(R.string.gyz), R.raw.finder_feed_dislike_new, finderFeedSearchUI.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_8), false);
    }
}
