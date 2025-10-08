package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class f7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLikeFeedGridUI f104252d;

    public f7(FinderLikeFeedGridUI finderLikeFeedGridUI) {
        this.f104252d = finderLikeFeedGridUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104252d.onBackPressed();
        return true;
    }
}
