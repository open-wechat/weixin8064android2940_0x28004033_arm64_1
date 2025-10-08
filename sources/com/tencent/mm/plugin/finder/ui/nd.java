package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class nd implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121855d;

    public nd(FinderSelectCoverUI finderSelectCoverUI) {
        this.f121855d = finderSelectCoverUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f121855d.finish();
        return true;
    }
}
