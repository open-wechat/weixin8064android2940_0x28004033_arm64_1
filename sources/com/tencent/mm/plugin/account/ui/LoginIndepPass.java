package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LoginDisasterEvent;
import com.tencent.mm.autogen.mmdata.rpt.FoldingPhoneLoginTypeStruct;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.applet.SecurityImage;
import com.tencent.mm.ui.oj;
import dl.hj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class LoginIndepPass extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: u */
    public static final /* synthetic */ int f69089u = 0;

    /* renamed from: e */
    public EditText f69090e;

    /* renamed from: i */
    public String f69094i;

    /* renamed from: m */
    public String f69095m;

    /* renamed from: n */
    public Button f69096n;

    /* renamed from: o */
    public com.tencent.mm.ui.widget.dialog.r3 f69097o;

    /* renamed from: p */
    public String f69098p;

    /* renamed from: q */
    public String f69099q;

    /* renamed from: r */
    public String f69100r;

    /* renamed from: s */
    public String f69101s;

    /* renamed from: f */
    public ProgressDialog f69091f = null;

    /* renamed from: g */
    public SecurityImage f69092g = null;

    /* renamed from: h */
    public final w5 f69093h = new w5();

    /* renamed from: t */
    public final IListener f69102t = new IListener<LoginDisasterEvent>(this, com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.account.ui.LoginIndepPass.1
        public AnonymousClass1(LoginIndepPass this, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1399051904;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            hj hjVar;
            LoginDisasterEvent loginDisasterEvent = (LoginDisasterEvent) iEvent;
            if (loginDisasterEvent == null || (hjVar = loginDisasterEvent.f51830g) == null) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginIndepPass", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginIndepPass$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/LoginIndepPass$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    };

    /* renamed from: com.tencent.mm.plugin.account.ui.LoginIndepPass$1 */
    /* loaded from: classes10.dex */
    public class AnonymousClass1 extends IListener<LoginDisasterEvent> {
        public AnonymousClass1(LoginIndepPass this, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1399051904;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            hj hjVar;
            LoginDisasterEvent loginDisasterEvent = (LoginDisasterEvent) iEvent;
            if (loginDisasterEvent == null || (hjVar = loginDisasterEvent.f51830g) == null) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginIndepPass", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginIndepPass$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/LoginIndepPass$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    }

    public final void K6() {
        String string = this.f69090e.getText().toString();
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69094i)) {
            tw4.e1.i(this, R.string.k6d, R.string.gi1);
            return;
        }
        if (string.equals("")) {
            tw4.e1.i(this, R.string.k67, R.string.gi1);
            return;
        }
        hideVKB();
        rg0.j1.d().a(701, this);
        rg0.j1.d().a(252, this);
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(this.f69094i, string, (String) null, 1);
        rg0.j1.d().g(v0Var);
        this.f69091f = tw4.e1.P(this, getString(R.string.yv), getString(R.string.gic), true, true, new l5(this, v0Var));
    }

    public boolean L6(int i16, int i17, String str) {
        String strR;
        qo4.q1 q1VarAa = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
        AppCompatActivity context = getContext();
        ((com.tencent.mm.app.f7) q1VarAa).getClass();
        if (com.tencent.mm.ui.ic.a(context, i16, i17, str, 4)) {
            return true;
        }
        if (i16 == 4) {
            if (i17 != -2023) {
                if (i17 == -140) {
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f69101s)) {
                        yy0.i1.e(getContext(), str, this.f69101s);
                    }
                    return true;
                }
                if (i17 != -100) {
                    if (i17 == -9) {
                        tw4.e1.i(this, R.string.gi0, R.string.gi1);
                        return true;
                    }
                    if (i17 == -1) {
                        if (rg0.j1.d().o() != 5) {
                            return false;
                        }
                        tw4.e1.i(this, R.string.h7l, R.string.h7k);
                        return true;
                    }
                    if (i17 == -4 || i17 == -3) {
                        tw4.e1.i(this, R.string.c1t, R.string.gi1);
                        return true;
                    }
                }
            }
            rg0.m.o();
            AppCompatActivity context2 = getContext();
            rg0.j1.b();
            if (TextUtils.isEmpty(rg0.m.f345540w)) {
                strR = is4.a.r(getContext(), R.string.gqn);
            } else {
                rg0.j1.b();
                strR = rg0.m.f345540w;
            }
            tw4.e1.L(context2, strR, getContext().getString(R.string.yv), new z4(this), new a5(this));
            return true;
        }
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bt0;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f69090e = (EditText) findViewById(R.id.hc4);
        this.f69096n = (Button) findViewById(R.id.ipe);
        enableOptionMenu(false);
        addTextOptionMenu(0, getString(R.string.gi7), new b5(this));
        this.f69090e.addTextChangedListener(new c5(this));
        this.f69090e.setOnEditorActionListener(new d5(this));
        this.f69090e.setOnKeyListener(new e5(this));
        this.f69096n.setText(getString(R.string.gi_));
        this.f69096n.setOnClickListener(new i5(this));
        setBackBtn(new j5(this));
        String stringExtra = getIntent().getStringExtra("auth_ticket");
        this.f69098p = stringExtra;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            return;
        }
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new k5(this), 500L);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1 && i16 == 1024 && intent != null) {
            String stringExtra = intent.getStringExtra("VoiceLoginAuthPwd");
            int intExtra = intent.getIntExtra("KVoiceHelpCode", 0);
            com.tencent.mm.sdk.platformtools.x8.K0(stringExtra);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                stringExtra.length();
            }
            if (intExtra == -217) {
                K6();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String string = getString(R.string.gi5);
        if (tq4.lf.f366630k) {
            string = getString(R.string.wp) + js4.r.b(this);
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        setMMTitle(string);
        String stringExtra = getIntent().getStringExtra("bindmcontact_mobile");
        this.f69095m = stringExtra;
        if (stringExtra != null) {
            this.f69094i = com.tencent.mm.sdk.platformtools.g5.h(stringExtra);
        }
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        com.tencent.mm.ui.nb.e();
        l01.a.a();
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.d().s(701, this);
        rg0.j1.d().s(252, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f69102t.dead();
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(getClass().getName());
        sb6.append(",L200_200,");
        rg0.j1.b();
        sb6.append(rg0.m.f("L200_200"));
        sb6.append(",2");
        l01.a.c(10645, false, sb6.toString());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.f69102t.alive();
        super.onResume();
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(getClass().getName());
        sb6.append(",L200_200,");
        rg0.j1.b();
        sb6.append(rg0.m.f("L200_200"));
        sb6.append(",1");
        l01.a.c(10645, true, sb6.toString());
        l01.a.d("L200_200");
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        tl.a aVarB;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginIndepPass", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        ProgressDialog progressDialog = this.f69091f;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f69091f = null;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f69097o;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f69097o = null;
        }
        boolean z16 = true;
        if (n1Var.getType() != 252 && n1Var.getType() != 701) {
            if (n1Var.getType() != 145) {
                if (L6(i16, i17, str)) {
                    return;
                }
                if (i16 == 0 && i17 == 0) {
                    return;
                }
                co.a.makeText(this, getString(R.string.fbu, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
                return;
            }
            rg0.j1.d().s(145, this);
            qu0.g gVar = (qu0.g) n1Var;
            String str2 = ((qu0.f) gVar.f340166d).f340164b.f366672a.f413350t;
            if (i17 == -41) {
                tw4.e1.i(this, R.string.hwi, R.string.hwj);
                return;
            }
            if (i17 == -75) {
                tw4.e1.r(this, getString(R.string.hz), "");
                return;
            }
            l01.a.e("L3");
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.b();
            sb6.append(rg0.m.e());
            sb6.append(",");
            sb6.append(getClass().getName());
            sb6.append(",L3,");
            rg0.j1.b();
            sb6.append(rg0.m.f("L3"));
            sb6.append(",1");
            l01.a.c(10645, true, sb6.toString());
            Intent intent = new Intent();
            intent.putExtra("bindmcontact_mobile", this.f69095m);
            intent.putExtra("bindmcontact_shortmobile", str2);
            intent.putExtra("mobile_verify_purpose", 1);
            intent.putExtra("mobileverify_countdownsec", gVar.L());
            intent.putExtra("mobileverify_fb", gVar.N());
            startActivity(MobileVerifyUI.class, intent);
            return;
        }
        com.tencent.mm.modelsimple.v0 v0Var = (com.tencent.mm.modelsimple.v0) n1Var;
        this.f69101s = v0Var.K();
        rg0.j1.d().s(701, this);
        rg0.j1.d().s(252, this);
        String strP = v0Var.P();
        w5 w5Var = this.f69093h;
        w5Var.f69915e = strP;
        w5Var.f69917g = v0Var.N();
        w5Var.f69916f = v0Var.O();
        w5Var.f69918h = v0Var.Q();
        w5Var.f69912b = this.f69094i;
        w5Var.f69913c = this.f69090e.getText().toString();
        if (i17 == -75) {
            yy0.i1.d(getContext());
            return;
        }
        if (i17 == -106) {
            yy0.i1.c(this, str, 0);
            return;
        }
        if (i17 == -217) {
            yy0.i1.f(this, yy0.i.a(v0Var), i17);
            return;
        }
        if (i17 == -205) {
            this.f69098p = v0Var.L();
            this.f69099q = v0Var.U();
            this.f69100r = v0Var.M();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginIndepPass", "summerphone MM_ERR_QQ_OK_NEED_MOBILE authTicket[%s], closeShowStyle[%s]", com.tencent.mm.sdk.platformtools.x8.G1(this.f69098p), this.f69100r);
            w5.f69911i = w5Var;
            Intent intent2 = new Intent();
            intent2.putExtra("auth_ticket", this.f69098p);
            intent2.putExtra("binded_mobile", this.f69099q);
            intent2.putExtra("close_safe_device_style", this.f69100r);
            intent2.putExtra("from_source", 5);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.y(this, intent2);
            return;
        }
        if (i17 == -140) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69101s)) {
                return;
            }
            yy0.i1.e(this, str, this.f69101s);
            return;
        }
        if (i16 == 4 && (i17 == -16 || i17 == -17)) {
            rg0.j1.d().g(new nt0.z9(new u4(this), null));
        } else {
            z16 = false;
        }
        if (i17 == -6 || i17 == -311 || i17 == -310) {
            rg0.j1.d().a(701, this);
            rg0.j1.d().a(252, this);
            if (this.f69092g == null) {
                this.f69092g = rw4.j.a(getContext(), R.string.hxl, w5Var.f69918h, w5Var.f69917g, w5Var.f69915e, w5Var.f69916f, new w4(this), null, new x4(this), w5Var);
                return;
            }
            int length = w5Var.f69917g.length;
            eo.k.c();
            this.f69092g.b(w5Var.f69918h, w5Var.f69917g, w5Var.f69915e, w5Var.f69916f);
            return;
        }
        if (!z16 && (i16 != 0 || i17 != 0)) {
            if (L6(i16, i17, str)) {
                return;
            }
            if ((n1Var.getType() == 252 || n1Var.getType() == 701) && (aVarB = tl.a.b(str)) != null && aVarB.c(this, null, null)) {
                return;
            }
            co.a.makeText(this, getString(R.string.fbu, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
            return;
        }
        rg0.m.F();
        yy0.i1.a(this, w5Var.f69912b);
        yy0.i1.b(this, new y4(this), false, 2);
        if (oj.Q() || oj.A()) {
            FoldingPhoneLoginTypeStruct foldingPhoneLoginTypeStruct = new FoldingPhoneLoginTypeStruct();
            foldingPhoneLoginTypeStruct.f55374d = 2L;
            foldingPhoneLoginTypeStruct.k();
        }
    }
}
