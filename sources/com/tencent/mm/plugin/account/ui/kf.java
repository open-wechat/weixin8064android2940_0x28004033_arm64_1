package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class kf implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RegByMobileVoiceVerifySelectUI f69666d;

    public kf(RegByMobileVoiceVerifySelectUI regByMobileVoiceVerifySelectUI) {
        this.f69666d = regByMobileVoiceVerifySelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        RegByMobileVoiceVerifySelectUI regByMobileVoiceVerifySelectUI = this.f69666d;
        regByMobileVoiceVerifySelectUI.hideVKB();
        regByMobileVoiceVerifySelectUI.finish();
        return true;
    }
}
