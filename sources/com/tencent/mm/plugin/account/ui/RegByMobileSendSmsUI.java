package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ju5;

/* loaded from: classes13.dex */
public class RegByMobileSendSmsUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int A = 0;

    /* renamed from: i */
    public String f69280i;

    /* renamed from: m */
    public String f69281m;

    /* renamed from: n */
    public boolean f69282n;

    /* renamed from: o */
    public ProgressDialog f69283o;

    /* renamed from: p */
    public int f69284p;

    /* renamed from: q */
    public Button f69285q;

    /* renamed from: r */
    public Button f69286r;

    /* renamed from: s */
    public com.tencent.mm.sdk.platformtools.e4 f69287s;

    /* renamed from: v */
    public String f69290v;

    /* renamed from: w */
    public int f69291w;

    /* renamed from: x */
    public String f69292x;

    /* renamed from: y */
    public int f69293y;

    /* renamed from: e */
    public String f69276e = "";

    /* renamed from: f */
    public String f69277f = "";

    /* renamed from: g */
    public String f69278g = "";

    /* renamed from: h */
    public String f69279h = "";

    /* renamed from: t */
    public boolean f69288t = false;

    /* renamed from: u */
    public int f69289u = 15;

    /* renamed from: z */
    public final ThirdAppRegisterStruct f69294z = new ThirdAppRegisterStruct();

    public static void K6(RegByMobileSendSmsUI regByMobileSendSmsUI, String str, String str2) {
        regByMobileSendSmsUI.getClass();
        rg0.j1.d().a(701, regByMobileSendSmsUI);
        rg0.j1.d().a(252, regByMobileSendSmsUI);
        new i9(new ve(regByMobileSendSmsUI), str, str2, regByMobileSendSmsUI.f69276e).b(regByMobileSendSmsUI);
    }

    public final void L6() {
        if (nt0.wb.f314526d) {
            nt0.wb wbVar = nt0.wb.f314525c;
            wbVar.a(nt0.w1.s());
            wbVar.h(nt0.w1.s(), nt0.w1.r());
            nt0.wb.f314526d = false;
        }
    }

    public final com.tencent.mm.pluginsdk.ui.span.d0 M6(String str) {
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(str);
        int iIndexOf = str.indexOf(32) + 1;
        d0Var.b(new AbsoluteSizeSpan(getResources().getDimensionPixelSize(R.dimen.h4)), iIndexOf, str.length(), 33);
        d0Var.b(new ForegroundColorSpan(getResources().getColor(R.color.su)), iIndexOf, str.length(), 33);
        return d0Var;
    }

    public final void N6() {
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f69287s;
        if (e4Var != null) {
            e4Var.d();
        }
        this.f69286r.setText(R.string.hwk);
        this.f69286r.setEnabled(true);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c2b;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        ((TextView) findViewById(R.id.mm3)).setText(getString(R.string.hwq, this.f69276e));
        ((TextView) findViewById(R.id.mm0)).setText(M6(getString(R.string.hwp, this.f69277f)));
        ((TextView) findViewById(R.id.mm4)).setText(M6(getString(R.string.hws, this.f69278g)));
        this.f69285q = (Button) findViewById(R.id.mlz);
        this.f69286r = (Button) findViewById(R.id.kao);
        if (com.tencent.mm.sdk.platformtools.x8.N0(this.f69276e, this.f69278g, this.f69277f)) {
            this.f69285q.setEnabled(false);
            this.f69286r.setEnabled(false);
        } else {
            this.f69286r.setOnClickListener(new ye(this));
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(vn.w0.o())) {
            this.f69285q.setVisibility(8);
        } else {
            this.f69285q.setOnClickListener(new ze(this));
        }
        setMMTitle(R.string.hwr);
        setBackBtn(new af(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f69291w = getIntent().getIntExtra("key_reg_style", 1);
        String stringExtra = getIntent().getStringExtra("from_mobile");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f69276e = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("to_mobile");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f69278g = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("verify_code");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f69277f = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("regsession_id");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f69279h = stringExtra4;
        String stringExtra5 = getIntent().getStringExtra("reg_3d_app_ticket");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.f69292x = stringExtra5;
        String stringExtra6 = getIntent().getStringExtra("kintent_nickname");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        this.f69281m = stringExtra6;
        String stringExtra7 = getIntent().getStringExtra("kintent_password");
        this.f69280i = stringExtra7 != null ? stringExtra7 : "";
        this.f69282n = getIntent().getBooleanExtra("kintent_hasavatar", false);
        this.f69293y = getIntent().getIntExtra("reg_3d_app_type", 0);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        tw4.e1.t(this, getString(R.string.hwm), "", new xe(this), null);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        rg0.j1.d().a(145, this);
        rg0.j1.d().a(701, this);
        rg0.j1.d().a(252, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegByMobileSendSmsUI", "errType %s, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        ProgressDialog progressDialog = this.f69283o;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        int type = n1Var.getType();
        boolean z16 = false;
        ThirdAppRegisterStruct thirdAppRegisterStruct = this.f69294z;
        if (type == 145) {
            qu0.g gVar = (qu0.g) n1Var;
            if (gVar.P() == 15) {
                com.tencent.mm.network.v0 v0Var = gVar.f340166d;
                this.f69290v = ((qu0.f) v0Var).f340164b.f366672a.f413337d;
                if (i17 == 0) {
                    N6();
                    if (this.f69291w == 1) {
                        rg0.j1.d().a(126, this);
                        com.tencent.mm.modelsimple.z0 z0Var = new com.tencent.mm.modelsimple.z0("", this.f69280i, this.f69281m, 0, "", this.f69276e, "", "", this.f69290v, 1, "", "", "", true, this.f69282n);
                        z0Var.O(this.f69279h);
                        z0Var.P(this.f69292x);
                        ((tq4.qh) z0Var.f67310e.getReqObj()).f366657a.N = 1;
                        rg0.j1.d().g(z0Var);
                        this.f69283o = tw4.e1.P(this, getString(R.string.yv), getString(R.string.hxk), true, true, new bf(this, z0Var));
                        return;
                    }
                    Intent intent = new Intent();
                    intent.putExtra("regsetinfo_ticket", this.f69290v);
                    intent.putExtra("regsetinfo_user", this.f69276e);
                    intent.putExtra("regsetinfo_pwd", this.f69280i);
                    intent.putExtra("regsession_id", this.f69279h);
                    intent.putExtra("reg_3d_app_ticket", this.f69292x);
                    intent.putExtra("reg_3d_app_type", this.f69293y);
                    intent.putExtra("mobile_check_type", 1);
                    intent.putExtra("regsetinfo_ismobile", 4);
                    intent.putExtra("regsetinfo_NextControl", gVar.O());
                    intent.putExtra("key_reg_style", this.f69291w);
                    intent.setClass(this, RegSetInfoUI.class);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                if (i17 == -35) {
                    N6();
                    tl.a aVarB = tl.a.b(str);
                    thirdAppRegisterStruct.f58311d = this.f69293y;
                    thirdAppRegisterStruct.f58312e = 7L;
                    thirdAppRegisterStruct.k();
                    if (aVarB != null) {
                        aVarB.c(this, new cf(this, gVar), new df(this));
                        return;
                    } else {
                        tw4.e1.t(this, getString(R.string.afq), null, new ef(this, gVar), new ff(this));
                        return;
                    }
                }
                if (i17 != -212) {
                    if (i17 == -442) {
                        ju5 ju5Var = ((tq4.tg) v0Var.getReqObj()).f366669a.A;
                        if (ju5Var != null && ju5Var.f402701e == 1) {
                            z16 = true;
                        }
                        if (!z16) {
                            this.f69288t = true;
                            return;
                        }
                    }
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                        return;
                    }
                    N6();
                    tl.a aVarB2 = tl.a.b(str);
                    if (aVarB2 != null) {
                        aVarB2.c(this, null, null);
                        return;
                    }
                    return;
                }
                N6();
                Intent intent2 = new Intent(this, (Class<?>) MobileLoginOrForceReg.class);
                intent2.putExtra("ticket", this.f69290v);
                intent2.putExtra("moble", this.f69276e);
                intent2.putExtra("regsession_id", this.f69279h);
                intent2.putExtra("reg_3d_app_ticket", this.f69292x);
                intent2.putExtra("reg_3d_app_type", this.f69293y);
                intent2.putExtra("next_controll", gVar.O());
                intent2.putExtra(gl.d4.COL_USERNAME, gVar.T());
                intent2.putExtra("password", gVar.S());
                intent2.putExtra("nickname", gVar.R());
                intent2.putExtra("avatar_url", gVar.Q());
                intent2.putExtra("mobile_check_type", 1);
                intent2.putExtra("kintent_hasavatar", this.f69282n);
                intent2.putExtra("kintent_nickname", this.f69281m);
                intent2.putExtra("kintent_password", this.f69280i);
                intent2.putExtra("key_reg_style", this.f69291w);
                intent2.putExtra("need_do_post_check", ((qu0.f) v0Var).f340164b.f366672a.F);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList2.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            }
        }
        if (n1Var.getType() == 126) {
            com.tencent.mm.modelsimple.z0 z0Var2 = (com.tencent.mm.modelsimple.z0) n1Var;
            if (i16 != 0 || i17 != 0) {
                tl.a aVarB3 = tl.a.b(str);
                if (aVarB3 != null) {
                    aVarB3.c(this, null, null);
                    return;
                }
                return;
            }
            String str2 = this.f69276e;
            thirdAppRegisterStruct.f58311d = this.f69293y;
            thirdAppRegisterStruct.f58312e = 6L;
            thirdAppRegisterStruct.k();
            rg0.m.F();
            rg0.m.f345537t = true;
            com.tencent.mm.plugin.report.service.c1.e(1, 8);
            com.tencent.mm.plugin.report.service.c1.e(1, 3);
            com.tencent.mm.plugin.report.service.c1.e(1, 1);
            if (this.f69282n) {
                String str3 = vj0.b.j() + "temp.avatar";
                String str4 = vj0.b.j() + "temp.avatar.hd";
                com.tencent.mm.vfs.w6.x(str3, str4);
                com.tencent.mm.vfs.w6.h(str3);
                com.tencent.mm.sdk.platformtools.x.u(str4, 156, 156, Bitmap.CompressFormat.JPEG, 90, str3, true);
                rt.k0 k0Var = (rt.k0) bv4.n0.c(rt.k0.class);
                String str5 = vj0.b.j() + "temp.avatar";
                ((com.tencent.mm.feature.avatar.k0) k0Var).getClass();
                new com.tencent.mm.modelavatar.w0(this, str5, true).a(1, new gf(this, z0Var2, str2), new ue(this, z0Var2, str2));
                return;
            }
            this.f69290v = z0Var2.N();
            nt0.l8.f314322c.d("login_user_name", str2);
            Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(this);
            intentB.addFlags(67108864);
            intentB.putExtra("LauncherUI.enter_from_reg", true);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intentB);
            Collections.reverse(arrayList3);
            ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList3.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            finish();
            L6();
            l01.a.e("RE900_100");
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.b();
            sb6.append(rg0.m.e());
            sb6.append(",");
            sb6.append(getClass().getName());
            sb6.append(",R200_600,");
            rg0.j1.b();
            sb6.append(rg0.m.f("R200_600"));
            sb6.append(",4");
            l01.a.c(10645, false, sb6.toString());
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        N6();
        rg0.j1.d().s(145, this);
        rg0.j1.d().s(701, this);
        rg0.j1.d().s(252, this);
    }
}
