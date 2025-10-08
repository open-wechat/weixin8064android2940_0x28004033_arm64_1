package com.tencent.mm.plugin.facedetectaction.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.facedetect.model.k0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import d73.g;
import java.util.HashSet;
import lq2.c;
import mq4.i;
import mq4.p;
import mq4.r;
import qz1.d;
import rd5.t0;
import rg0.j1;
import sz1.c0;
import sz1.s;
import sz1.t;
import sz1.v;
import sz1.w;
import sz1.y;
import tw4.a;
import tw4.e1;
import w90.e;
import x90.u;

@a(3)
/* loaded from: classes10.dex */
public class FaceAgreementUI extends MMActivity implements u0 {

    /* renamed from: w */
    public static final /* synthetic */ int f94657w = 0;

    /* renamed from: f */
    public Button f94659f;

    /* renamed from: g */
    public LinearLayout f94660g;

    /* renamed from: h */
    public TextView f94661h;

    /* renamed from: i */
    public TextView f94662i;

    /* renamed from: q */
    public TextView f94667q;

    /* renamed from: r */
    public o3 f94668r;

    /* renamed from: e */
    public Dialog f94658e = null;

    /* renamed from: m */
    public String f94663m = "";

    /* renamed from: n */
    public String f94664n = "";

    /* renamed from: o */
    public String f94665o = "";

    /* renamed from: p */
    public String f94666p = "";

    /* renamed from: s */
    public boolean f94669s = false;

    /* renamed from: t */
    public boolean f94670t = false;

    /* renamed from: u */
    public boolean f94671u = false;

    /* renamed from: v */
    public boolean f94672v = false;

    public static void K6(FaceAgreementUI faceAgreementUI) {
        Dialog dialog;
        if (faceAgreementUI.isDestroyed() || faceAgreementUI.isFinishing() || (dialog = faceAgreementUI.f94658e) == null || !dialog.isShowing()) {
            return;
        }
        ((t0) t0.f344539d).B(new w(faceAgreementUI));
    }

