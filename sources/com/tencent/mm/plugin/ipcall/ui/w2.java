package com.tencent.mm.plugin.ipcall.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class w2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallPackageUI f134582d;

    public w2(IPCallPackageUI iPCallPackageUI) {
        this.f134582d = iPCallPackageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f134582d.finish();
        return true;
    }
}
