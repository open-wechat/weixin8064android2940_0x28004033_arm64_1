package com.tencent.mm.plugin.aa.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AAEntranceUI f68425d;

    public e(AAEntranceUI aAEntranceUI) {
        this.f68425d = aAEntranceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f68425d.finish();
        return false;
    }
}
