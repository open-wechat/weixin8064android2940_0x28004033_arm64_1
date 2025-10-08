package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LoginDisasterEvent;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.applet.SecurityImage;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.SummaryBelowPreference;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import dl.hj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class MobileLoginOrForceReg extends MMPreference implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int P = 0;
    public String A;
    public String B;
    public yy0.f D;
    public String E;
    public int F;
    public String G;
    public String H;
    public int I;

    /* renamed from: J */
    public int f69199J;
    public Map K;

    /* renamed from: e */
    public LinearLayout f69200e;

    /* renamed from: f */
    public LinearLayout f69201f;

    /* renamed from: g */
    public ImageView f69202g;

    /* renamed from: h */
    public TextView f69203h;

    /* renamed from: m */
    public String f69205m;

    /* renamed from: n */
    public String f69206n;

    /* renamed from: o */
    public int f69207o;

    /* renamed from: p */
    public String f69208p;

    /* renamed from: q */
    public String f69209q;

    /* renamed from: r */
    public String f69210r;

    /* renamed from: s */
    public String f69211s;

    /* renamed from: t */
    public int f69212t;

    /* renamed from: v */
    public int f69214v;

    /* renamed from: w */
    public String f69215w;

    /* renamed from: z */
    public boolean f69218z;

    /* renamed from: i */
    public ProgressDialog f69204i = null;

    /* renamed from: u */
    public i9 f69213u = null;

    /* renamed from: x */
    public boolean f69216x = true;

    /* renamed from: y */
    public final com.tencent.mm.sdk.platformtools.q3 f69217y = new pb(this);
    public SecurityImage C = null;
    public final ThirdAppRegisterStruct L = new ThirdAppRegisterStruct();
    public final IListener M = new IListener<LoginDisasterEvent>(this, com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.account.ui.MobileLoginOrForceReg.2
        public AnonymousClass2(MobileLoginOrForceReg this, androidx.lifecycle.y yVar) {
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileLoginOrForceReg", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileLoginOrForceReg$2", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/MobileLoginOrForceReg$2", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    };
    public w5 N = null;

    /* renamed from: com.tencent.mm.plugin.account.ui.MobileLoginOrForceReg$2 */
    /* loaded from: classes10.dex */
    public class AnonymousClass2 extends IListener<LoginDisasterEvent> {
        public AnonymousClass2(MobileLoginOrForceReg this, androidx.lifecycle.y yVar) {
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileLoginOrForceReg", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileLoginOrForceReg$2", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/MobileLoginOrForceReg$2", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    }

    public final void M6() {
        if (nt0.wb.f314526d) {
            nt0.wb wbVar = nt0.wb.f314525c;
            wbVar.a(nt0.w1.s());
            wbVar.h(nt0.w1.s(), nt0.w1.r());
            nt0.wb.f314526d = false;
        }
    }

    public final void N6() {
        l01.a.e("R200_100");
        Intent intent = this.F == 1 ? new Intent(this, (Class<?>) RegByMobileRegAIOUI.class) : new Intent(this, (Class<?>) MobileInputUI.class);
        intent.putExtra("mobile_input_purpose", 2);
        intent.addFlags(67108864);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileLoginOrForceReg", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/MobileLoginOrForceReg", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        l01.a.d(this.f69215w);
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(getClass().getName());
        sb6.append(",R200_600,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R200_600"));
        sb6.append(",2");
        l01.a.c(10645, false, sb6.toString());
        finish();
    }

    public final void O6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileLoginOrForceReg", "handleForceRegBt %s", Integer.valueOf(this.f69199J));
        if (this.f69199J == 1) {
            qu0.g gVar = new qu0.g(this.f69206n, 26, "", 0, "");
            gVar.V(this.G);
            rg0.j1.d().g(gVar);
            this.f69204i = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.hxk), true, true, new tb(this, gVar));
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.A)) {
            com.tencent.mm.modelsimple.z0 z0Var = new com.tencent.mm.modelsimple.z0("", this.B, this.A, 0, "", this.f69206n, "", "", this.f69205m, this.f69214v, "", "", "", true, this.f69218z);
            z0Var.O(this.G);
            z0Var.P(this.H);
            ((tq4.qh) z0Var.f67310e.getReqObj()).f366657a.N = this.f69212t;
            rg0.j1.d().g(z0Var);
            this.f69204i = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.hxk), true, true, new ob(this, z0Var));
            return;
        }
        Intent intent = new Intent();
        l01.a.e("R200_900_phone");
        intent.putExtra("regsetinfo_ticket", this.f69205m);
        intent.putExtra("regsetinfo_user", this.f69206n);
        intent.putExtra("regsetinfo_pwd", this.B);
        intent.putExtra("regsetinfo_ismobile", 4);
        intent.putExtra("regsetinfo_isForce", true);
        intent.putExtra("regsession_id", this.G);
        intent.putExtra("reg_3d_app_ticket", this.H);
        intent.putExtra("reg_3d_app_type", this.I);
        intent.putExtra("regsetinfo_NextControl", this.f69207o);
        intent.putExtra("mobile_check_type", this.f69212t);
        intent.putExtra("key_reg_style", this.F);
        intent.setClass(this, RegSetInfoUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileLoginOrForceReg", "handleForceRegBt", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/MobileLoginOrForceReg", "handleForceRegBt", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getHeaderResourceId() {
        return R.layout.e_q;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c20;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.layout.e_r;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        String str;
        this.f69200e = (LinearLayout) findViewById(R.id.gwz);
        this.f69201f = (LinearLayout) findViewById(R.id.kbv);
        this.f69202g = (ImageView) findViewById(R.id.a_4);
        this.f69203h = (TextView) findViewById(R.id.kbq);
        SummaryBelowPreference summaryBelowPreference = (SummaryBelowPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("force_reg");
        SummaryBelowPreference summaryBelowPreference2 = (SummaryBelowPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("continue_login");
        ((PullDownListView) getListView()).addFooterView(View.inflate(getContext(), R.layout.e_p, null));
        summaryBelowPreference.I = true;
        summaryBelowPreference2.I = true;
        TextView textView = (TextView) findViewById(R.id.t86);
        TextView textView2 = (TextView) findViewById(R.id.tk1);
        if (this.f69206n.startsWith("+")) {
            String strC = com.tencent.mm.sdk.platformtools.g5.c(this.f69206n);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
                str = this.f69206n;
            } else {
                str = "+" + strC + " " + this.f69206n.substring(strC.length() + 1);
            }
        } else {
            str = "+86 " + this.f69206n;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69210r) && com.tencent.mm.sdk.platformtools.x8.K0(this.f69211s)) {
            this.f69201f.setVisibility(0);
            this.f69200e.setVisibility(8);
            summaryBelowPreference.P(getString(R.string.o0e));
            summaryBelowPreference2.P(getString(R.string.o0c));
            textView2.setText(getString(R.string.gwi, str));
            ql3.f.INSTANCE.idkeyStat(2096L, 1L, 1L, false);
        } else {
            this.f69201f.setVisibility(8);
            this.f69200e.setVisibility(0);
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69210r)) {
                this.f69203h.setVisibility(8);
            } else {
                this.f69203h.setText(this.f69210r);
            }
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).getClass();
            Bitmap bitmapA6 = com.tencent.mm.pluginsdk.ui.u.c().A6();
            if (bitmapA6 != null) {
                this.f69202g.setImageBitmap(bitmapA6);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f69211s)) {
                rg0.j1.e().j(new rb(this, this.f69211s));
            }
            summaryBelowPreference.P(getString(R.string.o0f, this.f69210r));
            summaryBelowPreference2.P(getString(R.string.o0d, this.f69210r));
            textView.setText(getString(R.string.gwh, str));
            ql3.f.INSTANCE.idkeyStat(2096L, 0L, 1L, false);
        }
        setBackBtn(new sb(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 30845) {
            O6();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String strSubstring;
        String strC;
        super.onCreate(bundle);
        this.f69215w = l01.a.a();
        rg0.j1.d().a(701, this);
        rg0.j1.d().a(252, this);
        rg0.j1.d().a(126, this);
        rg0.j1.d().a(255, this);
        rg0.j1.d().a(145, this);
        this.F = getIntent().getIntExtra("key_reg_style", 1);
        this.f69205m = getIntent().getStringExtra("ticket");
        this.f69206n = getIntent().getStringExtra("moble");
        this.f69207o = getIntent().getIntExtra("next_controll", 0);
        this.f69208p = getIntent().getStringExtra(gl.d4.COL_USERNAME);
        this.f69209q = getIntent().getStringExtra("password");
        this.f69210r = getIntent().getStringExtra("nickname");
        this.f69211s = getIntent().getStringExtra("avatar_url");
        this.G = getIntent().getStringExtra("regsession_id");
        this.H = getIntent().getStringExtra("reg_3d_app_ticket");
        this.I = getIntent().getIntExtra("reg_3d_app_type", 0);
        this.f69212t = getIntent().getIntExtra("mobile_check_type", 0);
        this.f69218z = getIntent().getBooleanExtra("kintent_hasavatar", false);
        this.A = getIntent().getStringExtra("kintent_nickname");
        this.B = getIntent().getStringExtra("kintent_password");
        this.f69199J = getIntent().getIntExtra("need_do_post_check", 0);
        String str = this.B;
        if (str == null || str.length() < 8) {
            this.f69214v = 4;
        } else {
            this.f69214v = 1;
        }
        if (this.f69206n.startsWith("+")) {
            strC = com.tencent.mm.sdk.platformtools.g5.c(this.f69206n);
            strSubstring = !com.tencent.mm.sdk.platformtools.x8.K0(strC) ? this.f69206n.substring(strC.length() + 1) : this.f69206n.substring(1);
        } else {
            strSubstring = this.f69206n;
            strC = "";
        }
        String strA = com.tencent.mm.sdk.platformtools.z2.a(strSubstring);
        HashMap map = new HashMap();
        this.K = map;
        map.put("origin_username", this.f69208p);
        this.K.put("phone_num", strA);
        this.K.put("country_num", strC);
        this.K.put("reg_sessionid", this.G);
        setActionbarColor(getContext().getResources().getColor(R.color.aaw));
        hideActionbarLine();
        setMMTitle("");
        initView();
        this.D = new yy0.f();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.WXAccountEnsurePage);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(this, this.K);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 4, 34575);
        SummaryBelowPreference summaryBelowPreference = (SummaryBelowPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("force_reg");
        SummaryBelowPreference summaryBelowPreference2 = (SummaryBelowPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("continue_login");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(summaryBelowPreference.B(null, null), "register_continute");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(summaryBelowPreference.B(null, null), this.K);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(summaryBelowPreference.B(null, null), 8, 34575);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(summaryBelowPreference2.B(null, null), "login_now");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(summaryBelowPreference2.B(null, null), this.K);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(summaryBelowPreference2.B(null, null), 8, 34575);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.d().s(701, this);
        rg0.j1.d().s(252, this);
        rg0.j1.d().s(126, this);
        rg0.j1.d().s(255, this);
        rg0.j1.d().s(145, this);
        yy0.f fVar = this.D;
        if (fVar != null) {
            fVar.a();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        N6();
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.M.dead();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if ("continue_login".equals(str)) {
            this.f69213u = new i9(new qb(this), this.f69208p, this.f69209q, this.f69206n);
            ql3.f.INSTANCE.idkeyStat(2096L, 3L, 1L, false);
            this.f69213u.b(this);
            return true;
        }
        if (!"force_reg".equals(str)) {
            return true;
        }
        ql3.f.INSTANCE.idkeyStat(2096L, 2L, 1L, false);
        O6();
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.M.alive();
        super.onResume();
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(getClass().getName());
        sb6.append(",R200_600,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R200_600"));
        sb6.append(",1");
        l01.a.b(10645, sb6.toString());
        l01.a.d("R200_600");
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x036b  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r24, int r25, java.lang.String r26, com.tencent.mm.modelbase.n1 r27) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 1044
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.MobileLoginOrForceReg.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
