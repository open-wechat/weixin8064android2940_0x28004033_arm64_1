package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class sb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandVideoPreviewUI f84988d;

    public sb(AppBrandVideoPreviewUI appBrandVideoPreviewUI) {
        this.f84988d = appBrandVideoPreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f84988d.onBackPressed();
        return true;
    }
}
