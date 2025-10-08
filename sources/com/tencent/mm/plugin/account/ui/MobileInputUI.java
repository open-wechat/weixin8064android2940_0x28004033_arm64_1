package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LoginDisasterEvent;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMBottomButtonList;
import com.tencent.mm.ui.base.MMFormInputView;
import com.tencent.mm.ui.base.MMFormVerifyCodeInputView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ok;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import dl.hj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;

@tw4.a(1)
/* loaded from: classes13.dex */
public class MobileInputUI extends MMSecDataActivity {
    public static final /* synthetic */ int T = 0;
    public String G;
    public int I;

    /* renamed from: J */
    public hb f69178J;
    public boolean L;
    public boolean M;
    public String N;

    /* renamed from: e */
    public EditText f69179e;

    /* renamed from: f */
    public MMFormInputView f69180f;

    /* renamed from: g */
    public EditText f69181g;

    /* renamed from: h */
    public MMFormInputView f69182h;

    /* renamed from: i */
    public MMFormVerifyCodeInputView f69183i;

    /* renamed from: m */
    public LinearLayout f69184m;

    /* renamed from: n */
    public TextView f69185n;

    /* renamed from: o */
    public com.tencent.mm.ui.widget.dialog.r3 f69186o;

    /* renamed from: p */
    public View f69187p;

    /* renamed from: q */
    public CheckBox f69188q;

    /* renamed from: r */
    public TextView f69189r;

    /* renamed from: s */
    public Button f69190s;

    /* renamed from: t */
    public TextView f69191t;

    /* renamed from: u */
    public TextView f69192u;

    /* renamed from: v */
    public TextView f69193v;

    /* renamed from: w */
    public Button f69194w;

    /* renamed from: x */
    public Button f69195x;

    /* renamed from: y */
    public MMBottomButtonList f69196y;

