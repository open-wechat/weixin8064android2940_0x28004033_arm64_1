package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.RegByMobileSetPwdUI;

/* loaded from: classes9.dex */
public class tn implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f152047d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f152048e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f152049f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ un f152050g;

    public tn(un unVar, com.tencent.mm.modelbase.n1 n1Var, int i16, int i17) {
        this.f152050g = unVar;
        this.f152047d = n1Var;
        this.f152048e = i16;
        this.f152049f = i17;
    }

    @Override // java.lang.Runnable
    public void run() throws ClassNotFoundException {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        un unVar = this.f152050g;
        s1VarD.s(255, unVar.f152080d.f151336p);
        SettingsUI settingsUI = unVar.f152080d;
        settingsUI.f151336p = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = settingsUI.f151334n;
        if (e4Var != null) {
            e4Var.d();
            unVar.f152080d.f151334n = null;
        }
        ProgressDialog progressDialog = unVar.f152080d.f151330g;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        com.tencent.mm.modelbase.n1 n1Var = this.f152047d;
        if (n1Var.getType() == 255 && ((com.tencent.mm.modelsimple.w0) n1Var).f67298f == 1) {
            if (this.f152048e != -3 || this.f152049f != 4) {
                unVar.f152080d.O6(true);
                return;
            }
            Intent intent = new Intent(unVar.f152080d.getContext(), (Class<?>) RegByMobileSetPwdUI.class);
            intent.putExtra("kintent_hint", unVar.f152080d.getString(R.string.hx9));
            unVar.f152080d.startActivityForResult(intent, 0);
        }
    }
}
