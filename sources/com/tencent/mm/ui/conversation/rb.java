package com.tencent.mm.ui.conversation;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class rb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingCheckUnProcessWalletConvUI f195191d;

    public rb(SettingCheckUnProcessWalletConvUI settingCheckUnProcessWalletConvUI) {
        this.f195191d = settingCheckUnProcessWalletConvUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f195191d.finish();
        return false;
    }
}
