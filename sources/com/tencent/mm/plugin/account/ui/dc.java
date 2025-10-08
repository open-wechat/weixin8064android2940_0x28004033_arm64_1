package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.applet.SecurityImage;

/* loaded from: classes13.dex */
public class dc implements jd, com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public MobileVerifyUI f69479d;

    /* renamed from: f, reason: collision with root package name */
    public final int f69481f;

    /* renamed from: e, reason: collision with root package name */
    public i9 f69480e = null;

    /* renamed from: g, reason: collision with root package name */
    public SecurityImage f69482g = null;

    /* renamed from: h, reason: collision with root package name */
    public w5 f69483h = null;

    public dc(int i16) {
        this.f69481f = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileVerifyForgetPwdLogic", "forget pwd, purpose %d", Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.plugin.account.ui.jd
    public boolean a(id idVar) {
        int iOrdinal = idVar.ordinal();
        if (iOrdinal == 1) {
            c();
            return false;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                return false;
            }
            c();
            return false;
        }
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(dc.class.getName());
        sb6.append(",R200_400,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R200_400"));
        sb6.append(",1");
        l01.a.b(10645, sb6.toString());
        int i16 = this.f69481f;
        com.tencent.mm.modelbase.n1 gVar = i16 == 3 ? new qu0.g(this.f69479d.f69223i, 8, "", 0, "") : i16 == 5 ? new rz0.d1(this.f69479d.f69223i, 20, "", 0, "", "") : null;
        if (gVar == null) {
            return false;
        }
        rg0.j1.d().g(gVar);
        return false;
    }

    @Override // com.tencent.mm.plugin.account.ui.jd
    public void b(MobileVerifyUI mobileVerifyUI) {
        this.f69479d = mobileVerifyUI;
    }

    public final void c() {
        com.tencent.mm.modelbase.n1 d1Var;
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(dc.class.getName());
        sb6.append(",R200_350_auto,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R200_350_auto"));
        sb6.append(",1");
        l01.a.b(10645, sb6.toString());
        rg0.j1.d().a(145, this);
        rg0.j1.d().a(132, this);
        int i16 = this.f69481f;
        if (i16 == 3) {
            MobileVerifyUI mobileVerifyUI = this.f69479d;
            d1Var = new qu0.g(mobileVerifyUI.f69223i, 9, mobileVerifyUI.f69220f.getText().toString().trim(), 0, "");
        } else if (i16 == 5) {
            MobileVerifyUI mobileVerifyUI2 = this.f69479d;
            d1Var = new rz0.d1(mobileVerifyUI2.f69223i, 21, mobileVerifyUI2.f69220f.getText().toString().trim(), 0, "", "");
        } else {
            d1Var = null;
        }
        if (d1Var != null) {
            rg0.j1.d().g(d1Var);
            MobileVerifyUI mobileVerifyUI3 = this.f69479d;
            mobileVerifyUI3.f69221g = tw4.e1.P(mobileVerifyUI3, mobileVerifyUI3.getString(R.string.f46545yv), this.f69479d.getString(R.string.ahe), true, true, new yb(this, d1Var));
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws ClassNotFoundException {
        tl.a aVarB;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileVerifyForgetPwdLogic", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        ProgressDialog progressDialog = this.f69479d.f69221g;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f69479d.f69221g = null;
        }
        if (this.f69483h == null) {
            this.f69483h = new w5();
        }
        if ((n1Var.getType() == 252 || n1Var.getType() == 701) && this.f69480e != null) {
            rg0.j1.d().s(701, this);
            rg0.j1.d().s(252, this);
            com.tencent.mm.modelsimple.v0 v0Var = (com.tencent.mm.modelsimple.v0) n1Var;
            this.f69483h.f69915e = v0Var.P();
            this.f69483h.f69917g = v0Var.N();
            this.f69483h.f69916f = v0Var.O();
            this.f69483h.f69918h = v0Var.Q();
            if (i17 != -6 && i17 != -311 && i17 != -310) {
                this.f69480e.a(this.f69479d, i16, i17, str, n1Var);
                if (i16 == 0 && i17 == 0) {
                    this.f69479d.N6(n1Var instanceof com.tencent.mm.modelsimple.v0 ? v0Var.Y() : true);
                    return;
                }
                return;
            }
            rg0.j1.d().a(701, this);
            rg0.j1.d().a(252, this);
            if (this.f69482g == null) {
                MobileVerifyUI mobileVerifyUI = this.f69479d;
                w5 w5Var = this.f69483h;
                this.f69482g = rw4.j.a(mobileVerifyUI, R.string.hxl, w5Var.f69918h, w5Var.f69917g, w5Var.f69915e, w5Var.f69916f, new ac(this), null, new bc(this), w5Var);
                return;
            }
            w5 w5Var2 = this.f69483h;
            String str2 = w5Var2.f69915e;
            int length = w5Var2.f69917g.length;
            eo.k.c();
            SecurityImage securityImage = this.f69482g;
            w5 w5Var3 = this.f69483h;
            securityImage.b(w5Var3.f69918h, w5Var3.f69917g, w5Var3.f69915e, w5Var3.f69916f);
            return;
        }
        int type = n1Var.getType();
        int i18 = this.f69481f;
        if (type == 145) {
            qu0.g gVar = (qu0.g) n1Var;
            this.f69483h.f69912b = gVar.T();
            this.f69483h.f69914d = gVar.S();
            rg0.j1.d().s(145, this);
            if (i16 == 0 && i17 == 0) {
                if (i18 == 3) {
                    rg0.j1.d().a(701, this);
                    rg0.j1.d().a(252, this);
                    cc ccVar = new cc(this);
                    String strT = gVar.T();
                    String strS = gVar.S();
                    MobileVerifyUI mobileVerifyUI2 = this.f69479d;
                    i9 i9Var = new i9(ccVar, strT, strS, mobileVerifyUI2.f69223i);
                    this.f69480e = i9Var;
                    i9Var.b(mobileVerifyUI2);
                    return;
                }
                return;
            }
            if (i17 == -51) {
                tl.a aVarB2 = tl.a.b(str);
                if (aVarB2 != null) {
                    aVarB2.c(this.f69479d, null, null);
                    return;
                } else {
                    tw4.e1.i(this.f69479d, R.string.ahi, R.string.aho);
                    return;
                }
            }
        }
        if (n1Var.getType() == 132) {
            rg0.j1.d().s(132, this);
            if (i16 == 0 && i17 == 0) {
                if (i18 == 5) {
                    String str3 = ((wq4.wg) ((rz0.d1) n1Var).f350912d.f66621b.f66604a).f413337d;
                    Intent intent = new Intent();
                    intent.putExtra("setpwd_ticket", str3);
                    this.f69479d.setResult(-1, intent);
                    this.f69479d.finish();
                    return;
                }
                return;
            }
            if (i17 == -51) {
                tl.a aVarB3 = tl.a.b(str);
                if (aVarB3 != null) {
                    aVarB3.c(this.f69479d, null, null);
                    return;
                } else {
                    tw4.e1.i(this.f69479d, R.string.ahi, R.string.aho);
                    return;
                }
            }
        }
        if (this.f69479d.M6(i16, i17, str)) {
            return;
        }
        qo4.q1 q1VarAa = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
        AppCompatActivity context = this.f69479d.getContext();
        ((com.tencent.mm.app.f7) q1VarAa).getClass();
        if (com.tencent.mm.ui.ic.a(context, i16, i17, str, 4)) {
            return;
        }
        if ((n1Var.getType() == 252 || n1Var.getType() == 701) && (aVarB = tl.a.b(str)) != null && aVarB.c(this.f69479d, null, null)) {
            return;
        }
        if (i16 == 0 && i17 == 0) {
            return;
        }
        MobileVerifyUI mobileVerifyUI3 = this.f69479d;
        co.a.makeText(mobileVerifyUI3, mobileVerifyUI3.getString(R.string.ahh, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
    }

    @Override // com.tencent.mm.plugin.account.ui.jd
    public void start() {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(dc.class.getName());
        sb6.append(",F200_300,");
        rg0.j1.b();
        sb6.append(rg0.m.f("F200_300"));
        sb6.append(",1");
        l01.a.c(10645, true, sb6.toString());
        l01.a.d("F200_300");
    }

    @Override // com.tencent.mm.plugin.account.ui.jd
    public void stop() {
        int i16 = this.f69479d.f69230s;
        if (i16 == -1) {
            i16 = 2;
        }
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(dc.class.getName());
        sb6.append(",F200_300,");
        rg0.j1.b();
        sb6.append(rg0.m.f("F200_300"));
        sb6.append(",");
        sb6.append(i16);
        l01.a.c(10645, false, sb6.toString());
        rg0.j1.d().s(132, this);
        rg0.j1.d().s(701, this);
        rg0.j1.d().s(252, this);
        rg0.j1.d().s(145, this);
    }
}
