package com.tencent.mm.plugin.ipcall.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class r0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallAllRecordUI f134517d;

    public r0(IPCallAllRecordUI iPCallAllRecordUI) {
        this.f134517d = iPCallAllRecordUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f134517d.finish();
        return true;
    }
}