    /* renamed from: z */
    public final boolean f69197z = true;
    public String A = null;
    public String B = null;
    public String C = null;
    public String D = null;
    public String E = null;
    public String F = null;
    public int H = 0;
    public int[] K = new int[5];
    public String P = "";
    public String Q = "";
    public final IListener R = new IListener<LoginDisasterEvent>(this, com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.account.ui.MobileInputUI.1
        public AnonymousClass1(MobileInputUI this, androidx.lifecycle.y yVar) {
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileInputUI", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileInputUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/MobileInputUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    };
    public final yy0.c1 S = new yy0.c1();

    /* renamed from: com.tencent.mm.plugin.account.ui.MobileInputUI$1 */
    /* loaded from: classes10.dex */
    public class AnonymousClass1 extends IListener<LoginDisasterEvent> {
        public AnonymousClass1(MobileInputUI this, androidx.lifecycle.y yVar) {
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileInputUI", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileInputUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/MobileInputUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    }

    public boolean L6() {
        if (this.f69181g.getText() == null || com.tencent.mm.sdk.platformtools.x8.K0(this.f69181g.getText().toString()) || !this.f69197z) {
            return false;
        }
        return (this.H == 2 && (this.f69179e.getText() == null || com.tencent.mm.sdk.platformtools.x8.K0(this.f69179e.getText().toString()))) ? false : true;
    }

    public final void M6() {
        if (!this.L) {
            this.f69178J.b(gb.GoBack);
            l01.a.e(this.G);
            hideVKB();
            finish();
            return;
        }
        hideVKB();
        Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(this);
        intentB.addFlags(67108864);
        intentB.putExtra("can_finish", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileInputUI", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/MobileInputUI", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
        tw4.f.i(this);
    }

    public final boolean N6() {
        int i16 = this.I;
        return i16 == 7 || i16 == 6;
    }

    public final boolean O6() {
        return this.H == 2;
    }

    public final void P6() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.D) || com.tencent.mm.sdk.platformtools.x8.K0(this.E)) {
            this.f69185n.setText(getString(R.string.gwa));
        } else {
            this.f69185n.setText(com.tencent.mm.sdk.platformtools.g5.b(this.D, this.E));
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.p, R.anim.p);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14262, Integer.valueOf(this.K[0]), Integer.valueOf(this.K[1]), Integer.valueOf(this.K[2]), Integer.valueOf(this.K[3]), Integer.valueOf(this.K[4]));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c1z;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        cv0.a aVarA;
        String str;
        MMFormInputView mMFormInputView = (MMFormInputView) findViewById(R.id.mnt);
        this.f69182h = mMFormInputView;
        EditText contentEditText = mMFormInputView.getContentEditText();
        this.f69179e = contentEditText;
        a45.f fVarB = a45.f.b(contentEditText);
        fVarB.f1004f = 0;
        fVarB.f1003e = 16;
        fVarB.d(null);
        MMFormInputView mMFormInputView2 = (MMFormInputView) findViewById(R.id.jn9);
        this.f69180f = mMFormInputView2;
        mMFormInputView2.setInputType(3);
        this.f69181g = this.f69180f.getContentEditText();
        MMFormVerifyCodeInputView mMFormVerifyCodeInputView = (MMFormVerifyCodeInputView) findViewById(R.id.n16);
        this.f69183i = mMFormVerifyCodeInputView;
        mMFormVerifyCodeInputView.setInputType(3);
        this.f69184m = (LinearLayout) findViewById(R.id.cjz);
        this.f69185n = (TextView) findViewById(R.id.ck1);
        this.f69187p = findViewById(R.id.lrm);
        this.f69188q = (CheckBox) findViewById(R.id.lrt);
        this.f69189r = (TextView) findViewById(R.id.lrs);
        this.f69190s = (Button) findViewById(R.id.kao);
        this.f69191t = (TextView) findViewById(R.id.ns);
        this.f69192u = (TextView) findViewById(R.id.ls_);
        this.f69193v = (TextView) findViewById(R.id.ipf);
        ((InputPanelLinearLayout) findViewById(R.id.keyboard_change_input_panel)).a(new y45.v() { // from class: com.tencent.mm.plugin.account.ui.MobileInputUI$$a
            @Override // y45.v
            public final void C2(boolean z16, int i16) {
                MobileInputUI mobileInputUI = this.f69198d;
                if (!z16) {
                    mobileInputUI.f69178J.b(gb.HideVkb);
                } else {
                    int i17 = MobileInputUI.T;
                    mobileInputUI.getClass();
                }
            }
        });
        this.f69194w = (Button) findViewById(R.id.iov);
        this.f69195x = (Button) findViewById(R.id.iog);
        this.f69184m.setVisibility(8);
        this.f69182h.setVisibility(8);
        this.f69183i.setVisibility(8);
        this.f69180f.setVisibility(8);
        this.f69192u.setVisibility(8);
        this.f69193v.setVisibility(8);
        this.f69190s.setVisibility(8);
        View view = this.f69187p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileInputUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/account/ui/MobileInputUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f69194w.setVisibility(8);
        ok.i(this.f69194w.getPaint());
        boolean[] zArr = {true};
        this.f69181g.setOnFocusChangeListener(new ab(this, zArr));
        this.f69181g.addTextChangedListener(new bb(this, zArr));
        this.f69179e.addTextChangedListener(new cb(this));
        this.f69181g.setOnEditorActionListener(new db(this));
        this.f69181g.setOnKeyListener(new eb(this));
        boolean[] zArr2 = {false};
        this.f69190s.setEnabled(true);
        this.f69190s.setOnTouchListener(new fb(this, zArr2));
        this.f69190s.setOnClickListener(new ta(this, zArr2));
        com.tencent.mm.sdk.platformtools.aa.b();
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.E)) {
            this.D = getString(R.string.blk);
            this.E = com.tencent.mm.sdk.platformtools.g5.g(getString(R.string.blj));
        } else {
            this.D = cv0.b.b(this.E);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.D) || com.tencent.mm.sdk.platformtools.x8.K0(this.E)) {
            String simCountryIso = ((TelephonyManager) getSystemService("phone")).getSimCountryIso();
            this.F = simCountryIso;
            if (com.tencent.mm.sdk.platformtools.x8.K0(simCountryIso) || (aVarA = cv0.b.a(this.F)) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MobileInputUI", "getDefaultCountryInfo error", null);
            } else {
                this.E = com.tencent.mm.sdk.platformtools.g5.g(aVarA.f206379b);
                this.D = aVarA.f206380c;
            }
        }
        P6();
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.C)) {
            this.f69181g.setText(this.C);
        }
        this.f69184m.setOnClickListener(new ua(this));
        if (tq4.lf.f366630k) {
            str = getString(R.string.wp) + js4.r.b(this);
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            str = "";
        }
        setMMTitle(str);
        setActionbarColor(getResources().getColor(R.color.a07));
        hideActionbarLine();
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        if ((i16 == 788529167 || i16 == 788529166) || vs4.c.a()) {
            addIconOptionMenu(0, getString(R.string.xz), R.raw.icons_outlined_setting, new va(this));
        }
        this.f69196y = j01.h.b(this, new wa(this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, is4.a.f(this, R.dimen.dj), 0, 0);
        layoutParams.gravity = 1;
        this.f69196y.setLayoutParams(layoutParams);
        ((LinearLayout) findViewById(R.id.keyboard_change_input_panel)).addView(this.f69196y);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        String str;
        super.onActivityResult(i16, i17, intent);
        Objects.toString(intent);
        gb gbVar = gb.GoNext;
        if (i16 == 32047) {
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("result_data") : null;
            if (bundleExtra == null || !bundleExtra.getString("go_next", "").equals("agree_privacy")) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(712L, 1L, 1L, false);
                hb hbVar = this.f69178J;
                if (hbVar instanceof u9) {
                    ((u9) hbVar).f69864i = 1;
                    return;
                }
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(712L, 2L, 1L, false);
            hb hbVar2 = this.f69178J;
            if (hbVar2 instanceof u9) {
                ((u9) hbVar2).f69864i = 0;
            }
            hbVar2.b(gbVar);
            return;
        }
        if (i16 == 32046) {
            Bundle bundleExtra2 = intent != null ? intent.getBundleExtra("result_data") : null;
            if (i17 == -1 && bundleExtra2 != null && bundleExtra2.getString("go_next", "").equals("get_reg_verify_code")) {
                hb hbVar3 = this.f69178J;
                if (hbVar3 instanceof u9) {
                    ((u9) hbVar3).f69864i = 2;
                }
                hbVar3.b(gbVar);
                return;
            }
            return;
        }
        if (i16 == 32045) {
            Bundle bundleExtra3 = intent != null ? intent.getBundleExtra("result_data") : null;
            Map map = bundleExtra3 != null ? (Map) bundleExtra3.getSerializable("next_params") : null;
            if (map != null && (str = (String) map.get("next_step")) != null && str.equals("continue_with_password")) {
                this.N = (String) map.get("spam_ctx");
                this.f69178J.b(gb.GoToVerifyPwd);
                return;
            } else {
                if (i17 == -1 && bundleExtra3 != null && bundleExtra3.getString("go_next", "").equals("auth_again")) {
                    hb hbVar4 = this.f69178J;
                    if (hbVar4 instanceof v9) {
                        hbVar4.b(gbVar);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (i16 == 32044) {
            Bundle bundleExtra4 = intent != null ? intent.getBundleExtra("result_data") : null;
            if (i17 == -1 && bundleExtra4 != null && bundleExtra4.getString("go_next", "").equals("auth_again")) {
                hb hbVar5 = this.f69178J;
                if (hbVar5 instanceof v9) {
                    ((v9) hbVar5).d(com.tencent.mm.sdk.platformtools.g5.h(this.A + this.B));
                    return;
                }
                return;
            }
            return;
        }
        if (i17 == -1) {
            if (i16 != 1024 || intent == null) {
                return;
            }
            String stringExtra = intent.getStringExtra("VoiceLoginAuthPwd");
            int intExtra = intent.getIntExtra("KVoiceHelpCode", 0);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                stringExtra.getClass();
            }
            if (intExtra == -217) {
                hideVKB();
                this.S.a(this, new xa(this));
                return;
            }
            return;
        }
        if (i17 != 100) {
            return;
        }
        String stringExtra2 = intent.getStringExtra("country_name");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.D = stringExtra2;
        String stringExtra3 = intent.getStringExtra("couttry_code");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.E = stringExtra3;
        String stringExtra4 = intent.getStringExtra("iso_code");
        this.F = stringExtra4 != null ? stringExtra4 : "";
        if (this.H != 2 || cv0.c.e(this.E)) {
            P6();
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) RegByMobileRegAIOUI.class);
        intent2.putExtra("couttry_code", this.E);
        intent2.putExtra("country_name", this.D);
        intent2.putExtra("iso_code", this.F);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileInputUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/MobileInputUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        super.setRequestedOrientation(1);
        getWindow().getDecorView().setBackgroundColor(getContext().getResources().getColor(R.color.a08));
        this.H = getIntent().getIntExtra("mobile_input_purpose", 0);
        this.I = getIntent().getIntExtra("mobile_auth_type", 0);
        this.L = getIntent().getBooleanExtra("can_finish", false);
        setBackBtn(new ya(this), R.raw.actionbar_icon_close_black);
        setActionbarColor(getContext().getResources().getColor(R.color.a07));
        hideActionbarLine();
        int i16 = this.H;
        if (i16 == -1) {
            this.f69178J = new v9();
        } else if (i16 != 1) {
            if (i16 != 2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MobileInputUI", "wrong purpose %s", Integer.valueOf(i16));
                finish();
                return;
            }
            this.f69178J = new u9();
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(getIntent().getStringExtra("auth_ticket"))) {
            int[] intArrayExtra = getIntent().getIntArrayExtra("kv_report_login_method_data");
            if (intArrayExtra != null) {
                this.K = intArrayExtra;
            }
            this.f69178J = new o9();
        } else {
            this.f69178J = new v9();
        }
        String stringExtra = getIntent().getStringExtra("couttry_code");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.E = com.tencent.mm.sdk.platformtools.g5.g(stringExtra);
        String stringExtra2 = getIntent().getStringExtra("country_name");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.D = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("iso_code");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.F = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("bindmcontact_shortmobile");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.C = stringExtra4;
        this.A = com.tencent.mm.sdk.platformtools.g5.a(this.E);
        String stringExtra5 = getIntent().getStringExtra("input_mobile_number");
        this.B = stringExtra5 != null ? stringExtra5 : "";
        this.G = l01.a.a();
        initView();
        if (getIntent().getBooleanExtra("from_deep_link", false) && !com.tencent.mm.sdk.platformtools.x8.K0(this.A) && !com.tencent.mm.sdk.platformtools.x8.K0(this.B)) {
            this.f69180f.setText(this.B);
        }
        this.f69178J.a(this);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (oj.A() || oj.Q()) {
            vz0.y yVar = vz0.z.f387276a;
            vz0.z.a(this.f69195x, this);
            if (oj.A() && !oj.Q()) {
                this.f69195x.setText(getResources().getString(R.string.gi4));
            } else if (oj.Q()) {
                this.f69195x.setText(getResources().getString(R.string.fe_));
            } else {
                this.f69195x.setText(getResources().getString(R.string.gh_));
            }
            this.f69195x.setOnClickListener(new za(this));
        }
        this.M = getIntent().getBooleanExtra("from_switch_account", false);
        ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
        ((nc0.a0) ((mc0.e) bv4.n0.c(mc0.e.class))).getClass();
        com.tencent.mm.xwebutil.t0.a(this, 6);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        boolean zO6 = O6();
        xc3.r rVar = xc3.r.INSTANCE;
        if (zO6) {
            rVar.W6("ie_reg_eu");
        }
        if (N6()) {
            rVar.W6("ie_login");
        }
        MMFormVerifyCodeInputView mMFormVerifyCodeInputView = this.f69183i;
        if (mMFormVerifyCodeInputView != null) {
            mMFormVerifyCodeInputView.b();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        M6();
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.R.dead();
        this.f69178J.stop();
        hideVKB();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        this.S.c(this, i16, strArr, iArr);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.R.alive();
        super.onResume();
        this.f69178J.start();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public void setRequestedOrientation(int i16) {
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(nb3.d.class);
    }
}
