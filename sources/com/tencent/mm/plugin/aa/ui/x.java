package com.tencent.mm.plugin.aa.ui;

import android.view.MenuItem;

/* loaded from: classes8.dex */
public class x implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AAQueryListUI f68653d;

    public x(AAQueryListUI aAQueryListUI) {
        this.f68653d = aAQueryListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f68653d.finish();
        return false;
    }
}
