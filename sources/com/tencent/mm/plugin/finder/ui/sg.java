package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class sg implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSettingProtectUI f122075d;

    public sg(FinderSettingProtectUI finderSettingProtectUI) {
        this.f122075d = finderSettingProtectUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            int i17 = FinderSettingProtectUI.f121103t;
            FinderSettingProtectUI finderSettingProtectUI = this.f122075d;
            finderSettingProtectUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("FinderSettingProtectUI", "modUserProtect close", null);
            finderSettingProtectUI.U6();
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            k32.q0.f286042e.s(false, finderSettingProtectUI.f121106s, finderSettingProtectUI.f121105r);
        }
    }
}
