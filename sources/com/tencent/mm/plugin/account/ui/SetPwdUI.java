package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMWizardActivity;
import wq4.bq5;
import wq4.nh5;

/* loaded from: classes9.dex */
public abstract class SetPwdUI extends MMWizardActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: f, reason: collision with root package name */
    public String f69340f;

    /* renamed from: g, reason: collision with root package name */
    public String f69341g;

    /* renamed from: h, reason: collision with root package name */
    public ProgressDialog f69342h = null;

    /* renamed from: i, reason: collision with root package name */
    public boolean f69343i = true;

    public int Q6() {
        return 383;
    }

    public abstract com.tencent.mm.modelbase.n1 R6();

    public void S6() {
        Z6();
    }

    public abstract String T6();

    public abstract String U6();

    public boolean V6(int i16, int i17, String str) {
        qo4.q1 q1VarAa = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
        AppCompatActivity context = getContext();
        ((com.tencent.mm.app.f7) q1VarAa).getClass();
        return com.tencent.mm.ui.ic.a(context, i16, i17, str, 4);
    }

    public abstract boolean W6(int i16, int i17, String str);

    public abstract void X6(c01.a aVar);

    public ProgressDialog Y6(Context context, String str, String str2, boolean z16, boolean z17, DialogInterface.OnCancelListener onCancelListener) {
        return tw4.e1.P(context, str, str2, z16, z17, onCancelListener);
    }

    public void Z6() {
        this.f69340f = T6();
        this.f69341g = U6();
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69340f)) {
            return;
        }
        if (!this.f69340f.equals(this.f69341g)) {
            X6(c01.a.TwoPasswordsNotMatch);
            return;
        }
        if (this.f69340f.length() > 16) {
            X6(c01.a.BeyondMaximumLength);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.A0(this.f69340f)) {
            tw4.e1.i(this, R.string.f48600hw2, R.string.hwx);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.Z0(this.f69340f)) {
            if (this.f69340f.length() < 8 || this.f69340f.length() >= 16) {
                X6(c01.a.NotReachMinimumLength);
                return;
            } else {
                X6(c01.a.DisallowShortNumericPassword);
                return;
            }
        }
        hideVKB();
        com.tencent.mm.modelbase.n1 n1VarR6 = R6();
        rg0.j1.d().g(n1VarR6);
        this.f69342h = Y6(this, getString(R.string.f46545yv), getString(R.string.f48597hv4), true, true, new wg(this, n1VarR6));
        if (!(this instanceof RegByMobileSetPwdUI) || this.f69343i) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11868, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f69343i) {
            if (this instanceof RegByMobileSetPwdUI) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11868, 1);
            }
            super.onBackPressed();
        }
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        rg0.j1.d().a(Q6(), this);
        super.onCreate(bundle);
        addTextOptionMenu(0, getString(R.string.f46412v5), new xg(this), null, com.tencent.mm.ui.xa.GREEN);
        setBackBtn(new yg(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.d().s(Q6(), this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String string;
        nh5 nh5Var;
        com.tencent.mm.protobuf.f fVar;
        ProgressDialog progressDialog = this.f69342h;
        bq5 bq5Var = null;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f69342h = null;
        }
        if (n1Var.getType() != Q6()) {
            return;
        }
        if (n1Var.getType() != 383) {
            if (W6(i16, i17, str)) {
                return;
            }
            qo4.q1 q1VarAa = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
            AppCompatActivity context = getContext();
            ((com.tencent.mm.app.f7) q1VarAa).getClass();
            if (com.tencent.mm.ui.ic.a(context, i16, i17, str, 4)) {
                return;
            }
            co.a.makeText(this, getString(R.string.fdu, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
            return;
        }
        if (i16 != 0 || i17 != 0) {
            qo4.q1 q1VarAa2 = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
            AppCompatActivity context2 = getContext();
            ((com.tencent.mm.app.f7) q1VarAa2).getClass();
            com.tencent.mm.ui.ic.a(context2, i16, i17, str, 4);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0((String) rg0.j1.u().d().l(6, null))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SetPwdUI", "has not bind mobile", null);
            string = getString(R.string.h_3);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SetPwdUI", "has bind mobile", null);
            string = getString(R.string.f46708ai1);
        }
        com.tencent.mm.modelbase.o oVar = ((com.tencent.mm.modelsimple.g1) n1Var).f67186e;
        if (oVar != null && (fVar = oVar.f66621b.f66604a) != null) {
            bq5Var = (bq5) fVar;
        }
        if (bq5Var != null && (nh5Var = bq5Var.f395829d) != null) {
            byte[] bArrG = nh5Var.f405660f.g();
            SharedPreferences.Editor editorEdit = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("auth_info_key_prefs", 4).edit();
            editorEdit.putBoolean("key_auth_info_prefs_created", true);
            editorEdit.putInt("key_auth_update_version", tq4.lf.f366626g);
            editorEdit.putString("_auth_key", com.tencent.mm.sdk.platformtools.x8.l(bArrG));
            editorEdit.putInt("_auth_uin", rg0.j1.b().h());
            editorEdit.commit();
        }
        tw4.e1.F(this, string, "", false, new zg(this, i16, i17, str));
    }
}
