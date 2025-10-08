package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class on implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p90.i f151886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsUI f151887e;

    public on(SettingsUI settingsUI, p90.i iVar) {
        this.f151887e = settingsUI;
        this.f151886d = iVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d((com.tencent.mm.modelbase.n1) this.f151886d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        SettingsUI settingsUI = this.f151887e;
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
            progressDialog.dismiss();
        }
    }
}
