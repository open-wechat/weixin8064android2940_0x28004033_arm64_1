package com.tencent.mm.plugin.account.bind.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import cv0.c;
import java.util.Map;
import qz0.u1;
import qz0.v1;
import qz0.w1;
import qz0.x1;
import rg0.j1;
import sz0.m1;
import ur.d;

/* loaded from: classes7.dex */
public class BindMContactVerifyUI extends MMWizardActivity {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f68769s = 0;

    /* renamed from: f, reason: collision with root package name */
    public EditText f68770f;

    /* renamed from: g, reason: collision with root package name */
    public String f68771g;

    /* renamed from: h, reason: collision with root package name */
    public Button f68772h;

    /* renamed from: i, reason: collision with root package name */
    public String f68773i;

    /* renamed from: o, reason: collision with root package name */
    public SharedPreferences f68776o;

    /* renamed from: q, reason: collision with root package name */
    public m1 f68778q;

    /* renamed from: r, reason: collision with root package name */
    public String f68779r;

    /* renamed from: m, reason: collision with root package name */
    public boolean f68774m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f68775n = true;

    /* renamed from: p, reason: collision with root package name */
    public int f68777p = 0;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44306ke;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f68771g = (String) j1.u().d().l(4097, null);
        this.f68770f = (EditText) findViewById(R.id.aid);
        this.f68774m = getIntent().getBooleanExtra("KEnterFromBanner", false);
        this.f68777p = getIntent().getIntExtra("bind_scene", 0);
        this.f68773i = getIntent().getStringExtra("policy_ticket");
        this.f68775n = getIntent().getBooleanExtra("back_to_status", true);
        Button button = (Button) findViewById(R.id.aia);
        String str = this.f68771g;
        if (str == null || str.equals("")) {
            this.f68771g = (String) j1.u().d().l(6, null);
        }
        if (x8.K0(this.f68771g)) {
            this.f68771g = getIntent().getStringExtra("bindmcontact_mobile");
        }
        m2.j("MicroMsg.BindMContactVerifyUI", "mobile %s", this.f68771g);
        this.f68770f.setFilters(new InputFilter[]{new u1(this)});
        this.f68772h = (Button) findViewById(R.id.aif);
        ((TextView) findViewById(R.id.aib)).setVisibility(8);
        button.setOnClickListener(new v1(this));
        setBackBtn(new w1(this));
        this.f68772h.setVisibility(c.b(this.f68771g) ? 0 : 8);
        this.f68772h.setOnClickListener(new x1(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        Map map;
        super.onActivityResult(i16, i17, intent);
        if (i16 != 100 || intent == null || (map = (Map) intent.getBundleExtra("result_data").getSerializable("next_params")) == null) {
            return;
        }
        String str = (String) map.get("next_step");
        if ("end_bind_mobile".equalsIgnoreCase(str)) {
            BindMobilePolicyUI.X6();
            Intent intent2 = new Intent();
            intent2.addFlags(67108864);
            ((d) ((vr.v1) n0.c(vr.v1.class))).f375172d.r(intent2, this);
            return;
        }
        if ("bind_mobile_take_over".equalsIgnoreCase(str)) {
            m2.j("MicroMsg.BindMContactVerifyUI", "bind_mobile_take_over", null);
            this.f68778q.e(this.f68771g, this.f68770f.getText().toString().trim(), 25, this.f68779r);
        }
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.f46705ah4);
        this.f68776o = getSharedPreferences(getPackageName() + "_preferences", 0);
        nt0.w1.q();
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m1 m1Var = this.f68778q;
        if (m1Var != null) {
            m1Var.b();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        N6(1);
        return true;
    }
}
