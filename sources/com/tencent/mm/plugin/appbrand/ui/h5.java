package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;

/* loaded from: classes8.dex */
public class h5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandLauncherUI f84535d;

    public h5(AppBrandLauncherUI appBrandLauncherUI) {
        this.f84535d = appBrandLauncherUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ((com.tencent.mm.plugin.websearch.r1) ((mh4.b1) bv4.n0.c(mh4.b1.class))).fa(com.tencent.mm.sdk.platformtools.a3.f181960a, new g5(this));
        return true;
    }
}
