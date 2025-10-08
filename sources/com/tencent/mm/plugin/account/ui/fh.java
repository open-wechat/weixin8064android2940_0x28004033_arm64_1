package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class fh implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SimpleLoginUI f69541d;

    public fh(SimpleLoginUI simpleLoginUI) {
        this.f69541d = simpleLoginUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = SimpleLoginUI.f69351w;
        SimpleLoginUI simpleLoginUI = this.f69541d;
        boolean booleanExtra = simpleLoginUI.getIntent().getBooleanExtra("key_auto_login_wizard_exit", false);
        if (!booleanExtra) {
            simpleLoginUI.K6();
        }
        simpleLoginUI.N6(1);
        if (booleanExtra) {
            simpleLoginUI.L6(1);
        }
        return true;
    }
}
