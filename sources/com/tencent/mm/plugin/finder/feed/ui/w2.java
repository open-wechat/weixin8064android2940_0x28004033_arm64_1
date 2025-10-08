package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class w2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedRelatedTimelineUI f104842d;

    public w2(FinderFeedRelatedTimelineUI finderFeedRelatedTimelineUI) {
        this.f104842d = finderFeedRelatedTimelineUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderFeedRelatedTimelineUI.G;
        this.f104842d.c7();
        return true;
    }
}
