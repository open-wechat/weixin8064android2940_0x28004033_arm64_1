package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class zd implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69997d;

    public zd(RegByMobileRegAIOUI regByMobileRegAIOUI) {
        this.f69997d = regByMobileRegAIOUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        RegByMobileRegAIOUI regByMobileRegAIOUI = this.f69997d;
        regByMobileRegAIOUI.hideVKB();
        int i16 = RegByMobileRegAIOUI.X;
        regByMobileRegAIOUI.Q6();
        regByMobileRegAIOUI.finish();
        return true;
    }
}
