package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class xg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SetPwdUI f69959d;

    public xg(SetPwdUI setPwdUI) {
        this.f69959d = setPwdUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f69959d.S6();
        return true;
    }
}
