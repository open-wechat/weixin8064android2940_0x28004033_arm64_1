package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class j7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TeenModeVerifyPwdUI f163140d;

    public j7(TeenModeVerifyPwdUI teenModeVerifyPwdUI) {
        this.f163140d = teenModeVerifyPwdUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f163140d.onBackPressed();
        return true;
    }
}
