package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;

/* loaded from: classes9.dex */
public class h6 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p90.i f151628d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j6 f151629e;

    public h6(j6 j6Var, p90.i iVar) {
        this.f151629e = j6Var;
        this.f151628d = iVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        rg0.j1.d().d((com.tencent.mm.modelbase.n1) this.f151628d);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        j6 j6Var = this.f151629e;
        s1VarD.s(281, j6Var.f151695d);
        j6Var.f151695d = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = j6Var.f151696e;
        if (e4Var != null) {
            e4Var.d();
            j6Var.f151696e = null;
        }
        ProgressDialog progressDialog = j6Var.f151697f.f150880q;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        SettingsAboutMicroMsgUI.M6(j6Var.f151697f);
        return false;
    }
}
