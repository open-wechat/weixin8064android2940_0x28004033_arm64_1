package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class w0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderAndBizProfileUI f122204d;

    public w0(FinderAndBizProfileUI finderAndBizProfileUI) {
        this.f122204d = finderAndBizProfileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f122204d.finish();
        return false;
    }
}
