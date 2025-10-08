package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class w8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderManagementUI f122212d;

    public w8(FinderManagementUI finderManagementUI) {
        this.f122212d = finderManagementUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f122212d.onBackPressed();
        return true;
    }
}
