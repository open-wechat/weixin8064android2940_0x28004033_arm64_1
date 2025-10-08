package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LoginDisasterEvent;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.base.MMFormInputView;
import com.tencent.mm.ui.base.WeAgreementCheckBox;
import com.tencent.mm.ui.oj;
import dl.hj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

@tw4.a(1)
/* loaded from: classes13.dex */
public class RegByMobileRegAIOUI extends MMSecDataActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int X = 0;
    public ImageView B;
    public ImageView C;
    public MMFormInputView D;
    public Bitmap F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J */
    public String f69256J;
    public int K;
    public String L;
    public String M;

    /* renamed from: f */
    public View f69258f;

    /* renamed from: g */
    public TextView f69259g;

    /* renamed from: h */
    public EditText f69260h;

    /* renamed from: i */
    public TextView f69261i;

    /* renamed from: m */
    public MMFormInputView f69262m;

    /* renamed from: s */
    public com.tencent.mm.ui.widget.dialog.r3 f69268s;

    /* renamed from: t */
    public String f69269t;

    /* renamed from: u */
    public String f69270u;

    /* renamed from: x */
    public WeAgreementCheckBox f69273x;

    /* renamed from: y */
    public Button f69274y;

    /* renamed from: z */
    public MMFormInputView f69275z;

    /* renamed from: e */
    public String f69257e = "";

    /* renamed from: n */
    public String f69263n = null;

    /* renamed from: o */
    public String f69264o = null;

    /* renamed from: p */
    public String f69265p = null;

    /* renamed from: q */
    public String f69266q = null;

    /* renamed from: r */
    public final boolean f69267r = true;

    /* renamed from: v */
    public String f69271v = null;

    /* renamed from: w */
    public String f69272w = null;
    public boolean A = false;
    public int E = 0;
    public int N = 0;
    public boolean P = true;
    public final ThirdAppRegisterStruct Q = new ThirdAppRegisterStruct();
    public String R = "";
    public final IListener S = new IListener<LoginDisasterEvent>(this, com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.account.ui.RegByMobileRegAIOUI.1
        public AnonymousClass1(RegByMobileRegAIOUI this, androidx.lifecycle.y yVar) {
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegByMobileRegAIOUI", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    };
    public String T = "";
    public final yy0.c1 U = new yy0.c1();
    public boolean V = false;
    public int W = 60;

    /* renamed from: com.tencent.mm.plugin.account.ui.RegByMobileRegAIOUI$1 */
    /* loaded from: classes10.dex */
    public class AnonymousClass1 extends IListener<LoginDisasterEvent> {
        public AnonymousClass1(RegByMobileRegAIOUI this, androidx.lifecycle.y yVar) {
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegByMobileRegAIOUI", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    }

    public final void L6(String str) {
        if (c01.b.a(this, this.f69275z.getText().toString())) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f69268s;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            this.U.a(this, new de(this, str));
        }
    }

    public final boolean M6() {
        boolean z16;
        boolean z17 = !com.tencent.mm.sdk.platformtools.x8.K0(this.f69265p);
        Editable[] editableArr = {this.f69260h.getText(), this.f69275z.getText(), this.D.getText()};
        for (int i16 = 0; i16 < 3; i16++) {
            Editable editable = editableArr[i16];
            if (editable == null || editable.toString().length() == 0) {
                z16 = false;
                break;
            }
        }
        z16 = true;
        boolean z18 = z17 & (z16 && this.f69267r);
        if (z18) {
            this.f69274y.setEnabled(true);
        } else {
            this.f69274y.setEnabled(false);
        }
        return z18;
    }

    public final void N6() {
        synchronized (this) {
            if (!this.V) {
                boolean z16 = true;
                this.V = true;
                finish();
                Intent intent = new Intent();
                intent.putExtra("bindmcontact_mobile", this.f69271v + " " + O6());
                intent.putExtra("bindmcontact_shortmobile", this.f69272w);
                intent.putExtra("country_name", this.f69264o);
                intent.putExtra("couttry_code", this.f69265p);
                intent.putExtra("mobileverify_countdownsec", this.W);
                intent.putExtra("kintent_nickname", this.D.getText().toString());
                intent.putExtra("kintent_password", this.f69275z.getText().toString());
                intent.putExtra("kintent_hasavatar", this.A);
                intent.putExtra("key_reg_style", 1);
                intent.putExtra("regsession_id", this.G);
                intent.putExtra("reg_3d_app_ticket", this.f69256J);
                intent.putExtra("reg_3d_app_type", this.K);
                intent.putExtra("mobile_verify_purpose", 2);
                if (this.N != 3) {
                    z16 = false;
                }
                intent.putExtra("mobileverify_useDialCode", z16);
                startActivity(MobileVerifyUI.class, intent);
            }
        }
    }

    public final String O6() {
        return this.f69260h.getText().toString().trim().replace("+86", "");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P6() {
        /*
            r9 = this;
            int r0 = r9.N
            r1 = 3
            if (r0 != r1) goto La
            r9.N6()
            goto La4
        La:
            r0 = 2131756318(0x7f10051e, float:1.914354E38)
            java.lang.String r2 = r9.getString(r0)
            r0 = 2131773855(0x7f10499f, float:1.917911E38)
            java.lang.String r3 = r9.getString(r0)
            r4 = 1
            r5 = 1
            com.tencent.mm.plugin.account.ui.le r6 = new com.tencent.mm.plugin.account.ui.le
            r6.<init>(r9)
            r1 = r9
            com.tencent.mm.ui.widget.dialog.r3 r0 = tw4.e1.P(r1, r2, r3, r4, r5, r6)
            r9.f69268s = r0
            java.lang.String r0 = r9.I
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            java.lang.String r1 = "MicroMsg.RegByMobileRegAIOUI"
            if (r0 != 0) goto L31
            goto L65
        L31:
            boolean r0 = com.tencent.mm.sdk.platformtools.w4.t(r9)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r2 = com.tencent.mm.sdk.platformtools.w4.v(r9)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r3 = vn.w0.o()
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2, r3}
            java.lang.String r2 = "isMobile:%s, isMobileOpen:%s, SIM iso:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            boolean r0 = com.tencent.mm.sdk.platformtools.w4.t(r9)
            if (r0 != 0) goto L68
            boolean r0 = com.tencent.mm.sdk.platformtools.w4.v(r9)
            if (r0 == 0) goto L65
            java.lang.String r0 = vn.w0.o()
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L65
            goto L68
        L65:
            r0 = 1
        L66:
            r8 = r0
            goto L6a
        L68:
            r0 = 2
            goto L66
        L6a:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "select mobile check type %d"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            qu0.g r0 = new qu0.g
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r9.f69271v
            r1.append(r2)
            java.lang.String r2 = r9.f69272w
            r1.append(r2)
            java.lang.String r3 = r1.toString()
            r4 = 14
            java.lang.String r5 = ""
            r6 = 0
            java.lang.String r7 = ""
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = r9.G
            r0.V(r1)
            com.tencent.mm.modelbase.s1 r1 = rg0.j1.d()
            r1.g(r0)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.RegByMobileRegAIOUI.P6():void");
    }

    public final void Q6() {
        l01.a.e(null);
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(getClass().getName());
        sb6.append(",RE200_100,");
        rg0.j1.b();
        sb6.append(rg0.m.f("RE200_100"));
        sb6.append(",2");
        l01.a.c(10645, false, sb6.toString());
        finish();
        overridePendingTransition(R.anim.p, R.anim.p);
    }

    public final void R6() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69264o) || com.tencent.mm.sdk.platformtools.x8.K0(this.f69265p)) {
            this.f69259g.setText(getString(R.string.gwa));
        } else {
            this.f69259g.setText(com.tencent.mm.sdk.platformtools.g5.b(this.f69264o, this.f69265p));
        }
    }

    public final void S6() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.I)) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f69268s;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f69268s = tw4.e1.P(this, getString(R.string.yv), getString(R.string.zq), true, true, null);
        rg0.j1.d().g(new vz0.e0(1, 1, this.I));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cdr;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        cv0.a aVarA;
        this.f69258f = findViewById(R.id.cjz);
        this.f69259g = (TextView) findViewById(R.id.ck1);
        this.f69261i = (TextView) findViewById(R.id.lru);
        MMFormInputView mMFormInputView = (MMFormInputView) findViewById(R.id.ls1);
        this.f69262m = mMFormInputView;
        mMFormInputView.setInputType(3);
        this.f69260h = this.f69262m.getContentEditText();
        this.f69273x = (WeAgreementCheckBox) findViewById(R.id.tzs);
        this.f69274y = (Button) findViewById(R.id.lrn);
        this.B = (ImageView) findViewById(R.id.mnp);
        this.C = (ImageView) findViewById(R.id.mnr);
        MMFormInputView mMFormInputView2 = (MMFormInputView) findViewById(R.id.lrz);
        this.f69275z = mMFormInputView2;
        a45.f fVarB = a45.f.b(mMFormInputView2.getContentEditText());
        fVarB.f1004f = 0;
        fVarB.f1003e = 16;
        fVarB.d(null);
        this.D = (MMFormInputView) findViewById(R.id.lrp);
        this.f69273x.setAgreementCheckBoxListener(new me(this));
        boolean[] zArr = {true};
        this.f69260h.addTextChangedListener(new ne(this, zArr));
        this.f69260h.setOnFocusChangeListener(new oe(this, zArr));
        this.f69275z.a(new pe(this));
        this.f69275z.setOnFocusChangeListener(new qe(this));
        this.D.a(new re(this));
        this.D.setOnFocusChangeListener(new se(this));
        boolean[] zArr2 = {false};
        this.f69274y.setOnTouchListener(new te(this, zArr2));
        this.f69274y.setOnClickListener(new xd(this, zArr2));
        this.f69274y.setEnabled(false);
        if (com.tencent.mm.sdk.platformtools.aa.b()) {
            this.f69265p = "1";
            this.f69264o = cv0.b.b("1");
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69265p)) {
            this.f69264o = getString(R.string.blk);
            this.f69265p = com.tencent.mm.sdk.platformtools.g5.g(getString(R.string.blj));
        } else {
            this.f69264o = cv0.b.b(this.f69265p);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.H)) {
            this.f69261i.setText(this.H);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69264o) || com.tencent.mm.sdk.platformtools.x8.K0(this.f69265p)) {
            this.f69266q = ((TelephonyManager) getSystemService("phone")).getSimCountryIso();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegByMobileRegAIOUI", "tm.getSimCountryIso()" + this.f69266q, null);
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69266q) || (aVarA = cv0.b.a(this.f69266q)) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RegByMobileRegAIOUI", "getDefaultCountryInfo error", null);
            } else {
                this.f69264o = aVarA.f206380c;
                this.f69265p = aVarA.f206379b;
            }
        }
        R6();
        String str = this.f69263n;
        String str2 = "";
        if (str != null && !str.equals("")) {
            this.f69260h.setText(this.f69263n);
        }
        this.f69258f.setOnClickListener(new yd(this));
        setBackBtn(new zd(this), R.raw.actionbar_icon_close_black);
        this.B.setOnClickListener(new ae(this));
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.I)) {
            rg0.j1.e().g(new be(this));
        } else {
            this.D.setText(this.L);
            rg0.j1.e().g(new ce(this));
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.R)) {
            View view = this.f69258f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f69260h.setEnabled(false);
            this.f69260h.setText("+86 " + this.R);
            this.f69260h.setTextColor(getColor(R.color.jj));
        }
        if (tq4.lf.f366630k) {
            str2 = getString(R.string.wp) + js4.r.b(this);
        } else {
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        setMMTitle(str2);
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        if (eo.h.c(23)) {
            getWindow().setStatusBarColor(getResources().getColor(R.color.aaw));
            updataStatusBarIcon(oj.C());
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 30846) {
            if (i17 == -1 && M6()) {
                P6();
                l01.a.e("RE200_250");
                return;
            }
            return;
        }
        if (i16 == 30847) {
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("result_data") : null;
            if (bundleExtra == null || !bundleExtra.getString("go_next", "").equals("agree_privacy")) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(712L, 1L, 1L, false);
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(712L, 2L, 1L, false);
            this.P = false;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.I)) {
                S6();
                return;
            }
            L6(this.f69271v + this.f69272w);
            return;
        }
        if (i17 != 100) {
            Bitmap bitmapBa = ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ba(this, i16, i17, intent);
            this.F = bitmapBa;
            if (bitmapBa != null) {
                this.B.setImageBitmap(bitmapBa);
                this.A = true;
                this.C.setVisibility(8);
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("country_name");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f69264o = stringExtra;
        String stringExtra2 = intent.getStringExtra("couttry_code");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f69265p = stringExtra2;
        String stringExtra3 = intent.getStringExtra("iso_code");
        this.f69266q = stringExtra3 != null ? stringExtra3 : "";
        if (!cv0.c.e(this.f69265p)) {
            R6();
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.I) && !com.tencent.mm.sdk.platformtools.x8.K0(this.L) && !com.tencent.mm.sdk.platformtools.x8.K0(this.M)) {
            R6();
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) MobileInputUI.class);
        intent2.putExtra("mobile_input_purpose", 2);
        intent2.putExtra("couttry_code", this.f69265p);
        intent2.putExtra("country_name", this.f69264o);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
        overridePendingTransition(R.anim.p, R.anim.p);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        super.setRequestedOrientation(1);
        String stringExtra = getIntent().getStringExtra("country_name");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f69264o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("couttry_code");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f69265p = com.tencent.mm.sdk.platformtools.g5.g(stringExtra2);
        String stringExtra3 = getIntent().getStringExtra("iso_code");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f69266q = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("bindmcontact_shortmobile");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f69263n = stringExtra4;
        this.H = getIntent().getStringExtra("register_title");
        this.L = getIntent().getStringExtra("register_nick_name");
        this.M = getIntent().getStringExtra("register_avatar");
        this.I = getIntent().getStringExtra("third_app_token");
        this.K = getIntent().getIntExtra("reg_3d_app_type", 0);
        String stringExtra5 = getIntent().getStringExtra("KForceMobileNum");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.R = stringExtra5;
        String stringExtra6 = getIntent().getStringExtra("KForceMobileMsgId");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        this.f69257e = stringExtra6;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.R)) {
            this.f69257e = "";
        } else {
            this.f69271v = "+86";
            this.f69265p = "86";
            this.f69272w = this.R;
        }
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        xc3.r.INSTANCE.W6("ie_reg");
        this.Q.k();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        Q6();
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f69268s;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.S.dead();
        rg0.j1.d().s(701, this);
        rg0.j1.d().s(252, this);
        rg0.j1.d().s(145, this);
        rg0.j1.d().s(132, this);
        rg0.j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.ac.CTRL_INDEX, this);
        rg0.j1.d().s(252, this);
        rg0.j1.d().s(701, this);
        l01.a.d("RE200_100");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.S.alive();
        super.onResume();
        rg0.j1.d().a(701, this);
        rg0.j1.d().a(252, this);
        rg0.j1.d().a(145, this);
        rg0.j1.d().a(132, this);
        rg0.j1.d().a(com.tencent.mm.plugin.appbrand.jsapi.ac.CTRL_INDEX, this);
        rg0.j1.d().a(252, this);
        rg0.j1.d().a(701, this);
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(getClass().getName());
        sb6.append(",RE200_100,");
        rg0.j1.b();
        sb6.append(rg0.m.f("RE200_100"));
        sb6.append(",1");
        l01.a.c(10645, true, sb6.toString());
        this.E = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x039f  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r19, int r20, java.lang.String r21, com.tencent.mm.modelbase.n1 r22) {
        /*
            Method dump skipped, instructions count: 999
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.RegByMobileRegAIOUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(nb3.d.class);
        hashSet.add(i01.b.class);
    }
}
