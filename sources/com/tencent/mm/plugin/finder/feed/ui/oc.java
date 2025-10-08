package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class oc implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorRoleUI f104590d;

    public oc(FinderLiveVisitorRoleUI finderLiveVisitorRoleUI) {
        this.f104590d = finderLiveVisitorRoleUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104590d.onBackPressed();
        return true;
    }
}
