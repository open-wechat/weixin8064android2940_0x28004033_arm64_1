package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;

/* loaded from: classes9.dex */
public class dn implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p90.i f151505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f151506e;

    public dn(SettingsUI settingsUI, p90.i iVar) {
        this.f151506e = settingsUI;
        this.f151505d = iVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        rg0.j1.d().d((com.tencent.mm.modelbase.n1) this.f151505d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        SettingsUI settingsUI = this.f151506e;
        s1VarD.s(281, settingsUI.B);
        settingsUI.B = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = settingsUI.A;
        if (e4Var != null) {
            e4Var.d();
            settingsUI.A = null;
        }
        ProgressDialog progressDialog = settingsUI.f151330g;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        settingsUI.b7();
        return false;
    }
}
