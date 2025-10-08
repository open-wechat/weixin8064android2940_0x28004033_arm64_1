package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMFormInputView;
import com.tencent.mm.ui.base.MMFormVerifyCodeInputView;

/* loaded from: classes13.dex */
public class MobileVerifyUI extends MMActivity {
    public static final /* synthetic */ int C = 0;
    public String A;
    public int B;

    /* renamed from: e */
    public MMFormVerifyCodeInputView f69219e;

    /* renamed from: f */
    public EditText f69220f;

    /* renamed from: h */
    public Button f69222h;

    /* renamed from: i */
    public String f69223i;

    /* renamed from: m */
    public String f69224m;

    /* renamed from: n */
    public Boolean f69225n;

    /* renamed from: o */
    public String f69226o;

    /* renamed from: p */
    public int f69227p;

    /* renamed from: t */
    public String f69231t;

    /* renamed from: u */
    public int f69232u;

    /* renamed from: v */
    public jd f69233v;

    /* renamed from: w */
    public yy0.f f69234w;

    /* renamed from: x */
    public String f69235x;

    /* renamed from: y */
    public int f69236y;

    /* renamed from: z */
    public String f69237z;

    /* renamed from: g */
    public ProgressDialog f69221g = null;

    /* renamed from: q */
    public boolean f69228q = false;

    /* renamed from: r */
    public String f69229r = "zh-TW";

    /* renamed from: s */
    public final int f69230s = -1;

