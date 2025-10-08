package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderDishesDetailUI f96140d;

    public d(FinderDishesDetailUI finderDishesDetailUI) {
        this.f96140d = finderDishesDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f96140d.finish();
        return false;
    }
}
