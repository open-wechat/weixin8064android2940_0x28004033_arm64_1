package com.tencent.mm.plugin.aa.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class v3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68632d;

    public v3(LaunchAAUI launchAAUI) {
        this.f68632d = launchAAUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f68632d.finish();
        return false;
    }
}
