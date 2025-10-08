package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes10.dex */
public class n0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallAddressUI f134469d;

    public n0(IPCallAddressUI iPCallAddressUI) {
        this.f134469d = iPCallAddressUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        IPCallAddressUI iPCallAddressUI = this.f134469d;
        if (iPCallAddressUI.f134070h == 1) {
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.r(new Intent(), iPCallAddressUI);
        } else {
            iPCallAddressUI.finish();
        }
        return true;
    }
}
