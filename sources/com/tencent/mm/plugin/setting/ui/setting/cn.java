package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;

/* loaded from: classes9.dex */
public class cn implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f151461d;

    public cn(SettingsUI settingsUI) {
        this.f151461d = settingsUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        SettingsUI settingsUI = this.f151461d;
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
    }
}
