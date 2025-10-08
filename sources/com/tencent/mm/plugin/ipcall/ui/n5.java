package com.tencent.mm.plugin.ipcall.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class n5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallUserProfileUI f134473d;

    public n5(IPCallUserProfileUI iPCallUserProfileUI) {
        this.f134473d = iPCallUserProfileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f134473d.finish();
        return true;
    }
}
