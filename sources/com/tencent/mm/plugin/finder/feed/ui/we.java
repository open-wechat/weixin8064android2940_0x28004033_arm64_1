package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class we implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderNewManagementUI f104856d;

    public we(FinderNewManagementUI finderNewManagementUI) {
        this.f104856d = finderNewManagementUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104856d.onBackPressed();
        return true;
    }
}
