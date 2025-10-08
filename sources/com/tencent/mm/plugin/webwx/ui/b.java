package com.tencent.mm.plugin.webwx.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExtDeviceWXLoginUI f177803d;

    public b(ExtDeviceWXLoginUI extDeviceWXLoginUI) {
        this.f177803d = extDeviceWXLoginUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f177803d.finish();
        return true;
    }
}
