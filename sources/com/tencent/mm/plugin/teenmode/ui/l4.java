package com.tencent.mm.plugin.teenmode.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes.dex */
public class l4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMain f163160d;

    public l4(SettingsTeenModeMain settingsTeenModeMain) {
        this.f163160d = settingsTeenModeMain;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f163160d.getContext(), 1, false);
        i1Var.f198461i = new i4(this);
        i1Var.f198469q = new k4(this);
        i1Var.u();
        return true;
    }
}
