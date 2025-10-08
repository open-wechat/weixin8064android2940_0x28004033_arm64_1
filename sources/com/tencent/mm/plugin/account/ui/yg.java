package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class yg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SetPwdUI f69981d;

    public yg(SetPwdUI setPwdUI) {
        this.f69981d = setPwdUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SetPwdUI setPwdUI = this.f69981d;
        setPwdUI.getClass();
        if ((setPwdUI instanceof RegByMobileSetPwdUI) && setPwdUI.f69343i) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11868, 1);
        }
        setPwdUI.hideVKB();
        setPwdUI.setResult(0);
        setPwdUI.finish();
        return true;
    }
}
