package com.tencent.mm.pluginsdk.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public class BioHelperUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public int f179459e;

    /* renamed from: f, reason: collision with root package name */
    public String f179460f;

    /* renamed from: g, reason: collision with root package name */
    public String f179461g;

    /* renamed from: h, reason: collision with root package name */
    public String f179462h;

    /* renamed from: i, reason: collision with root package name */
    public String f179463i;

    /* renamed from: m, reason: collision with root package name */
    public int f179464m;

    /* renamed from: n, reason: collision with root package name */
    public g0 f179465n;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44311kj;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = Boolean.valueOf(intent == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BioHelperUI", "onActivityResult, requestCode:%d, resultCode:%d, data==null:%b", objArr);
        this.f179465n.e(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        g0 f0Var;
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("k_type", 1);
        this.f179459e = intExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BioHelperUI", "hy: starting to bio helper ui, type: %d", Integer.valueOf(intExtra));
        String stringExtra = getIntent().getStringExtra("Kusername");
        if (stringExtra == null) {
            stringExtra = null;
        }
        this.f179460f = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("Kvertify_key");
        if (stringExtra2 == null) {
            stringExtra2 = null;
        }
        this.f179461g = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("KVoiceHelpUrl");
        if (stringExtra3 == null) {
            stringExtra3 = null;
        }
        this.f179462h = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("KVoiceHelpWording");
        if (stringExtra4 == null) {
            stringExtra4 = null;
        }
        this.f179463i = stringExtra4;
        this.f179464m = getIntent().getIntExtra("KVoiceHelpCode", 0);
        int i16 = this.f179459e;
        if (i16 == 0) {
            f0Var = new h0(this, null);
        } else if (i16 == 1) {
            f0Var = new f0(this, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BioHelperUI", "hy: invalid type!!!", null);
            f0Var = null;
        }
        this.f179465n = f0Var;
        if (f0Var == null || x8.K0(this.f179460f) || x8.K0(this.f179461g)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BioHelperUI", "type or username or ticket is null and finish", null);
            finish();
            return;
        }
        TextView textView = (TextView) findViewById(R.id.f40102aj0);
        if (x8.K0(this.f179463i)) {
            textView.setText(this.f179465n.d());
        } else {
            textView.setText(this.f179463i);
        }
        setMMTitle(this.f179465n.b());
        ((ImageView) findViewById(R.id.aiy)).setImageResource(this.f179465n.a());
        setBackBtn(new c0(this));
        this.f179465n.f(getIntent());
        Button button = (Button) findViewById(R.id.f40103aj1);
        button.setText(this.f179465n.c());
        button.setOnClickListener(new d0(this));
        findViewById(R.id.aiz).setOnClickListener(new e0(this));
    }
}
