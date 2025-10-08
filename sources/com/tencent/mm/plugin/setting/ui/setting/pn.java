package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;

/* loaded from: classes9.dex */
public class pn implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f151916d;

    public pn(SettingsUI settingsUI) {
        this.f151916d = settingsUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        SettingsUI settingsUI = this.f151916d;
        s1VarD.s(281, settingsUI.f151332i);
        rg0.j1.d().s(282, settingsUI.f151333m);
        settingsUI.f151332i = null;
        settingsUI.f151333m = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = settingsUI.f151335o;
        if (e4Var != null) {
            e4Var.d();
        }
        ProgressDialog progressDialog = settingsUI.f151330g;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
        settingsUI.Y6();
        return false;
    }
}
