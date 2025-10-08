package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public class ci implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ lp3.d0 f151455d;

    public ci(SettingsModifyUserAuthUI settingsModifyUserAuthUI, lp3.d0 d0Var) {
        this.f151455d = d0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f151455d);
    }
}
