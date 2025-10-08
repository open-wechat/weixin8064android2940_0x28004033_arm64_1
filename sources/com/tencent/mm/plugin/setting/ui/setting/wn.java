package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;

/* loaded from: classes9.dex */
public class wn implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.w0 f152168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f152169e;

    public wn(SettingsUI settingsUI, com.tencent.mm.modelsimple.w0 w0Var) {
        this.f152169e = settingsUI;
        this.f152168d = w0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        rg0.j1.d().d(this.f152168d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        SettingsUI settingsUI = this.f152169e;
        s1VarD.s(255, settingsUI.f151336p);
        settingsUI.f151336p = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = settingsUI.f151334n;
        if (e4Var != null) {
            e4Var.d();
            settingsUI.f151334n = null;
        }
        ProgressDialog progressDialog = settingsUI.f151330g;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
        settingsUI.O6(true);
        return false;
    }
}
