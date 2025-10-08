package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class u9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderModifyNameUI f122151d;

    public u9(FinderModifyNameUI finderModifyNameUI) {
        this.f122151d = finderModifyNameUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f122151d.finish();
        return true;
    }
}
