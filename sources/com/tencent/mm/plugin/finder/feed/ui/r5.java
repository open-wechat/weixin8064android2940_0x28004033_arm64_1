package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class r5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderHorizontalVideoHalfFeedUI f104682d;

    public r5(FinderHorizontalVideoHalfFeedUI finderHorizontalVideoHalfFeedUI) {
        this.f104682d = finderHorizontalVideoHalfFeedUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104682d.onBackPressed();
        return true;
    }
}
