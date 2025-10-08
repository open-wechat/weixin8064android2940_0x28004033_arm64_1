package com.tencent.mm.plugin.exdevice.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceAddDataSourceUI f93876d;

    public d(ExdeviceAddDataSourceUI exdeviceAddDataSourceUI) {
        this.f93876d = exdeviceAddDataSourceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f93876d.finish();
        return true;
    }
}
