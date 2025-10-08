package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class lf implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RegByMobileVoiceVerifyUI f69683d;

    public lf(RegByMobileVoiceVerifyUI regByMobileVoiceVerifyUI) {
        this.f69683d = regByMobileVoiceVerifyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        RegByMobileVoiceVerifyUI regByMobileVoiceVerifyUI = this.f69683d;
        regByMobileVoiceVerifyUI.hideVKB();
        regByMobileVoiceVerifyUI.finish();
        return true;
    }
}
