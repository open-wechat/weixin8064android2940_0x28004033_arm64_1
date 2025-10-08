package com.tencent.mm.plugin.ipcall.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class r implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallAcitivityUI f134516d;

    public r(IPCallAcitivityUI iPCallAcitivityUI) {
        this.f134516d = iPCallAcitivityUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f134516d.finish();
        return true;
    }
}