    public final void L6() {
        c.h(k0.a(90024));
        Intent intent = new Intent();
        intent.putExtra("err_msg", "cancel");
        intent.putExtra("err_code", k0.a(90024));
        setResult(0, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        if (mq2.a.f()) {
            return -1;
        }
        return R.layout.a_z;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.FaceAgreementUI", "[onActivityResult] %s, isRestoreCreate :%s", Integer.valueOf(hashCode()), Boolean.valueOf(this.f94671u));
        if (intent != null && intent.getExtras() != null) {
            int i18 = intent.getExtras().getInt("err_code");
            m2.j("MicroMsg.FaceAgreementUI", "[onActivityResult] errCode :%s , errMsg: %s", Integer.valueOf(i18), intent.getExtras().getString("err_msg"));
        }
        setResult(i17, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m2.j("MicroMsg.FaceAgreementUI", "onBackPressed()", null);
        Intent intent = new Intent();
        c.h(k0.a(90024));
        intent.putExtra("err_code", k0.a(90024));
        intent.putExtra("err_msg", "cancel");
        setResult(0, intent);
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (mq2.a.f()) {
            setTheme(R.style.m2);
        }
        super.onCreate(bundle);
        ((g) ((r) n0.c(r.class))).ma(this, 11, 6);
        if (bundle != null) {
            boolean z16 = bundle.getBoolean("hasRestoredState", false);
            this.f94671u = z16;
            m2.j("MicroMsg.FaceAgreementUI", "[onCreate] get restore key: %s", Boolean.valueOf(z16));
        }
        this.f94672v = mq2.a.e();
        m2.j("MicroMsg.FaceAgreementUI", "[onCreate] %s , isRestoreCreate: %s, isOpenFaceRestoreSwitch: %s", Integer.valueOf(hashCode()), Boolean.valueOf(this.f94671u), Boolean.valueOf(this.f94672v));
        if (this.f94671u && this.f94672v) {
            m2.e("MicroMsg.FaceAgreementUI", "[onCreate] isRestoreCreate, return", null);
            return;
        }
        if (mq2.a.f()) {
            overridePendingTransition(0, 0);
            int intExtra = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            String stringExtra = getIntent().getStringExtra("package");
            String stringExtra2 = getIntent().getStringExtra("packageSign");
            String stringExtra3 = getIntent().getStringExtra("otherVerifyTitleFront");
            Intent intent = new Intent();
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, intExtra);
            intent.putExtra("package", stringExtra);
            intent.putExtra("package_sign", stringExtra2);
            intent.putExtra("other_verify_title_front", stringExtra3);
            ((p) n0.c(p.class)).startFaceCheckUseCase("faceCheckFrontUseCase", intent, new i() { // from class: sz1.r$$a
                /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
                @Override // mq4.i
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void onKindaBusinessCallback(android.content.Intent r21) throws java.lang.ClassNotFoundException {
                    /*
                        r20 = this;
                        r0 = r21
                        r1 = r20
                        com.tencent.mm.plugin.facedetectaction.ui.FaceAgreementUI r2 = r1.f359815a
                        r2.getClass()
                        java.lang.String r3 = "MicroMsg.FaceAgreementUI"
                        java.lang.String r4 = "onKindaBackResult"
                        r5 = 0
                        com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r5)
                        if (r0 != 0) goto L1e
                        java.lang.String r0 = "resultData == null"
                        com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r5)
                        r2.L6()
                        goto Led
                    L1e:
                        r4 = 90024(0x15fa8, float:1.2615E-40)
                        int r4 = com.tencent.mm.plugin.facedetect.model.k0.a(r4)
                        java.lang.String r6 = "error_code"
                        int r4 = r0.getIntExtra(r6, r4)
                        java.lang.String r6 = "error_msg"
                        java.lang.String r6 = r0.getStringExtra(r6)
                        java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
                        java.lang.Object[] r7 = new java.lang.Object[]{r6, r7}
                        java.lang.String r8 = "errorMsg\uff1a%s errorCode\uff1a%s"
                        com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r7)
                        boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
                        if (r7 == 0) goto L49
                        r2.L6()
                        goto Led
                    L49:
                        int r7 = r6.hashCode()
                        r8 = -1367724422(0xffffffffae7a2e7a, float:-5.68847E-11)
                        java.lang.String r9 = "fail"
                        r10 = 0
                        r11 = 1
                        if (r7 == r8) goto L72
                        r8 = 3548(0xddc, float:4.972E-42)
                        if (r7 == r8) goto L68
                        r8 = 3135262(0x2fd71e, float:4.393438E-39)
                        if (r7 == r8) goto L60
                        goto L7c
                    L60:
                        boolean r6 = r6.equals(r9)
                        if (r6 == 0) goto L7c
                        r6 = r11
                        goto L7d
                    L68:
                        java.lang.String r7 = "ok"
                        boolean r6 = r6.equals(r7)
                        if (r6 == 0) goto L7c
                        r6 = r10
                        goto L7d
                    L72:
                        java.lang.String r7 = "cancel"
                        boolean r6 = r6.equals(r7)
                        if (r6 == 0) goto L7c
                        r6 = 2
                        goto L7d
                    L7c:
                        r6 = -1
                    L7d:
                        if (r6 == 0) goto Lb5
                        if (r6 == r11) goto L85
                        r2.L6()
                        goto Led
                    L85:
                        android.content.Intent r0 = new android.content.Intent
                        r0.<init>()
                        java.lang.String r3 = "err_msg"
                        r0.putExtra(r3, r9)
                        java.lang.String r3 = "err_code"
                        r5 = 90114(0x16002, float:1.26277E-40)
                        if (r4 != r5) goto La5
                        r0.putExtra(r3, r5)
                        java.lang.String r3 = "click_other_verify_btn_front"
                        java.lang.String r4 = "yes"
                        r0.putExtra(r3, r4)
                        lq2.c.h(r5)
                        goto Lae
                    La5:
                        r4 = 90110(0x15ffe, float:1.26271E-40)
                        r0.putExtra(r3, r4)
                        lq2.c.h(r4)
                    Lae:
                        r2.setResult(r11, r0)
                        r2.finish()
                        goto Led
                    Lb5:
                        java.lang.String r4 = "go to face recognize"
                        com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r5)
                        com.tencent.mm.plugin.report.service.g0 r12 = com.tencent.mm.plugin.report.service.g0.INSTANCE
                        r13 = 917(0x395, double:4.53E-321)
                        r15 = 65
                        r17 = 1
                        r19 = 0
                        r12.idkeyStat(r13, r15, r17, r19)
                        android.content.Intent r3 = new android.content.Intent
                        java.lang.Class<com.tencent.mm.plugin.flash.permission.FaceFlashPermissionUI> r4 = com.tencent.mm.plugin.flash.permission.FaceFlashPermissionUI.class
                        r3.<init>(r2, r4)
                        android.content.Intent r4 = r2.getIntent()
                        android.os.Bundle r4 = r4.getExtras()
                        if (r4 == 0) goto Ldb
                        r3.putExtras(r4)
                    Ldb:
                        java.lang.String r4 = "need_show_protocal"
                        int r0 = r0.getIntExtra(r4, r10)
                        if (r0 != r11) goto Le4
                        goto Le5
                    Le4:
                        r10 = r11
                    Le5:
                        java.lang.String r0 = "needContract"
                        r3.putExtra(r0, r10)
                        r2.startActivityForResult(r3, r11)
                    Led:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: sz1.r$$a.onKindaBusinessCallback(android.content.Intent):void");
                }
            });
            return;
        }
        this.f94659f = (Button) findViewById(R.id.dmo);
        this.f94660g = (LinearLayout) findViewById(R.id.dml);
        this.f94661h = (TextView) findViewById(R.id.dmm);
        oj.o0(((TextView) findViewById(R.id.dmn)).getPaint(), 0.8f);
        this.f94659f.setEnabled(true);
        this.f94659f.setOnClickListener(new s(this));
        this.f94667q = (TextView) findViewById(R.id.dmk);
        String stringExtra4 = getIntent().getStringExtra("otherVerifyTitleFront");
        this.f94666p = stringExtra4;
        if (x8.K0(stringExtra4)) {
            this.f94667q.setVisibility(8);
        } else {
            this.f94667q.setVisibility(0);
            this.f94667q.setClickable(true);
            TextView textView = this.f94667q;
            u uVar = (u) n0.c(u.class);
            getContext();
            ((e) uVar).getClass();
            textView.setOnTouchListener(new w0());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f94666p);
            spannableStringBuilder.setSpan(new c0(this.f94666p, getContext().getResources().getColor(R.color.vo), getContext().getResources().getColor(R.color.BW_0_Alpha_0_2), true, new t(this)), 0, spannableStringBuilder.length(), 17);
            this.f94667q.setText(spannableStringBuilder);
            TextView textView2 = this.f94667q;
            textView2.setOnTouchListener(new y(this, spannableStringBuilder, textView2));
        }
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        getSupportActionBar().o();
        ((ImageView) findViewById(R.id.dmf)).setOnClickListener(new sz1.u(this));
        this.f94658e = e1.P(getContext(), "", getContext().getString(R.string.ggd), false, false, null);
        j1.d().a(1108, this);
        j1.d().g(new d(getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0), getIntent().getStringExtra("package"), getIntent().getStringExtra("packageSign")));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.FaceAgreementUI", "[onDestroy] %s", Integer.valueOf(hashCode()));
        super.onDestroy();
        if (this.f94670t) {
            g0.INSTANCE.idkeyStat(917L, 63L, 1L, false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        m2.j("MicroMsg.FaceAgreementUI", "[onRestoreInstanceState] %s", Integer.valueOf(hashCode()));
        this.f94671u = true;
        super.onRestoreInstanceState(bundle);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.FaceAgreementUI", "onResume()", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        m2.j("MicroMsg.FaceAgreementUI", "[onSaveInstanceState] %s", Integer.valueOf(hashCode()));
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            m2.j("MicroMsg.FaceAgreementUI", "[onSaveInstanceState] set restore key", null);
            bundle.putBoolean("hasRestoredState", true);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.FaceAgreementUI", "onSceneEnd()", null);
        j1.d().s(1108, this);
        c.c().f53417g = i17;
        ((t0) t0.f344539d).B(new v(this, i16, i17, n1Var, str));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(hq2.a.class);
    }
}
