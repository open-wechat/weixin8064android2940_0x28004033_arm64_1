package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class vc implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorRoleUI f104819d;

    public vc(FinderLiveVisitorRoleUI finderLiveVisitorRoleUI) {
        this.f104819d = finderLiveVisitorRoleUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderLiveVisitorRoleUI finderLiveVisitorRoleUI = this.f104819d;
        kotlinx.coroutines.l.d(finderLiveVisitorRoleUI.f103635u, null, null, new uc(finderLiveVisitorRoleUI, null), 3, null);
        return true;
    }
}
