package com.tencent.mm.plugin.facedetect.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.facedetect.model.FaceDetectReporter;
import com.tencent.mm.plugin.facedetect.model.k0;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectConfirmUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import jz1.p;
import lq2.c;
import mq2.e;
import nt0.w1;
import nz1.b;
import nz1.f;
import nz1.g;
import nz1.h;
import nz1.i;
import nz1.j;
import nz1.k;
import nz1.m;
import nz1.n;
import nz1.o;
import oq4.l;
import p55.d;
import rg0.j1;
import tw4.a;
import tw4.e1;
import wq4.c25;

@a(3)
@d(0)
/* loaded from: classes7.dex */
public class FaceDetectConfirmUI extends MMActivity implements u0 {
    public static final /* synthetic */ int T = 0;
    public int C;
    public ImageView D;
    public TextView E;
    public String F;
    public String G;
    public ViewGroup K;
    public c25 L;
    public String M;
    public TextView N;
    public ViewGroup P;
    public CheckBox Q;
    public TextView R;

    /* renamed from: e */
    public TextView f94515e;

    /* renamed from: f */
    public Button f94516f;

    /* renamed from: g */
    public CheckBox f94517g;

    /* renamed from: h */
    public TextView f94518h;

    /* renamed from: i */
    public r3 f94519i;

    /* renamed from: m */
    public TextView f94520m;

    /* renamed from: r */
    public float f94525r;

    /* renamed from: s */
    public String f94526s;

    /* renamed from: t */
    public String f94527t;

    /* renamed from: u */
    public String f94528u;

    /* renamed from: v */
    public int f94529v;

    /* renamed from: w */
    public int f94530w;

    /* renamed from: x */
    public int f94531x;

    /* renamed from: y */
    public String f94532y;

    /* renamed from: z */
    public String f94533z;

    /* renamed from: n */
    public c25 f94521n = null;

    /* renamed from: o */
    public String f94522o = null;

    /* renamed from: p */
    public String f94523p = null;

    /* renamed from: q */
    public String f94524q = null;
    public boolean A = true;
    public int B = 0;
    public String H = "";
    public float I = 0.0f;

    /* renamed from: J */
    public long f94514J = 0;
    public boolean S = false;

