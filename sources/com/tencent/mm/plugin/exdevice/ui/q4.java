package com.tencent.mm.plugin.exdevice.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class q4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceProfileUI f94085d;

    public q4(ExdeviceProfileUI exdeviceProfileUI) {
        this.f94085d = exdeviceProfileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ExdeviceProfileUI exdeviceProfileUI = this.f94085d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) exdeviceProfileUI.getContext(), 1, false);
        i1Var.f198461i = new i4(this);
        i1Var.f198469q = exdeviceProfileUI.G;
        i1Var.u();
        return true;
    }
}
