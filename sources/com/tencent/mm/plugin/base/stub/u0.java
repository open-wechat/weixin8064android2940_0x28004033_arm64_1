package com.tencent.mm.plugin.base.stub;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class u0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXEntryActivity f88383d;

    public u0(WXEntryActivity wXEntryActivity) {
        this.f88383d = wXEntryActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = WXEntryActivity.f88266z;
        this.f88383d.T6();
        return false;
    }
}
