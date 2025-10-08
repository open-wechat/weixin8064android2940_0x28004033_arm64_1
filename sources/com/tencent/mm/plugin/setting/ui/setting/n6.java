package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class n6 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelsimple.w0 f151843d;

    /* renamed from: e */
    public final /* synthetic */ SettingsAboutMicroMsgUI f151844e;

    public n6(SettingsAboutMicroMsgUI settingsAboutMicroMsgUI, com.tencent.mm.modelsimple.w0 w0Var) {
        this.f151844e = settingsAboutMicroMsgUI;
        this.f151843d = w0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f151843d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        SettingsAboutMicroMsgUI settingsAboutMicroMsgUI = this.f151844e;
        s1VarD.s(255, settingsAboutMicroMsgUI.f150882s);
        settingsAboutMicroMsgUI.f150882s = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = settingsAboutMicroMsgUI.f150881r;
        if (e4Var != null) {
            e4Var.d();
            settingsAboutMicroMsgUI.f150881r = null;
        }
        ProgressDialog progressDialog = settingsAboutMicroMsgUI.f150880q;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
