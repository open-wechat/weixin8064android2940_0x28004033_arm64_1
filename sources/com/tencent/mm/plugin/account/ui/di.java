package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class di implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ VerifyPwdUI f69491d;

    public di(VerifyPwdUI verifyPwdUI) {
        this.f69491d = verifyPwdUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f69491d.onBackPressed();
        return true;
    }
}
