package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class jn implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.w0 f151717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f151718e;

    public jn(SettingsUI settingsUI, com.tencent.mm.modelsimple.w0 w0Var) {
        this.f151718e = settingsUI;
        this.f151717d = w0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f151717d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        SettingsUI settingsUI = this.f151718e;
        s1VarD.s(255, settingsUI.f151336p);
        settingsUI.f151336p = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = settingsUI.f151334n;
        if (e4Var != null) {
            e4Var.d();
            settingsUI.f151334n = null;
        }
        ProgressDialog progressDialog = settingsUI.f151330g;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
