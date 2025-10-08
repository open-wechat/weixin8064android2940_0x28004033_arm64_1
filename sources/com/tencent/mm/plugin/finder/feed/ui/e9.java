package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class e9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCreateVisitorModeUI f104206d;

    public e9(FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI) {
        this.f104206d = finderLiveCreateVisitorModeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI = this.f104206d;
        finderLiveCreateVisitorModeUI.hideVKB();
        finderLiveCreateVisitorModeUI.finish();
        return true;
    }
}
