package com.tencent.mm.plugin.ipcall.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class k1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallCountryCodeSelectUI f134412d;

    public k1(IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI) {
        this.f134412d = iPCallCountryCodeSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f134412d.finish();
        return false;
    }
}
