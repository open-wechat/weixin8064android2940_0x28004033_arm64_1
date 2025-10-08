package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.RegByMobileSetPwdUI;

/* loaded from: classes9.dex */
public class k6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f151730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f151731e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f151732f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l6 f151733g;

    public k6(l6 l6Var, com.tencent.mm.modelbase.n1 n1Var, int i16, int i17) {
        this.f151733g = l6Var;
        this.f151730d = n1Var;
        this.f151731e = i16;
        this.f151732f = i17;
    }

    @Override // java.lang.Runnable
    public void run() throws ClassNotFoundException {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        l6 l6Var = this.f151733g;
        s1VarD.s(255, l6Var.f151771d.f150882s);
        SettingsAboutMicroMsgUI settingsAboutMicroMsgUI = l6Var.f151771d;
        settingsAboutMicroMsgUI.f150882s = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = settingsAboutMicroMsgUI.f150881r;
        if (e4Var != null) {
            e4Var.d();
            l6Var.f151771d.f150881r = null;
        }
        ProgressDialog progressDialog = l6Var.f151771d.f150880q;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        com.tencent.mm.modelbase.n1 n1Var = this.f151730d;
        if (n1Var.getType() == 255 && ((com.tencent.mm.modelsimple.w0) n1Var).f67298f == 1) {
            if (this.f151731e != -3 || this.f151732f != 4) {
                SettingsAboutMicroMsgUI.N6(l6Var.f151771d);
                return;
            }
            Intent intent = new Intent(l6Var.f151771d.getContext(), (Class<?>) RegByMobileSetPwdUI.class);
            intent.putExtra("kintent_hint", l6Var.f151771d.getString(R.string.hx9));
            l6Var.f151771d.startActivityForResult(intent, 0);
        }
    }
}
