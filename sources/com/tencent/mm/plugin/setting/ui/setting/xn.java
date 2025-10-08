package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class xn implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.w0 f152200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f152201e;

    public xn(SettingsUI settingsUI, com.tencent.mm.modelsimple.w0 w0Var) {
        this.f152201e = settingsUI;
        this.f152200d = w0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f152200d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        SettingsUI settingsUI = this.f152201e;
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
