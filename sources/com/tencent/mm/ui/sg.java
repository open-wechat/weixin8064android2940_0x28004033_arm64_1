package com.tencent.mm.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class sg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SearchBarUI f196641d;

    public sg(SearchBarUI searchBarUI) {
        this.f196641d = searchBarUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f196641d.finish();
        return true;
    }
}
