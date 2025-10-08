package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class b5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginIndepPass f69428d;

    public b5(LoginIndepPass loginIndepPass) {
        this.f69428d = loginIndepPass;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = LoginIndepPass.f69089u;
        this.f69428d.K6();
        return true;
    }
}
