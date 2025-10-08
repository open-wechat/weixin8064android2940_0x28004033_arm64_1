package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class vl implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderWxProfileShowUI f104829d;

    public vl(FinderWxProfileShowUI finderWxProfileShowUI) {
        this.f104829d = finderWxProfileShowUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderWxProfileShowUI finderWxProfileShowUI = this.f104829d;
        finderWxProfileShowUI.setResult(-1);
        finderWxProfileShowUI.finish();
        return true;
    }
}
