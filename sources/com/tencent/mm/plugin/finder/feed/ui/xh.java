package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class xh implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSeeLaterDetailUI f104896d;

    public xh(FinderSeeLaterDetailUI finderSeeLaterDetailUI) {
        this.f104896d = finderSeeLaterDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104896d.onBackPressed();
        return true;
    }
}
