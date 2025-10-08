package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class en implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p90.i f151539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f151540e;

    public en(SettingsUI settingsUI, p90.i iVar) {
        this.f151540e = settingsUI;
        this.f151539d = iVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d((com.tencent.mm.modelbase.n1) this.f151539d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        SettingsUI settingsUI = this.f151540e;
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
    }
}
