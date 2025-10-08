package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;

/* loaded from: classes9.dex */
public class g6 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j6 f151601d;

    public g6(j6 j6Var) {
        this.f151601d = j6Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        j6 j6Var = this.f151601d;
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
    }
}