    public static void K6(FaceDetectConfirmUI faceDetectConfirmUI, String str) {
        faceDetectConfirmUI.getClass();
        if (x8.K0(str)) {
            m2.e("MicroMsg.FaceDetectConfirmUI", "jumpToWebView url is null", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("geta8key_username", w1.s());
        l.j(faceDetectConfirmUI, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final void L6() {
        Intent intent = new Intent();
        intent.putExtra("err_code", k0.a(90022));
        intent.putExtra("err_msg", "get confirm info error");
        intent.putExtra("verify_result", this.H);
        FaceDetectReporter.a().c(this.f94529v, false, 3, 2, 90022);
        c.f(90022);
        FaceDetectReporter.a().f94445p = System.currentTimeMillis();
        FaceDetectReporter.a().b(this.f94528u, this.f94529v);
        setResult(-1, intent);
        finish();
    }

    public final void M6() {
        Intent intent = new Intent();
        intent.putExtra("err_code", k0.a(90024));
        intent.putExtra("err_msg", "user cancel in confirm ui");
        FaceDetectReporter.a().c(this.f94529v, false, 3, 1, 90024);
        c.k("msgVerify", "user cancel in confirm ui");
        c.f(90024);
        FaceDetectReporter.a().f94445p = System.currentTimeMillis();
        FaceDetectReporter.a().b(this.f94528u, this.f94529v);
        setResult(0, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        r3 r3Var = this.f94519i;
        if (r3Var != null && r3Var.isShowing()) {
            this.f94519i.dismiss();
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aa1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.FaceDetectConfirmUI", "onActiviyResult reqeustCode: %d, resultCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        FaceDetectReporter.a().f94445p = System.currentTimeMillis();
        if (intent != null && intent.hasExtra("err_code")) {
            intent.putExtra("err_code", k0.a(intent.getIntExtra("err_code", -1)));
        }
        setResult(i17, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.S) {
            L6();
        } else {
            M6();
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c.b().f53403p = System.currentTimeMillis();
        hideActionbarLine();
        this.f94526s = getIntent().getStringExtra("appId");
        this.f94527t = getIntent().getStringExtra("request_verify_pre_info");
        this.f94528u = getIntent().getStringExtra("key_function_name");
        this.f94529v = getIntent().getIntExtra("key_business_type", -1);
        boolean z16 = false;
        this.f94530w = getIntent().getIntExtra("check_alive_type", 0);
        this.f94514J = System.currentTimeMillis();
        this.A = !getIntent().getBooleanExtra("face_flash_no_use_id_card", false);
        this.B = getIntent().getIntExtra("identify_type", 0);
        this.C = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        m2.j("MicroMsg.FaceDetectConfirmUI", "appId:%s jsonData:%s functionName:%s businessType:%s check_alive_type_request:%s isUseIdCard: %b identify_type: %s", this.f94526s, this.f94527t, this.f94528u, Integer.valueOf(this.f94529v), Integer.valueOf(this.f94530w), Boolean.valueOf(this.A), Integer.valueOf(this.B));
        this.K = (ViewGroup) findViewById(R.id.dmt);
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackBtn(new g(this));
        this.f94515e = (TextView) findViewById(R.id.dmu);
        this.f94516f = (Button) findViewById(R.id.ngn);
        this.D = (ImageView) findViewById(R.id.a3f);
        this.E = (TextView) findViewById(R.id.a3g);
        ((ViewGroup) findViewById(R.id.dmw)).setOnClickListener(new h(this));
        CheckBox checkBox = (CheckBox) findViewById(R.id.dmv);
        this.f94517g = checkBox;
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: nz1.a$$a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z17) {
                FaceDetectConfirmUI faceDetectConfirmUI = this.f315549a;
                boolean z18 = false;
                boolean z19 = faceDetectConfirmUI.P.getVisibility() == 8 || faceDetectConfirmUI.Q.isChecked();
                Button button = faceDetectConfirmUI.f94516f;
                if (z17 && z19) {
                    z18 = true;
                }
                button.setEnabled(z18);
            }
        });
        this.f94517g.setVisibility(8);
        TextView textView = (TextView) findViewById(R.id.dmx);
        this.f94518h = textView;
        textView.setOnClickListener(new i(this));
        this.f94520m = (TextView) findViewById(R.id.dms);
        this.N = (TextView) findViewById(R.id.pjj);
        this.P = (ViewGroup) findViewById(R.id.dn0);
        this.R = (TextView) findViewById(R.id.dn1);
        this.Q = (CheckBox) findViewById(R.id.dmz);
        this.P.setVisibility(8);
        this.Q.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: nz1.a$$b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z17) {
                FaceDetectConfirmUI faceDetectConfirmUI = this.f315550a;
                faceDetectConfirmUI.f94516f.setEnabled(z17 && faceDetectConfirmUI.f94517g.isChecked());
            }
        });
        this.P.setOnClickListener(new View.OnClickListener() { // from class: nz1.a$$c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i16 = FaceDetectConfirmUI.T;
                FaceDetectConfirmUI faceDetectConfirmUI = this.f315551d;
                faceDetectConfirmUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", faceDetectConfirmUI, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", faceDetectConfirmUI, array2);
                faceDetectConfirmUI.Q.setChecked(!r8.isChecked());
                ie0.a.h(faceDetectConfirmUI, "com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(faceDetectConfirmUI, "com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.f94516f.setOnClickListener(new j(this));
        if (this.B == 1 && this.C == 5) {
            z16 = true;
        }
        if (z16) {
            this.f94516f.setVisibility(8);
        }
        m2.j("MicroMsg.FaceDetectConfirmUI", "start get confirm info", null);
        this.f94519i = e1.P(getContext(), getString(R.string.yv), getString(R.string.zq), false, false, new k(this));
        p pVar = new p(this.f94526s, this.f94527t, this.f94530w, this.A, this.B);
        j1.d().a(1147, this);
        j1.d().g(pVar);
        mq2.d.f306243a.a(this);
        c.m(1);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SensorManager sensorManager;
        super.onDestroy();
        e eVar = mq2.d.f306243a;
        if (!eVar.f306246c || (sensorManager = eVar.f306244a) == null) {
            return;
        }
        eVar.f306246c = false;
        sensorManager.unregisterListener(eVar.f306245b);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        m2.j("MicroMsg.FaceDetectConfirmUI", "onRequestPermissionsResult", null);
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        if (i16 == 16) {
            if (iArr[0] == 0) {
                this.f94516f.performClick();
                return;
            } else {
                e1.B(this, getString(R.string.c7j), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new nz1.c(this), new nz1.d(this));
                return;
            }
        }
        if (i16 == 18 || i16 == 80) {
            if (iArr[0] == 0) {
                this.f94516f.performClick();
            } else {
                e1.B(this, getString(R.string.c7k), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new nz1.e(this), new f(this));
            }
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Resources.NotFoundException {
        String str2;
        m2.j("MicroMsg.FaceDetectConfirmUI", "scene: %d, errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(n1Var.getType()), Integer.valueOf(i16), Integer.valueOf(i17), str);
        c.k("confirmCode", Integer.valueOf(i16));
        c.k("confirmMsg", str);
        p pVar = (p) n1Var;
        String str3 = pVar.f284855n;
        this.f94523p = str3;
        this.H = pVar.f284863v;
        this.I = pVar.f284861t;
        m2.j("MicroMsg.FaceDetectConfirmUI", "mFeedbackUrl:%s", str3);
        if (i16 == 0 && i17 == 0) {
            this.f94521n = pVar.f284851g;
            this.f94522o = pVar.f284854m;
            this.f94524q = pVar.f284856o;
            this.f94525r = pVar.f284857p;
            this.f94531x = pVar.f284858q;
            this.f94532y = pVar.f284859r;
            this.f94533z = pVar.f284860s;
            this.F = pVar.f284852h;
            this.G = pVar.f284853i;
            this.M = pVar.f284865x;
            this.L = pVar.f284864w;
            n1Var.toString();
            if (x8.K0(this.f94522o)) {
                this.f94522o = getString(R.string.c6q);
            }
            r3 r3Var = this.f94519i;
            if (r3Var != null && r3Var.isShowing()) {
                this.f94519i.dismiss();
            }
            if (this.B == 1 && this.C == 5) {
                this.f94516f.performClick();
            } else {
                this.f94516f.setEnabled(true);
                this.f94515e.setText(this.f94522o);
                this.E.setText(String.format(getString(R.string.c6r), this.G));
                vu0.a.b().g(this.F, this.D);
                c25 c25Var = this.f94521n;
                if (c25Var != null) {
                    m2.j("MicroMsg.FaceDetectConfirmUI", "protocol info: %s", c25Var.f396101d);
                    String string = x8.K0(c25Var.f396101d) ? getString(R.string.c6p) : c25Var.f396101d;
                    String string2 = x8.K0(c25Var.f396103f) ? getString(R.string.c6o) : c25Var.f396103f;
                    Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(string + string2);
                    spannableNewSpannable.setSpan(new n(this), string.length(), string.length() + string2.length(), 33);
                    this.f94517g.setVisibility(0);
                    this.f94518h.setVisibility(0);
                    this.f94518h.setText(spannableNewSpannable);
                    this.f94518h.setMovementMethod(new o(this, c25Var));
                    int i18 = c25Var.f396104g;
                    if (i18 == 0) {
                        this.f94517g.setChecked(false);
                        this.f94516f.setEnabled(false);
                    } else if (i18 == 1) {
                        this.f94517g.setChecked(true);
                        this.f94516f.setEnabled(true);
                    }
                    this.f94520m.setText(getString(R.string.c6m));
                    this.f94520m.setOnClickListener(new b(this));
                    this.f94520m.setVisibility(0);
                }
                m2.j("MicroMsg.FaceDetectConfirmUI", "wechat header text: %s", this.M);
                if (!x8.K0(this.M)) {
                    this.N.setVisibility(0);
                    this.N.setText(this.M);
                }
                c25 c25Var2 = this.L;
                if (c25Var2 != null && (str2 = c25Var2.f396101d) != null) {
                    m2.j("MicroMsg.FaceDetectConfirmUI", "wechat promptInfo wording: %s, check status: %d", str2, Integer.valueOf(c25Var2.f396104g));
                    this.P.setVisibility(0);
                    int i19 = this.L.f396104g;
                    if (i19 == 0) {
                        this.Q.setChecked(false);
                        this.f94516f.setEnabled(false);
                    } else if (i19 == 1) {
                        this.Q.setChecked(true);
                        this.f94516f.setEnabled(true);
                    }
                    this.R.setText(this.L.f396101d);
                }
                this.K.setVisibility(8);
            }
        } else {
            if (x8.K0(str)) {
                str = getString(R.string.c79);
            }
            String str4 = pVar.f284862u;
            r3 r3Var2 = this.f94519i;
            if (r3Var2 != null && r3Var2.isShowing()) {
                this.f94519i.dismiss();
            }
            this.S = true;
            if (this.B == 1 && this.C == 5) {
                L6();
            } else {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.az);
                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.b0);
                TextView textView = (TextView) this.K.findViewById(R.id.dnt);
                TextView textView2 = (TextView) this.K.findViewById(R.id.dnq);
                ImageView imageView = (ImageView) this.K.findViewById(R.id.dnr);
                Button button = (Button) this.K.findViewById(R.id.dnm);
                TextView textView3 = (TextView) this.K.findViewById(R.id.dnl);
                ImageView imageView2 = (ImageView) this.K.findViewById(R.id.dnp);
                this.K.setVisibility(0);
                button.setText(R.string.x1);
                button.setOnClickListener(new nz1.l(this));
                imageView2.setImageResource(R.drawable.t6);
                imageView2.startAnimation(animationLoadAnimation);
                imageView.setImageDrawable(is4.a.i(getContext(), R.raw.icons_filled_error3));
                imageView.startAnimation(animationLoadAnimation2);
                textView.setText(str);
                if (!TextUtils.isEmpty(str4)) {
                    textView2.setText(str4);
                }
                textView3.setVisibility(TextUtils.isEmpty(this.f94523p) ? 4 : 0);
                textView3.setOnClickListener(new m(this, i17));
            }
        }
        j1.d().s(1147, this);
    }
}
