package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class m9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveDelManagerUI f104532d;

    public m9(FinderLiveDelManagerUI finderLiveDelManagerUI) {
        this.f104532d = finderLiveDelManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104532d.finish();
        return true;
    }
}
