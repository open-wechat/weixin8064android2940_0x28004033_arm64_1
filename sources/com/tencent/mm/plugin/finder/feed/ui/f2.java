package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class f2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderErrorTipUI f104247d;

    public f2(FinderErrorTipUI finderErrorTipUI) {
        this.f104247d = finderErrorTipUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104247d.finish();
        return false;
    }
}
