package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class ig implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsModifyAliasUI f151670d;

    public ig(SettingsModifyAliasUI settingsModifyAliasUI) {
        this.f151670d = settingsModifyAliasUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f151670d.f151136o);
    }
}
