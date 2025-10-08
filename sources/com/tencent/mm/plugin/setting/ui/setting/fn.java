package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.RegByMobileSetPwdUI;

/* loaded from: classes9.dex */
public class fn implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f151579d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f151580e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f151581f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gn f151582g;

    public fn(gn gnVar, com.tencent.mm.modelbase.n1 n1Var, int i16, int i17) {
        this.f151582g = gnVar;
        this.f151579d = n1Var;
        this.f151580e = i16;
        this.f151581f = i17;
    }

    @Override // java.lang.Runnable
    public void run() throws ClassNotFoundException {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        gn gnVar = this.f151582g;
        s1VarD.s(255, gnVar.f151618d.f151336p);
        SettingsUI settingsUI = gnVar.f151618d;
        settingsUI.f151336p = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = settingsUI.f151334n;
        if (e4Var != null) {
            e4Var.d();
            gnVar.f151618d.f151334n = null;
        }
        ProgressDialog progressDialog = gnVar.f151618d.f151330g;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        com.tencent.mm.modelbase.n1 n1Var = this.f151579d;
        if (n1Var.getType() == 255 && ((com.tencent.mm.modelsimple.w0) n1Var).f67298f == 2) {
            if (this.f151580e != -3 || this.f151581f != 4) {
                SettingsUI.M6(gnVar.f151618d);
                return;
            }
            Intent intent = new Intent(gnVar.f151618d.getContext(), (Class<?>) RegByMobileSetPwdUI.class);
            intent.putExtra("kintent_hint", gnVar.f151618d.getString(R.string.hx9));
            gnVar.f151618d.startActivityForResult(intent, 5);
        }
    }
}
