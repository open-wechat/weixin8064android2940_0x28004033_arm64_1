package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class la implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsCreateAliasUI f151775d;

    public la(SettingsCreateAliasUI settingsCreateAliasUI) {
        this.f151775d = settingsCreateAliasUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        SettingsCreateAliasUI settingsCreateAliasUI = this.f151775d;
        if (settingsCreateAliasUI.f150976g != null) {
            rg0.j1.d().d(settingsCreateAliasUI.f150976g);
        }
    }
}
