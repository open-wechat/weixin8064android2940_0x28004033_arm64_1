package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class jb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePostSecurityUI f104448d;

    public jb(FinderLivePostSecurityUI finderLivePostSecurityUI) {
        this.f104448d = finderLivePostSecurityUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104448d.finish();
        return true;
    }
}
