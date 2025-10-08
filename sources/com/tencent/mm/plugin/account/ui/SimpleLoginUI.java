package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LoginDisasterEvent;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmWizardActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.applet.SecurityImage;
import com.tencent.mm.ui.base.MMClearEditText;
import com.tencent.mm.ui.base.MMFormInputView;
import com.tencent.mm.xlog.app.XLogSetup;
import dl.hj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* loaded from: classes13.dex */
public class SimpleLoginUI extends BaseMvvmWizardActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: w */
    public static final /* synthetic */ int f69351w = 0;

    /* renamed from: f */
    public MMFormInputView f69352f;

    /* renamed from: g */
    public MMFormInputView f69353g;

    /* renamed from: h */
    public MMClearEditText f69354h;

    /* renamed from: i */
    public MMClearEditText f69355i;

    /* renamed from: q */
    public String f69360q;

    /* renamed from: r */
    public String f69361r;

    /* renamed from: s */
    public Button f69362s;

    /* renamed from: t */
    public String f69363t;

    /* renamed from: m */
    public ProgressDialog f69356m = null;

    /* renamed from: n */
    public SecurityImage f69357n = null;

    /* renamed from: o */
    public final w5 f69358o = new w5();

    /* renamed from: p */
    public String f69359p = "";

    /* renamed from: u */
    public final TextWatcher f69364u = new qh(this);

    /* renamed from: v */
    public final IListener f69365v = new IListener<LoginDisasterEvent>(this, com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.account.ui.SimpleLoginUI.2
        public AnonymousClass2(SimpleLoginUI this, androidx.lifecycle.y yVar) {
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SimpleLoginUI", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/SimpleLoginUI$2", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/SimpleLoginUI$2", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    };

    /* renamed from: com.tencent.mm.plugin.account.ui.SimpleLoginUI$2 */
    /* loaded from: classes10.dex */
    public class AnonymousClass2 extends IListener<LoginDisasterEvent> {
        public AnonymousClass2(SimpleLoginUI this, androidx.lifecycle.y yVar) {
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SimpleLoginUI", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/SimpleLoginUI$2", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/SimpleLoginUI$2", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    }

    public final void Q6() {
        String strTrim = this.f69354h.getText().toString().trim();
        w5 w5Var = this.f69358o;
        w5Var.f69912b = strTrim;
        w5Var.f69913c = this.f69355i.getText().toString();
        if (w5Var.f69912b.equals("")) {
            tw4.e1.i(this, R.string.k6d, R.string.gi1);
            return;
        }
        if (w5Var.f69913c.equals("")) {
            tw4.e1.i(this, R.string.k67, R.string.gi1);
            return;
        }
        hideVKB();
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(w5Var.f69912b, w5Var.f69913c, this.f69360q, 0);
        rg0.j1.d().g(v0Var);
        this.f69356m = tw4.e1.P(this, getString(R.string.yv), getString(R.string.gic), true, true, new jh(this, v0Var));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bst;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f69352f = (MMFormInputView) findViewById(R.id.iod);
        TextView textView = (TextView) findViewById(R.id.ipf);
        String str = com.tencent.mm.sdk.platformtools.d9.f182035a;
        if (ga5.a.f236988a.a()) {
            this.f69352f.setHint(R.string.gh5);
            textView.setText(R.string.gho);
        } else {
            this.f69352f.setHint(R.string.gh6);
            textView.setText(R.string.ghp);
        }
        this.f69353g = (MMFormInputView) findViewById(R.id.ip_);
        MMClearEditText mMClearEditText = (MMClearEditText) this.f69352f.getContentEditText();
        this.f69354h = mMClearEditText;
        mMClearEditText.setFocusableInTouchMode(false);
        this.f69354h.setOnTouchListener(new uh(this));
        MMClearEditText mMClearEditText2 = (MMClearEditText) this.f69353g.getContentEditText();
        this.f69355i = mMClearEditText2;
        mMClearEditText2.setFocusableInTouchMode(false);
        this.f69355i.setOnTouchListener(new vh(this));
        a45.f fVarB = a45.f.b(this.f69355i);
        fVarB.f1004f = 0;
        fVarB.f1003e = 16;
        fVarB.d(null);
        Button button = (Button) findViewById(R.id.iol);
        this.f69362s = button;
        button.setEnabled(false);
        MMClearEditText mMClearEditText3 = this.f69354h;
        TextWatcher textWatcher = this.f69364u;
        mMClearEditText3.addTextChangedListener(textWatcher);
        this.f69355i.addTextChangedListener(textWatcher);
        this.f69355i.setOnEditorActionListener(new wh(this));
        this.f69355i.setOnKeyListener(new xh(this));
        this.f69354h.setOnFocusChangeListener(new yh(this));
        this.f69355i.setOnFocusChangeListener(new zh(this));
        View viewFindViewById = findViewById(R.id.iov);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/SimpleLoginUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/account/ui/SimpleLoginUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        setMMTitle(R.string.gik);
        setBackBtn(new fh(this));
        String stringExtra = getIntent().getStringExtra("auth_ticket");
        this.f69360q = stringExtra;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            MMClearEditText mMClearEditText4 = this.f69354h;
            String strC = w5.c();
            if (strC == null) {
                strC = "";
            }
            mMClearEditText4.setText(strC);
            MMClearEditText mMClearEditText5 = this.f69355i;
            String strD = w5.d();
            mMClearEditText5.setText(strD != null ? strD : "");
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new gh(this), 500L);
        }
        if (com.tencent.mm.sdk.platformtools.a0.f181955j) {
            ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
            com.tencent.mm.ui.nb.j(this, null);
        }
        this.f69362s.setOnClickListener(new hh(this));
        View viewB = j01.h.b(this, new ih(this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, is4.a.f(this, R.dimen.dj), 0, 0);
        layoutParams.gravity = 1;
        viewB.setLayoutParams(layoutParams);
        ((LinearLayout) findViewById(R.id.keyboard_change_input_panel)).addView(viewB);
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
                Q6();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tencent.mm.sdk.platformtools.a3.o()) {
            com.tencent.mm.sdk.platformtools.a3.w();
            XLogSetup.realSetupXlog();
        }
        setMMTitle(R.string.wp);
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        com.tencent.mm.ui.nb.e();
        initView();
        rg0.j1.d().a(701, this);
        rg0.j1.d().a(252, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.d().s(701, this);
        rg0.j1.d().s(252, this);
        hideVKB();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        boolean booleanExtra = getIntent().getBooleanExtra("key_auto_login_wizard_exit", false);
        if (!booleanExtra) {
            K6();
        }
        N6(1);
        if (booleanExtra) {
            L6(1);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f69360q = intent.getStringExtra("auth_ticket");
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f69360q = extras.getString("auth_ticket");
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69360q)) {
            return;
        }
        MMClearEditText mMClearEditText = this.f69354h;
        String strC = w5.c();
        if (strC == null) {
            strC = "";
        }
        mMClearEditText.setText(strC);
        MMClearEditText mMClearEditText2 = this.f69355i;
        String strD = w5.d();
        mMClearEditText2.setText(strD != null ? strD : "");
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new th(this), 500L);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        ProgressDialog progressDialog = this.f69356m;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f69356m = null;
        }
        super.onPause();
        this.f69365v.dead();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.f69365v.alive();
        super.onResume();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00a2  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r23, int r24, java.lang.String r25, com.tencent.mm.modelbase.n1 r26) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.SimpleLoginUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(nb3.d.class);
    }
}
