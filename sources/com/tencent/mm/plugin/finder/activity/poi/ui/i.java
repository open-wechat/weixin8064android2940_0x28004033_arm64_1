package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderGroupBuyUI f96163d;

    public i(FinderGroupBuyUI finderGroupBuyUI) {
        this.f96163d = finderGroupBuyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f96163d.finish();
        return false;
    }
}
