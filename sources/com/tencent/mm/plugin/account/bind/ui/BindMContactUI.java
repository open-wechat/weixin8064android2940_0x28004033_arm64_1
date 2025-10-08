package com.tencent.mm.plugin.account.bind.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.aa;
import com.tencent.mm.sdk.platformtools.g5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import cv0.b;
import java.util.HashMap;
import qz0.n1;
import qz0.o1;
import qz0.p1;
import qz0.q1;
import qz0.r1;
import qz0.s1;
import qz0.t1;
import rg0.j1;
import sz0.l1;
import sz0.m1;
import tw4.e1;

/* loaded from: classes7.dex */
public class BindMContactUI extends MMWizardActivity {

    /* renamed from: v */
    public static final /* synthetic */ int f68755v = 0;

    /* renamed from: f */
    public EditText f68756f;

    /* renamed from: g */
    public LinearLayout f68757g;

    /* renamed from: h */
    public TextView f68758h;

    /* renamed from: i */
    public TextView f68759i;

    /* renamed from: m */
    public TextView f68760m;

    /* renamed from: n */
    public String f68761n;

    /* renamed from: o */
    public m1 f68762o;

    /* renamed from: p */
    public String f68763p = null;

    /* renamed from: q */
    public String f68764q = null;

    /* renamed from: r */
    public String f68765r = null;

    /* renamed from: s */
    public boolean f68766s = false;

    /* renamed from: t */
    public boolean f68767t = true;

    /* renamed from: u */
    public int f68768u = 0;

    public final void Q6(String str) {
        m2.j("MicroMsg.BindMContactUI", "sendSmsToSelf %s", str);
        if (this.f68762o == null) {
            l1 l1Var = l1.BINDMOBILE;
            if (this.f68768u == 3) {
                l1Var = l1.CHANGEMOBILE;
            }
            this.f68762o = new m1(l1Var, this, new t1(this, str));
        }
        this.f68762o.d(str);
    }

    public final void R6() {
        int i16 = this.f68768u;
        if (i16 == 0 || i16 == 3) {
            e1.n(this, i16 == 3 ? R.string.aga : R.string.ag_, i16 == 3 ? R.string.agc : R.string.agb, new n1(this), null);
        } else {
            ((HashMap) MMWizardActivity.f185346e).clear();
            N6(1);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.kb;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f68766s = getIntent().getBooleanExtra("KEnterFromBanner", false);
        int intExtra = getIntent().getIntExtra("bind_scene", 0);
        this.f68768u = intExtra;
        m2.j("MicroMsg.BindMContactUI", "bindScene:%d", Integer.valueOf(intExtra));
        this.f68767t = getIntent().getBooleanExtra("back_to_status", true);
        this.f68756f = (EditText) findViewById(R.id.ai6);
        this.f68757g = (LinearLayout) findViewById(R.id.cjz);
        this.f68759i = (TextView) findViewById(R.id.ck1);
        this.f68760m = (TextView) findViewById(R.id.cjw);
        this.f68758h = (TextView) findViewById(R.id.mo5);
        if (this.f68768u == 3) {
            String str = (String) j1.u().d().l(6, null);
            if (!x8.K0(str)) {
                if (str.startsWith("+")) {
                    String strC = g5.c(str);
                    if (!x8.K0(strC)) {
                        str.substring(strC.length() + 1);
                    }
                }
                this.f68758h.setText(getString(R.string.afz));
            }
        }
        String stringExtra = getIntent().getStringExtra("bind_hint_text");
        if (!x8.K0(stringExtra)) {
            this.f68758h.setText(stringExtra);
        }
        if (aa.b()) {
            this.f68764q = "1";
            this.f68763p = b.b("1");
        }
        if (!x8.K0(this.f68763p)) {
            this.f68759i.setText(this.f68763p);
        }
        if (x8.K0(this.f68764q)) {
            String string = getString(R.string.blj);
            this.f68764q = string;
            if (string.startsWith("+")) {
                this.f68764q = this.f68764q.substring(1);
            }
        }
        this.f68760m.setText("+" + this.f68764q);
        String str2 = this.f68765r;
        if (str2 == null || str2.equals("")) {
            j1.e().g(new o1(this));
        } else {
            this.f68756f.setText(this.f68765r);
            this.f68756f.setSelection(this.f68765r.length());
        }
        addTextOptionMenu(0, getString(R.string.ww), new p1(this));
        this.f68756f.requestFocus();
        setBackBtn(new q1(this));
        this.f68757g.setOnClickListener(new r1(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        Bundle bundleExtra;
        Bundle bundleExtra2;
        Bundle bundleExtra3;
        super.onActivityResult(i16, i17, intent);
        if (i17 == 100) {
            String stringExtra = intent.getStringExtra("country_name");
            boolean z16 = x8.f182599a;
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.f68763p = stringExtra;
            String stringExtra2 = intent.getStringExtra("couttry_code");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            this.f68764q = stringExtra2;
            if (!this.f68763p.equals("")) {
                this.f68759i.setText(this.f68763p);
            }
            if (!this.f68764q.equals("")) {
                this.f68760m.setText("+" + this.f68764q);
            }
        }
        switch (i16) {
            case 30765:
                if (intent != null && (bundleExtra = intent.getBundleExtra("result_data")) != null && bundleExtra.getString("go_next", "").equals("birthdayComfirmOK")) {
                    Q6(this.f68761n);
                    break;
                }
                break;
            case 30766:
                if (intent != null && (bundleExtra2 = intent.getBundleExtra("result_data")) != null && bundleExtra2.getString("go_next", "").equals("agree_privacy")) {
                    x3.i(new s1(this), 100L);
                    break;
                }
                break;
            case 30767:
                if (intent != null && (bundleExtra3 = intent.getBundleExtra("result_data")) != null && bundleExtra3.getString("go_next", "").equals("agree_privacy")) {
                    Q6(this.f68761n);
                    break;
                }
                break;
        }
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.ah1);
        String stringExtra = getIntent().getStringExtra("country_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f68763p = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("couttry_code");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f68764q = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("bindmcontact_shortmobile");
        this.f68765r = stringExtra3 != null ? stringExtra3 : "";
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m1 m1Var = this.f68762o;
        if (m1Var != null) {
            m1Var.b();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        R6();
        return true;
    }
}
