package com.tencent.mm.plugin.account.bind.ui;

import android.content.Intent;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelsimple.BindWordingContent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import cv0.a;
import cv0.b;
import qz0.l2;
import qz0.n2;
import qz0.o2;
import qz0.p2;
import sz0.m1;

/* loaded from: classes7.dex */
public class BindMobileUI extends MMWizardActivity {
    public static final /* synthetic */ int C = 0;
    public int A;
    public boolean B;

    /* renamed from: f, reason: collision with root package name */
    public EditText f68800f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f68801g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f68802h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f68803i;

    /* renamed from: m, reason: collision with root package name */
    public String f68804m;

    /* renamed from: n, reason: collision with root package name */
    public m1 f68805n;

    /* renamed from: o, reason: collision with root package name */
    public String f68806o = null;

    /* renamed from: p, reason: collision with root package name */
    public String f68807p = null;

    /* renamed from: q, reason: collision with root package name */
    public String f68808q = null;

    /* renamed from: r, reason: collision with root package name */
    public TextView f68809r;

    /* renamed from: s, reason: collision with root package name */
    public Button f68810s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f68811t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f68812u;

    /* renamed from: v, reason: collision with root package name */
    public CheckBox f68813v;

    /* renamed from: w, reason: collision with root package name */
    public CheckBox f68814w;

    /* renamed from: x, reason: collision with root package name */
    public LinearLayout f68815x;

    /* renamed from: y, reason: collision with root package name */
    public ImageView f68816y;

    /* renamed from: z, reason: collision with root package name */
    public BindWordingContent f68817z;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44298k6;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        a aVarA;
        this.f68800f = (EditText) findViewById(R.id.ai6);
        this.f68801g = (LinearLayout) findViewById(R.id.cjz);
        this.f68802h = (TextView) findViewById(R.id.f40590ck1);
        this.f68803i = (TextView) findViewById(R.id.cjw);
        this.f68809r = (TextView) findViewById(R.id.ai_);
        this.f68810s = (Button) findViewById(R.id.ahu);
        this.f68811t = (TextView) findViewById(R.id.ai7);
        this.f68809r.setText(getString(R.string.agt));
        this.f68812u = (TextView) findViewById(R.id.ahv);
        this.f68815x = (LinearLayout) findViewById(R.id.ai9);
        this.f68814w = (CheckBox) findViewById(R.id.f40100ai4);
        this.f68813v = (CheckBox) findViewById(R.id.f40099ai3);
        this.f68816y = (ImageView) findViewById(R.id.f40101ai5);
        BindWordingContent bindWordingContent = this.f68817z;
        if (bindWordingContent != null) {
            String str = bindWordingContent.f67135d;
            if (str != null && str.length() > 0) {
                this.f68809r.setText(this.f68817z.f67135d);
            }
            String str2 = this.f68817z.f67136e;
            if (str2 != null && str2.length() > 0) {
                this.f68812u.setText(this.f68817z.f67136e);
            }
            int iIntValue = this.f68817z.f67137f.intValue();
            if (iIntValue == 0) {
                this.f68816y.setImageResource(R.drawable.bgh);
            } else if (iIntValue == 1) {
                this.f68816y.setImageResource(R.drawable.bgk);
            } else if (iIntValue == 2) {
                this.f68816y.setImageResource(R.drawable.bgi);
            }
        }
        int i16 = this.A;
        if (i16 == 0) {
            this.f68815x.setVisibility(0);
            this.f68814w.setVisibility(0);
            this.f68812u.setVisibility(8);
        } else if (i16 == 1) {
            this.f68815x.setVisibility(8);
            this.f68814w.setVisibility(8);
            this.f68812u.setVisibility(0);
        }
        if (x8.K0(this.f68806o) && x8.K0(this.f68807p)) {
            String simCountryIso = ((TelephonyManager) getSystemService("phone")).getSimCountryIso();
            if (x8.K0(simCountryIso) || (aVarA = b.a(simCountryIso)) == null) {
                m2.e("MicroMsg.BindMContactUI", "getDefaultCountryInfo error", null);
            } else {
                this.f68806o = aVarA.f206380c;
                this.f68807p = aVarA.f206379b;
            }
        }
        String str3 = this.f68806o;
        if (str3 != null && !str3.equals("")) {
            this.f68802h.setText(this.f68806o);
        }
        String str4 = this.f68807p;
        if (str4 != null && !str4.equals("")) {
            this.f68803i.setText("+" + this.f68807p);
        }
        String str5 = this.f68808q;
        if (str5 != null && !str5.equals("")) {
            this.f68800f.setText(this.f68808q);
        }
        this.f68810s.setOnClickListener(new l2(this));
        this.f68811t.setOnClickListener(new qz0.m2(this));
        if (this.B) {
            setMMTitle(R.string.afu);
            this.f68816y.setVisibility(8);
            this.f68809r.setText(R.string.agd);
            this.f68815x.setVisibility(8);
            this.f68814w.setVisibility(8);
            this.f68814w.setChecked(false);
            this.f68813v.setVisibility(0);
            this.f68813v.setChecked(false);
            this.f68812u.setVisibility(8);
            this.f68812u.setText(getString(R.string.afw));
            this.f68811t.setVisibility(8);
            this.f68810s.setText(R.string.afu);
            setBackBtn(new n2(this));
        }
        this.f68801g.setOnClickListener(new o2(this));
        this.f68801g.setOnClickListener(new p2(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 != 100) {
            return;
        }
        String stringExtra = intent.getStringExtra("country_name");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f68806o = stringExtra;
        String stringExtra2 = intent.getStringExtra("couttry_code");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f68807p = stringExtra2;
        if (!this.f68806o.equals("")) {
            this.f68802h.setText(this.f68806o);
        }
        if (this.f68807p.equals("")) {
            return;
        }
        this.f68803i.setText("+" + this.f68807p);
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.agx);
        String stringExtra = getIntent().getStringExtra("country_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f68806o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("couttry_code");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f68807p = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("bindmcontact_shortmobile");
        this.f68808q = stringExtra3 != null ? stringExtra3 : "";
        this.f68817z = (BindWordingContent) getIntent().getParcelableExtra("kstyle_bind_wording");
        this.A = getIntent().getIntExtra("kstyle_bind_recommend_show", 0);
        this.B = getIntent().getBooleanExtra("is_bind_for_chatroom_upgrade", false);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m1 m1Var = this.f68805n;
        if (m1Var != null) {
            m1Var.b();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        N6(1);
        return true;
    }
}
