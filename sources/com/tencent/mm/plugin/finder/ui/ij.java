package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class ij implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderWxProfileJumpDetailUI f121704d;

    public ij(FinderWxProfileJumpDetailUI finderWxProfileJumpDetailUI) {
        this.f121704d = finderWxProfileJumpDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f121704d.finish();
        return true;
    }
}
