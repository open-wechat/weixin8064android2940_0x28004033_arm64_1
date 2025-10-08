package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderAccountManagent f104193d;

    public e(FinderAccountManagent finderAccountManagent) {
        this.f104193d = finderAccountManagent;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104193d.finish();
        return true;
    }
}
