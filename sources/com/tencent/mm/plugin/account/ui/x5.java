package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class x5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ LoginSelectUI f69943d;

    public x5(LoginSelectUI loginSelectUI) {
        this.f69943d = loginSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f69943d.finish();
        return true;
    }
}
