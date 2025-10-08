package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class v1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderBaseGridFeedUI f104805d;

    public v1(FinderBaseGridFeedUI finderBaseGridFeedUI) {
        this.f104805d = finderBaseGridFeedUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104805d.onBackPressed();
        return true;
    }
}
