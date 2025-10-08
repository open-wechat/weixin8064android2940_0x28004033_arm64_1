package com.tencent.mm.plugin.appbrand.ui;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes7.dex */
public class AppBrandOpenWeRunSettingUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public ImageView f84147e;

    /* renamed from: f */
    public TextView f84148f;

    /* renamed from: g */
    public TextView f84149g;

    /* renamed from: h */
    public TextView f84150h;

    /* renamed from: i */
    public TextView f84151i;

    /* renamed from: m */
    public com.tencent.mm.storage.d3 f84152m = null;

    /* renamed from: n */
    public com.tencent.mm.ui.widget.dialog.r3 f84153n;

    public final void K6() {
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f84147e, this.f84152m.h1());
        this.f84148f.setText(this.f84152m.l2());
        if (!this.f84152m.u2()) {
            this.f84149g.setTextColor(com.tencent.mm.ui.tools.kb.a(getContext()));
            this.f84149g.setText(R.string.iwu);
            this.f84149g.setCompoundDrawablesWithIntrinsicBounds(R.drawable.bnh, 0, 0, 0);
            this.f84151i.setText(R.string.iwn);
            this.f84151i.setClickable(true);
            return;
        }
        TextView textView = this.f84149g;
        AppCompatActivity context = getContext();
        nh5.a.g(null, context != null);
        textView.setTextColor(new com.tencent.mm.ui.tools.kb(context).f197228a[0]);
        this.f84149g.setText(R.string.iwo);
        this.f84149g.setCompoundDrawablesWithIntrinsicBounds(R.drawable.bni, 0, 0, 0);
        this.f84151i.setText(R.string.iwo);
        this.f84151i.setClickable(false);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.fn;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(getString(R.string.o3));
        this.f84147e = (ImageView) findViewById(R.id.kj_);
        this.f84148f = (TextView) findViewById(R.id.kja);
        this.f84149g = (TextView) findViewById(R.id.kjc);
        this.f84150h = (TextView) findViewById(R.id.kje);
        TextView textView = (TextView) findViewById(R.id.kjb);
        this.f84151i = textView;
        textView.setOnClickListener(new y5(this));
        setBackBtn(new z5(this));
        String stringExtra = getIntent().getStringExtra("OpenWeRunSettingName");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_43f2581f6fd6", true);
        this.f84152m = d3VarN;
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(this, getString(R.string.yv), getString(R.string.zq), true, true, null);
            this.f84153n = r3VarP;
            r3VarP.show();
            ((nt0.w6) nt0.x7.a()).a("gh_43f2581f6fd6", "", new a6(this));
        }
        this.f84150h.setText(getString(R.string.o5, stringExtra));
        K6();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        vj.o oVarB;
        if (n1Var instanceof gr.l) {
            rg0.j1.n().f345592b.s(30, this);
            if (i16 == 0 && i17 == 0) {
                String strL = ((com.tencent.mm.pluginsdk.model.a3) ((gr.l) n1Var)).L();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenWeRunSettingUI", "bind fitness contact %s success", strL);
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_43f2581f6fd6", true);
                this.f84152m = d3VarN;
                if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandOpenWeRunSettingUI", "respUsername == " + strL + ", contact = " + d3VarN, null);
                } else {
                    if (com.tencent.mm.storage.d3.u4(d3VarN.h1())) {
                        String strH1 = d3VarN.h1();
                        if (strH1 == null) {
                            strH1 = "";
                        }
                        ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).getClass();
                        oVarB = bu0.z.b(strH1);
                        if (oVarB != null) {
                            oVarB.field_username = strL;
                        }
                        ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).aa(strH1);
                        d3VarN.P1(strH1);
                    } else {
                        oVarB = null;
                    }
                    d3VarN.c2(strL);
                    if (((int) d3VarN.f61774x2) == 0) {
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().i0(d3VarN);
                    }
                    if (((int) d3VarN.f61774x2) <= 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandOpenWeRunSettingUI", "addContact : insert contact failed", null);
                    } else {
                        nt0.b2.k0(d3VarN);
                        com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3VarN.h1(), true);
                        if (oVarB != null) {
                            ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).fa(oVarB);
                        } else {
                            yt.v2 v2Var = (yt.v2) bv4.n0.c(yt.v2.class);
                            String strH12 = d3VarN2.h1();
                            ((xt.q) v2Var).getClass();
                            vj.o oVarB2 = bu0.z.b(strH12);
                            if (oVarB2 == null || oVarB2.Z0()) {
                                ((nt0.w6) nt0.x7.a()).f(d3VarN2.h1(), "");
                                ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ia(d3VarN2.h1());
                            } else if (d3VarN2.J4()) {
                                ((nt0.w6) nt0.x7.a()).f(d3VarN2.h1(), "");
                                ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ia(d3VarN2.h1());
                            }
                        }
                    }
                }
                ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).ga(((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).da(this.f84152m.h1()));
                rg0.j1.u().d().w(327825, Boolean.TRUE);
                setResult(-1);
                com.tencent.mm.sdk.platformtools.x3.i(new b6(this), 1500L);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandOpenWeRunSettingUI", "errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                if (i16 == 4 && i17 == -24 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    ((em.a) ((em.k) bv4.n0.c(em.k.class))).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, str);
                }
                setResult(1);
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f84153n;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            K6();
        }
    }
}
