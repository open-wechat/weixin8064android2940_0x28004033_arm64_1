package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class j7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandStorageUsageUI f84579d;

    public j7(AppBrandStorageUsageUI appBrandStorageUsageUI) {
        this.f84579d = appBrandStorageUsageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f84579d.finish();
        return true;
    }
}
