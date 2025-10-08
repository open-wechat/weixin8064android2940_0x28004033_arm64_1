package com.tencent.mm.plugin.ipcall.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class m2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallMsgUI f134465d;

    public m2(IPCallMsgUI iPCallMsgUI) {
        this.f134465d = iPCallMsgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f134465d.finish();
        return true;
    }
}
