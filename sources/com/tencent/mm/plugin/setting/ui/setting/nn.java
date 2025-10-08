package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;

/* loaded from: classes9.dex */
public class nn implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p90.i f151857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f151858e;

    public nn(SettingsUI settingsUI, p90.i iVar) {
        this.f151858e = settingsUI;
        this.f151857d = iVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        rg0.j1.d().d((com.tencent.mm.modelbase.n1) this.f151857d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        SettingsUI settingsUI = this.f151858e;
        s1VarD.s(281, settingsUI.f151332i);
        rg0.j1.d().s(282, settingsUI.f151333m);
        settingsUI.f151332i = null;
        settingsUI.f151333m = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = settingsUI.f151334n;
        if (e4Var != null) {
            e4Var.d();
            settingsUI.f151334n = null;
        }
        ProgressDialog progressDialog = settingsUI.f151330g;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
        settingsUI.Y6();
        return false;
    }
}
