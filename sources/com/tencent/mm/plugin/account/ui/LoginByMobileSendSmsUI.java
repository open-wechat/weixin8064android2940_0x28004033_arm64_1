package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.applet.SecurityImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes13.dex */
public class LoginByMobileSendSmsUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int E = 0;
    public TextView A;
    public com.tencent.mm.sdk.platformtools.e4 B;

    /* renamed from: i, reason: collision with root package name */
    public boolean f69052i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f69053m;

    /* renamed from: n, reason: collision with root package name */
    public String f69054n;

    /* renamed from: o, reason: collision with root package name */
    public String f69055o;

    /* renamed from: p, reason: collision with root package name */
    public String f69056p;

    /* renamed from: s, reason: collision with root package name */
    public String f69059s;

    /* renamed from: t, reason: collision with root package name */
    public String f69060t;

    /* renamed from: v, reason: collision with root package name */
    public ProgressDialog f69062v;

    /* renamed from: w, reason: collision with root package name */
    public int f69063w;

    /* renamed from: x, reason: collision with root package name */
    public Button f69064x;

    /* renamed from: y, reason: collision with root package name */
    public Button f69065y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f69066z;

    /* renamed from: e, reason: collision with root package name */
    public String f69048e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f69049f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f69050g = "";

    /* renamed from: h, reason: collision with root package name */
    public final w5 f69051h = new w5();

    /* renamed from: q, reason: collision with root package name */
    public SecurityImage f69057q = null;

    /* renamed from: r, reason: collision with root package name */
    public final String f69058r = "";

    /* renamed from: u, reason: collision with root package name */
    public final String f69061u = "";
    public boolean C = false;
    public int D = 15;

    public final com.tencent.mm.pluginsdk.ui.span.d0 K6(String str) {
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(str);
        int iIndexOf = str.indexOf(32) + 1;
        d0Var.b(new AbsoluteSizeSpan(getResources().getDimensionPixelSize(R.dimen.f36667h4)), iIndexOf, str.length(), 33);
        d0Var.b(new ForegroundColorSpan(getResources().getColor(R.color.f36036su)), iIndexOf, str.length(), 33);
        return d0Var;
    }

    public final void L6() {
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.B;
        if (e4Var != null) {
            e4Var.d();
        }
        this.f69065y.setText(R.string.hwk);
        this.f69065y.setEnabled(true);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c2b;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        ((TextView) findViewById(R.id.f43097mm3)).setText(getString(R.string.hwq, this.f69048e));
        TextView textView = (TextView) findViewById(R.id.f43094mm0);
        this.f69066z = textView;
        textView.setText(K6(getString(R.string.hwp, this.f69049f)));
        TextView textView2 = (TextView) findViewById(R.id.f43098mm4);
        this.A = textView2;
        textView2.setText(K6(getString(R.string.hws, this.f69050g)));
        this.f69064x = (Button) findViewById(R.id.mlz);
        this.f69065y = (Button) findViewById(R.id.kao);
        setMMTitle(R.string.hwr);
        setBackBtn(new z2(this));
        this.f69051h.f69912b = this.f69048e;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        String str;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 31685) {
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("result_data") : null;
            Map map = bundleExtra != null ? (Map) bundleExtra.getSerializable("next_params") : null;
            if (map == null || (str = (String) map.get("next_step")) == null || !str.equals("continue_with_password")) {
                return;
            }
            String str2 = (String) map.get("spam_ctx");
            Intent intent2 = new Intent(this, (Class<?>) MMLoginVerifyPwdUI.class);
            intent2.putExtra("binded_mobile", this.f69048e);
            intent2.putExtra("extspam_ctx_string", str2);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginByMobileSendSmsUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/account/ui/LoginByMobileSendSmsUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("from_mobile");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f69048e = stringExtra;
        this.f69053m = getIntent().getBooleanExtra("from_switch_account", false);
        this.f69054n = nt0.l8.f314322c.a("login_weixin_username", "");
        this.f69055o = getIntent().getStringExtra("last_login_auth_target_username");
        this.f69056p = getIntent().getStringExtra("last_login_user_showname");
        initView();
        qu0.g gVar = new qu0.g(this.f69048e, 16, "", 0, "", 1);
        rg0.j1.d().g(gVar);
        this.f69062v = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.f46576zq), true, true, new c3(this, gVar));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        tw4.e1.t(this, getString(R.string.hwm), "", new y2(this), null);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        rg0.j1.d().a(145, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x039f  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r17, int r18, java.lang.String r19, com.tencent.mm.modelbase.n1 r20) {
        /*
            Method dump skipped, instructions count: 1330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.LoginByMobileSendSmsUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        L6();
        rg0.j1.d().s(145, this);
    }
}