    public final void K6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileVerifyUI", "chooseVoicePhoneLanguage() called", null);
        Intent intent = new Intent();
        j15.c cVar = new j15.c();
        cVar.f276078a.f276079a = getContext();
        cVar.d(intent);
        cVar.e(true);
        cVar.a("com.tencent.mm.plugin.account.ui.VoicePhoneLanguageTipsUI");
        cVar.b(VoiceCodeHalfScreenDialogFragment.class);
        cVar.h(new ad(this));
    }

    public final void L6() {
        hideVKB();
        if (this.f69220f.getText().toString().trim().equals("")) {
            tw4.e1.i(this, R.string.ahp, R.string.yv);
        } else {
            this.f69233v.a(id.GoNext);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean M6(int r8, int r9, java.lang.String r10) {
        /*
            r7 = this;
            tl.a r0 = tl.a.b(r10)
            r1 = 1
            if (r0 == 0) goto Lc
            r8 = 0
            r0.c(r7, r8, r8)
            return r1
        Lc:
            r0 = 4
            if (r8 != r0) goto L30
            r0 = -75
            if (r9 == r0) goto L2c
            r0 = -1
            if (r9 == r0) goto L17
            goto L30
        L17:
            com.tencent.mm.modelbase.s1 r8 = rg0.j1.d()
            int r8 = r8.o()
            r9 = 5
            if (r8 != r9) goto L2c
            r8 = 2131772446(0x7f10441e, float:1.9176252E38)
            r9 = 2131772445(0x7f10441d, float:1.917625E38)
            tw4.e1.i(r7, r8, r9)
            return r1
        L2c:
            yy0.i1.d(r7)
            return r1
        L30:
            r0 = -2023(0xfffffffffffff819, float:NaN)
            r2 = 0
            if (r9 == r0) goto L99
            r0 = -100
            if (r9 == r0) goto L99
            r0 = -43
            if (r9 == r0) goto L8d
            r0 = -41
            if (r9 == r0) goto L82
            r0 = -36
            if (r9 == r0) goto L77
            switch(r9) {
                case -34: goto L6c;
                case -33: goto L5d;
                case -32: goto L4b;
                default: goto L48;
            }
        L48:
            r0 = r2
            goto Ld5
        L4b:
            r0 = 2131757257(0x7f1008c9, float:1.9145445E38)
            java.lang.String r0 = r7.getString(r0)
            com.tencent.mm.plugin.account.ui.vc r3 = new com.tencent.mm.plugin.account.ui.vc
            r3.<init>(r7)
            java.lang.String r4 = ""
            tw4.e1.s(r7, r0, r4, r3)
            goto L97
        L5d:
            com.tencent.mm.plugin.account.ui.wc r0 = new com.tencent.mm.plugin.account.ui.wc
            r0.<init>(r7)
            r3 = 2131757255(0x7f1008c7, float:1.914544E38)
            r4 = 2131757262(0x7f1008ce, float:1.9145455E38)
            tw4.e1.m(r7, r3, r4, r0)
            goto L97
        L6c:
            r0 = 2131757203(0x7f100893, float:1.9145335E38)
            android.widget.Toast r0 = co.a.makeText(r7, r0, r2)
            r0.show()
            goto L97
        L77:
            r0 = 2131757205(0x7f100895, float:1.914534E38)
            android.widget.Toast r0 = co.a.makeText(r7, r0, r2)
            r0.show()
            goto L97
        L82:
            r0 = 2131757202(0x7f100892, float:1.9145333E38)
            android.widget.Toast r0 = co.a.makeText(r7, r0, r2)
            r0.show()
            goto L97
        L8d:
            r0 = 2131757200(0x7f100890, float:1.914533E38)
            android.widget.Toast r0 = co.a.makeText(r7, r0, r2)
            r0.show()
        L97:
            r0 = r1
            goto Ld5
        L99:
            rg0.m.o()
            androidx.appcompat.app.AppCompatActivity r0 = r7.getContext()
            rg0.j1.b()
            java.lang.String r3 = rg0.m.f345540w
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto Lb7
            androidx.appcompat.app.AppCompatActivity r3 = r7.getContext()
            r4 = 2131771201(0x7f103f41, float:1.9173726E38)
            java.lang.String r3 = is4.a.r(r3, r4)
            goto Lbc
        Lb7:
            rg0.j1.b()
            java.lang.String r3 = rg0.m.f345540w
        Lbc:
            androidx.appcompat.app.AppCompatActivity r4 = r7.getContext()
            r5 = 2131756318(0x7f10051e, float:1.914354E38)
            java.lang.String r4 = r4.getString(r5)
            com.tencent.mm.plugin.account.ui.xc r5 = new com.tencent.mm.plugin.account.ui.xc
            r5.<init>(r7)
            com.tencent.mm.plugin.account.ui.yc r6 = new com.tencent.mm.plugin.account.ui.yc
            r6.<init>(r7)
            tw4.e1.L(r0, r3, r4, r5, r6)
            goto L97
        Ld5:
            if (r0 == 0) goto Ld8
            return r1
        Ld8:
            yy0.r1 r0 = new yy0.r1
            r0.<init>(r8, r9, r10)
            yy0.f r8 = r7.f69234w
            boolean r8 = r8.c(r7, r0)
            if (r8 == 0) goto Le6
            return r1
        Le6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.MobileVerifyUI.M6(int, int, java.lang.String):boolean");
    }

    public void N6(boolean z16) throws ClassNotFoundException {
        Intent intent = new Intent(this, (Class<?>) RegByMobileSetPwdUI.class);
        intent.putExtra("kintent_hint", getString(R.string.itc));
        intent.putExtra("kintent_cancelable", z16);
        startActivityForResult(intent, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c2c;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        setMMTitle("");
        MMFormVerifyCodeInputView mMFormVerifyCodeInputView = (MMFormVerifyCodeInputView) findViewById(R.id.n16);
        this.f69219e = mMFormVerifyCodeInputView;
        mMFormVerifyCodeInputView.setInputType(3);
        this.f69219e.setSendSmsBtnClickListener(new bd(this));
        this.f69220f = this.f69219e.getContentEditText();
        this.f69223i = com.tencent.mm.sdk.platformtools.g5.h(this.f69223i);
        this.f69222h = (Button) findViewById(R.id.sng);
        getResources().getStringArray(R.array.ad);
        MMFormInputView mMFormInputView = (MMFormInputView) findViewById(R.id.jn9);
        EditText contentEditText = mMFormInputView.getContentEditText();
        contentEditText.setTextColor(getResources().getColor(R.color.tk));
        contentEditText.setEnabled(false);
        contentEditText.setFocusable(false);
        mMFormInputView.setFocusable(false);
        mMFormInputView.setText(this.f69223i);
        InputFilter[] inputFilterArr = {new cd(this)};
        if (!this.f69228q) {
            this.f69219e.a();
        }
        this.f69222h.setOnClickListener(new dd(this));
        this.f69222h.setEnabled(false);
        this.f69220f.setFilters(inputFilterArr);
        EditText editText = this.f69220f;
        editText.addTextChangedListener(new y45.h1(editText, null, 12));
        this.f69220f.addTextChangedListener(new ed(this));
        Button button = (Button) findViewById(R.id.suu);
        button.setOnClickListener(new fd(this));
        button.setVisibility(cv0.c.b(this.f69223i) && !this.f69228q ? 0 : 8);
        setBackBtn(new gd(this));
        this.f69220f.setOnEditorActionListener(new hd(this));
        this.f69220f.setOnKeyListener(new uc(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 30844) {
            this.f69233v.a(id.GoPostCheck);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        this.f69227p = getIntent().getIntExtra("key_reg_style", 1);
        this.f69232u = getIntent().getIntExtra("mobile_verify_purpose", 0);
        this.f69235x = getIntent().getStringExtra("MicroMsg.MobileVerifyUIIntent_sms_code");
        this.f69224m = getIntent().getStringExtra("kintent_password");
        this.f69226o = getIntent().getStringExtra("kintent_nickname");
        this.f69225n = Boolean.valueOf(getIntent().getBooleanExtra("kintent_hasavatar", false));
        getIntent().getBooleanExtra("from_deep_link", false);
        this.f69237z = getIntent().getStringExtra("regsession_id");
        this.A = getIntent().getStringExtra("reg_3d_app_ticket");
        this.B = getIntent().getIntExtra("reg_3d_app_type", 0);
        int i16 = this.f69232u;
        if (i16 == 2) {
            this.f69233v = new tc();
            String str = this.f69224m;
            if (str == null || str.length() < 8) {
                this.f69236y = 4;
            } else {
                this.f69236y = 1;
            }
        } else {
            if (i16 != 3 && i16 != 5) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MobileVerifyUI", "wrong purpose %s", Integer.valueOf(i16));
                finish();
                return;
            }
            this.f69233v = new dc(i16);
        }
        getIntent().getIntExtra("mobileverify_countdownsec", 60);
        this.f69228q = getIntent().getBooleanExtra("mobileverify_useDialCode", false);
        this.f69223i = getIntent().getExtras().getString("bindmcontact_mobile");
        this.f69231t = l01.a.a();
        initView();
        this.f69233v.b(this);
        if (this.f69228q) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            zc zcVar = new zc(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(zcVar, 500L, false);
        } else {
            String str2 = this.f69235x;
            if (str2 != null) {
                this.f69220f.setText(str2);
                L6();
            } else if (this.f69232u == 5) {
                this.f69233v.a(id.DoSend);
            }
        }
        this.f69234w = new yy0.f();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        yy0.f fVar = this.f69234w;
        if (fVar != null) {
            fVar.a();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        l01.a.e(this.f69231t);
        if (this.f69233v.a(id.GoBack)) {
            return true;
        }
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        String stringExtra;
        super.onNewIntent(intent);
        if (intent == null || (stringExtra = intent.getStringExtra("nofification_type")) == null || !stringExtra.equals("no_reg_notification")) {
            return;
        }
        this.f69219e.a();
        this.f69233v.a(id.DoSend);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f69233v.stop();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f69233v.start();
    }
}
