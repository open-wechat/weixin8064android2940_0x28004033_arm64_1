package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class cf implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSelfQRCodeUI f121318d;

    public cf(FinderSelfQRCodeUI finderSelfQRCodeUI) {
        this.f121318d = finderSelfQRCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f121318d.finish();
        return true;
    }
}
