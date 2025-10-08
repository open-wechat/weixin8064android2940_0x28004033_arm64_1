package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes7.dex */
public class RegByMobileVoiceVerifyUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public String f69312e;

    /* renamed from: f, reason: collision with root package name */
    public String f69313f;

    /* renamed from: g, reason: collision with root package name */
    public String f69314g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f69315h;

    /* renamed from: i, reason: collision with root package name */
    public qu0.g f69316i;

    /* renamed from: m, reason: collision with root package name */
    public rz0.d1 f69317m;

    /* renamed from: n, reason: collision with root package name */
    public int f69318n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f69319o;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44308kg;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        String str;
        setMMTitle(R.string.ahy);
        setBackBtn(new lf(this));
        this.f69315h = (TextView) findViewById(R.id.hsx);
        Button button = (Button) findViewById(R.id.aig);
        String str2 = this.f69312e;
        t2[] t2VarArrM6 = RegByMobileVoiceVerifySelectUI.M6();
        String strA = cv0.c.a(str2);
        int length = t2VarArrM6.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                str = "English";
                break;
            }
            t2 t2Var = t2VarArrM6[i16];
            if (t2Var.f69829c.equalsIgnoreCase(strA)) {
                str = t2Var.f69827a;
                break;
            }
            i16++;
        }
        this.f69313f = str;
        this.f69315h.setText(str);
        this.f69314g = cv0.c.a(this.f69312e);
        findViewById(R.id.f42059ii0).setOnClickListener(new mf(this));
        button.setOnClickListener(new pf(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 != 10000 || intent == null) {
            return;
        }
        this.f69313f = intent.getStringExtra("voice_verify_language");
        this.f69314g = intent.getStringExtra("voice_verify_code");
        this.f69315h.setText(this.f69313f);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f69312e = getIntent().getExtras().getString("bindmcontact_mobile");
        int i16 = getIntent().getExtras().getInt("voice_verify_type");
        this.f69318n = i16;
        if (i16 == 0 || i16 == 2 || i16 == 3) {
            rg0.j1.d().a(145, this);
        } else if (i16 == 4 || i16 == 1) {
            rg0.j1.d().a(132, this);
        }
        this.f69319o = l01.a.a();
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.d().s(132, this);
        rg0.j1.d().s(145, this);
        int i16 = this.f69318n;
        if (i16 == 0 || i16 == 2 || i16 == 3) {
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.b();
            sb6.append(rg0.m.e());
            sb6.append(",");
            sb6.append(getClass().getName());
            sb6.append(",R200_500,");
            rg0.j1.b();
            sb6.append(rg0.m.f("R200_500"));
            sb6.append(",2");
            l01.a.c(10645, false, sb6.toString());
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        l01.a.e(this.f69319o);
        hideVKB();
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        int i16 = this.f69318n;
        if (i16 == 0 || i16 == 2 || i16 == 3) {
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.b();
            sb6.append(rg0.m.e());
            sb6.append(",");
            sb6.append(getClass().getName());
            sb6.append(",R200_500,");
            rg0.j1.b();
            sb6.append(rg0.m.f("R200_500"));
            sb6.append(",1");
            l01.a.c(10645, true, sb6.toString());
            l01.a.d("R200_500");
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegByMobileVoiceVerifyUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        qo4.q1 q1VarAa = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
        AppCompatActivity context = getContext();
        ((com.tencent.mm.app.f7) q1VarAa).getClass();
        com.tencent.mm.ui.ic.a(context, i16, i17, str, 4);
    }
}
