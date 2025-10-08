package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class cg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiRelateListUI f104012d;

    public cg(FinderPoiRelateListUI finderPoiRelateListUI) {
        this.f104012d = finderPoiRelateListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104012d.finish();
        return true;
    }
}
