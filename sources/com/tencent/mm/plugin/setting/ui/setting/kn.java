package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class kn implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f151753d;

    public kn(SettingsUI settingsUI) {
        this.f151753d = settingsUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = SettingsUI.C;
        this.f151753d.Z6();
    }
}
