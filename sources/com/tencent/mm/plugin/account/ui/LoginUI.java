package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LoginDisasterEvent;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMBottomButtonList;
import com.tencent.mm.ui.applet.SecurityImage;
import com.tencent.mm.ui.base.MMClearEditText;
import com.tencent.mm.ui.base.MMFormInputView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ok;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import dl.hj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

@tw4.a(1)
/* loaded from: classes13.dex */
public class LoginUI extends MMSecDataActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int I = 0;
    public MMBottomButtonList A;

    /* renamed from: e */
    public MMClearEditText f69112e;

    /* renamed from: f */
    public MMClearEditText f69113f;

    /* renamed from: g */
    public MMFormInputView f69114g;

    /* renamed from: h */
    public MMFormInputView f69115h;

    /* renamed from: m */
    public String f69117m;

    /* renamed from: n */
    public String f69118n;

    /* renamed from: o */
    public String f69119o;

    /* renamed from: t */
    public String f69124t;

    /* renamed from: u */
    public Button f69125u;

    /* renamed from: v */
    public Button f69126v;

    /* renamed from: w */
    public Button f69127w;

    /* renamed from: x */
    public yy0.f f69128x;

    /* renamed from: y */
    public String f69129y;

    /* renamed from: z */
    public boolean f69130z;

    /* renamed from: i */
    public ProgressDialog f69116i = null;

    /* renamed from: p */
    public SecurityImage f69120p = null;

    /* renamed from: q */
    public final w5 f69121q = new w5();

    /* renamed from: r */
    public String f69122r = "";

    /* renamed from: s */
    public int f69123s = 0;
    public Boolean B = Boolean.FALSE;
    public final TextWatcher C = new p6(this);
    public boolean D = false;
    public final IListener E = new IListener<LoginDisasterEvent>(this, com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.account.ui.LoginUI.2
        public AnonymousClass2(LoginUI this, androidx.lifecycle.y yVar) {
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginUI", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginUI$2", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/LoginUI$2", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    };
    public final boolean[] F = {true};
    public String G = "";
    public final yy0.c1 H = new yy0.c1();

    /* renamed from: com.tencent.mm.plugin.account.ui.LoginUI$2 */
    /* loaded from: classes10.dex */
    public class AnonymousClass2 extends IListener<LoginDisasterEvent> {
        public AnonymousClass2(LoginUI this, androidx.lifecycle.y yVar) {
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginUI", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginUI$2", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/LoginUI$2", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    }

    public static void L6(LoginUI loginUI) {
        loginUI.getClass();
        rg0.j1.i().l("");
        Intent intent = new Intent();
        intent.putExtra("Intro_Switch", true).addFlags(67108864);
        loginUI.finish();
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.r(intent, loginUI);
    }

    public final void M6() {
        String strTrim = this.f69112e.getText().toString().trim();
        w5 w5Var = this.f69121q;
        w5Var.f69912b = strTrim;
        w5Var.f69913c = this.f69113f.getText().toString();
        if (w5Var.f69912b.equals("")) {
            tw4.e1.i(this, R.string.k6d, R.string.gi1);
        } else {
            if (w5Var.f69913c.equals("")) {
                tw4.e1.i(this, R.string.k67, R.string.gi1);
                return;
            }
            hideVKB();
            this.H.a(this, new r6(this));
        }
    }

    public final void N6() {
        Intent intent = new Intent(this, (Class<?>) MobileInputUI.class);
        int[] iArr = new int[5];
        iArr[0] = 2;
        intent.putExtra("mobile_input_purpose", 1);
        intent.putExtra("kv_report_login_method_data", iArr);
        intent.putExtra("from_switch_account", this.f69130z);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginUI", "jumpToMobileInputUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/LoginUI", "jumpToMobileInputUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.p, R.anim.p);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bst;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f69114g = (MMFormInputView) findViewById(R.id.iod);
        TextView textView = (TextView) findViewById(R.id.ipf);
        String str = com.tencent.mm.sdk.platformtools.d9.f182035a;
        if (ga5.a.f236988a.a()) {
            this.f69114g.setHint(R.string.gh5);
            textView.setText(R.string.gho);
        } else {
            this.f69114g.setHint(R.string.gh6);
            textView.setText(R.string.ghp);
        }
        this.f69115h = (MMFormInputView) findViewById(R.id.ip_);
        InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) findViewById(R.id.keyboard_change_input_panel);
        if (inputPanelLinearLayout != null) {
            inputPanelLinearLayout.a(new y45.v() { // from class: com.tencent.mm.plugin.account.ui.LoginUI$$a
                @Override // y45.v
                public final void C2(boolean z16, int i16) {
                    LoginUI loginUI = this.f69131d;
                    if (z16) {
                        int i17 = LoginUI.I;
                        loginUI.getClass();
                    } else if (loginUI.B.booleanValue()) {
                        loginUI.B = Boolean.FALSE;
                        loginUI.N6();
                    }
                }
            });
        }
        this.f69112e = (MMClearEditText) this.f69114g.getContentEditText();
        MMClearEditText mMClearEditText = (MMClearEditText) this.f69115h.getContentEditText();
        this.f69113f = mMClearEditText;
        a45.f fVarB = a45.f.b(mMClearEditText);
        fVarB.f1004f = 0;
        fVarB.f1003e = 16;
        fVarB.d(null);
        this.f69112e.addTextChangedListener(new t6(this));
        this.f69112e.setOnFocusChangeListener(new u6(this));
        this.f69113f.setOnFocusChangeListener(new v6(this));
        Button button = (Button) findViewById(R.id.iol);
        this.f69125u = button;
        button.setEnabled(false);
        this.f69126v = (Button) findViewById(R.id.iov);
        this.f69127w = (Button) findViewById(R.id.iog);
        setMMTitle("");
        setBackBtn(new w6(this), R.raw.actionbar_icon_close_black);
        boolean[] zArr = {false};
        this.f69125u.setOnClickListener(new x6(this, zArr));
        this.f69125u.setOnTouchListener(new y6(this, zArr));
        ok.i(this.f69126v.getPaint());
        this.f69126v.setOnClickListener(new z6(this));
        String stringExtra = getIntent().getStringExtra("auth_ticket");
        this.f69117m = stringExtra;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            MMClearEditText mMClearEditText2 = this.f69112e;
            String strC = w5.c();
            if (strC == null) {
                strC = "";
            }
            mMClearEditText2.setText(strC);
            MMClearEditText mMClearEditText3 = this.f69113f;
            String strD = w5.d();
            mMClearEditText3.setText(strD != null ? strD : "");
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new e6(this), 500L);
        }
        MMClearEditText mMClearEditText4 = this.f69112e;
        TextWatcher textWatcher = this.C;
        mMClearEditText4.addTextChangedListener(textWatcher);
        this.f69113f.addTextChangedListener(textWatcher);
        this.f69113f.setOnEditorActionListener(new f6(this));
        this.f69113f.setOnKeyListener(new g6(this));
        if (com.tencent.mm.sdk.platformtools.a0.f181955j) {
            ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
            com.tencent.mm.ui.nb.j(this, null);
        }
        String stringExtra2 = getIntent().getStringExtra("login_username");
        this.D = getIntent().getBooleanExtra("from_deep_link", false);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
            this.f69112e.setText(stringExtra2);
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (oj.A() || oj.Q()) {
            vz0.y yVar = vz0.z.f387276a;
            vz0.z.a(this.f69127w, this);
            if (oj.A() && !oj.Q()) {
                this.f69127w.setText(getResources().getString(R.string.gi4));
            } else if (oj.Q()) {
                this.f69127w.setText(getResources().getString(R.string.fe_));
            } else {
                this.f69127w.setText(getResources().getString(R.string.gh_));
            }
            this.f69127w.setOnClickListener(new h6(this));
        }
        this.A = j01.h.b(this, new i6(this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, is4.a.f(this, R.dimen.dj), 0, 0);
        layoutParams.gravity = 1;
        this.A.setLayoutParams(layoutParams);
        ((LinearLayout) findViewById(R.id.keyboard_change_input_panel)).addView(this.A);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        Bundle bundleExtra;
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1) {
            if (i16 != 1024 || intent == null) {
                if (i16 != 32644 || intent == null || (bundleExtra = intent.getBundleExtra("result_data")) == null || !bundleExtra.getString("go_next", "").equals("auth_again")) {
                    return;
                }
                M6();
                return;
            }
            String stringExtra = intent.getStringExtra("VoiceLoginAuthPwd");
            int intExtra = intent.getIntExtra("KVoiceHelpCode", 0);
            com.tencent.mm.sdk.platformtools.x8.K0(stringExtra);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                stringExtra.length();
            }
            if (intExtra == -217) {
                this.f69121q.f69913c = stringExtra;
                M6();
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        getWindow().getDecorView().setBackgroundColor(getContext().getResources().getColor(R.color.a08));
        if (tq4.lf.f366630k) {
            str = getString(R.string.wp) + js4.r.b(this);
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            str = "";
        }
        this.f69123s = getIntent().getIntExtra("login_type", 0);
        setMMTitle(str);
        setActionbarColor(getResources().getColor(R.color.a07));
        hideActionbarLine();
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        com.tencent.mm.ui.nb.e();
        this.f69124t = l01.a.a();
        initView();
        this.f69128x = new yy0.f();
        this.f69130z = getIntent().getBooleanExtra("from_switch_account", false);
        this.f69129y = nt0.l8.f314322c.a("login_weixin_username", "");
        int[] intArrayExtra = getIntent().getIntArrayExtra("kv_report_login_method_data");
        if (intArrayExtra != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14262, Integer.valueOf(intArrayExtra[0]), Integer.valueOf(intArrayExtra[1]), Integer.valueOf(intArrayExtra[2]), Integer.valueOf(intArrayExtra[3]), Integer.valueOf(intArrayExtra[4]));
        }
        ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
        ((nc0.a0) ((mc0.e) bv4.n0.c(mc0.e.class))).getClass();
        com.tencent.mm.xwebutil.t0.a(this, 6);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        yy0.f fVar = this.f69128x;
        if (fVar != null) {
            fVar.a();
        }
        rg0.j1.d().s(701, this);
        rg0.j1.d().s(252, this);
        xc3.r.INSTANCE.W6("ie_login_id");
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        hideVKB();
        l01.a.e(this.f69124t);
        com.tencent.mm.pluginsdk.model.app.p5.f178798h = null;
        com.tencent.mm.pluginsdk.model.app.p5.f178799i = -1L;
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        hideVKB();
        this.E.dead();
        int i16 = this.f69123s;
        if (i16 == 0) {
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.b();
            sb6.append(rg0.m.e());
            sb6.append(",");
            sb6.append(getClass().getName());
            sb6.append(",L100_100_logout,");
            rg0.j1.b();
            sb6.append(rg0.m.f("L100_100_logout"));
            sb6.append(",2");
            l01.a.c(10645, false, sb6.toString());
            return;
        }
        if (i16 == 1) {
            StringBuilder sb7 = new StringBuilder();
            rg0.j1.b();
            sb7.append(rg0.m.e());
            sb7.append(",");
            sb7.append(getClass().getName());
            sb7.append(",L400_100_login,");
            rg0.j1.b();
            sb7.append(rg0.m.f("L400_100_login"));
            sb7.append(",2");
            l01.a.c(10645, false, sb7.toString());
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        this.H.c(this, i16, strArr, iArr);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.E.alive();
        super.onResume();
        int i16 = this.f69123s;
        if (i16 == 0) {
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.b();
            sb6.append(rg0.m.e());
            sb6.append(",");
            sb6.append(getClass().getName());
            sb6.append(",L100_100_logout,");
            rg0.j1.b();
            sb6.append(rg0.m.f("L100_100_logout"));
            sb6.append(",1");
            l01.a.c(10645, true, sb6.toString());
            l01.a.d("L100_100_logout");
            return;
        }
        if (i16 == 1) {
            StringBuilder sb7 = new StringBuilder();
            rg0.j1.b();
            sb7.append(rg0.m.e());
            sb7.append(",");
            sb7.append(getClass().getName());
            sb7.append(",L400_100_login,");
            rg0.j1.b();
            sb7.append(rg0.m.f("L400_100_login"));
            sb7.append(",1");
            l01.a.c(10645, true, sb7.toString());
            l01.a.d("L400_100_login");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x027e  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r19, int r20, java.lang.String r21, com.tencent.mm.modelbase.n1 r22) {
        /*
            Method dump skipped, instructions count: 971
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.LoginUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(nb3.d.class);
    }
}
