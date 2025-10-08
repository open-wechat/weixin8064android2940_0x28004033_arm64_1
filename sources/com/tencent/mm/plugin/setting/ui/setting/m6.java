package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;

/* loaded from: classes9.dex */
public class m6 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelsimple.w0 f151803d;

    /* renamed from: e */
    public final /* synthetic */ SettingsAboutMicroMsgUI f151804e;

    public m6(SettingsAboutMicroMsgUI settingsAboutMicroMsgUI, com.tencent.mm.modelsimple.w0 w0Var) {
        this.f151804e = settingsAboutMicroMsgUI;
        this.f151803d = w0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        rg0.j1.d().d(this.f151803d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        SettingsAboutMicroMsgUI settingsAboutMicroMsgUI = this.f151804e;
        s1VarD.s(255, settingsAboutMicroMsgUI.f150882s);
        settingsAboutMicroMsgUI.f150882s = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = settingsAboutMicroMsgUI.f150881r;
        if (e4Var != null) {
            e4Var.d();
            settingsAboutMicroMsgUI.f150881r = null;
        }
        ProgressDialog progressDialog = settingsAboutMicroMsgUI.f150880q;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
        SettingsAboutMicroMsgUI.N6(settingsAboutMicroMsgUI);
        return false;
    }
}
