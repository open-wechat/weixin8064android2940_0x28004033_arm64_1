package com.tencent.mm.plugin.webwx.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class o implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginDeviceListUI f177861d;

    public o(LoginDeviceListUI loginDeviceListUI) {
        this.f177861d = loginDeviceListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f177861d.finish();
        return true;
    }
}
