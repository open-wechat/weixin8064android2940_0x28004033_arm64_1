package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class w6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginUI f69919d;

    public w6(LoginUI loginUI) {
        this.f69919d = loginUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = LoginUI.I;
        LoginUI loginUI = this.f69919d;
        loginUI.hideVKB();
        l01.a.e(loginUI.f69124t);
        com.tencent.mm.pluginsdk.model.app.p5.f178798h = null;
        com.tencent.mm.pluginsdk.model.app.p5.f178799i = -1L;
        loginUI.finish();
        return true;
    }
}
