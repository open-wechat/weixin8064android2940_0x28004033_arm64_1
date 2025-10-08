package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public class SettingsCreateAliasUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public EditText f150974e;

    /* renamed from: g, reason: collision with root package name */
    public lp3.y f150976g;

    /* renamed from: h, reason: collision with root package name */
    public String f150977h;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f150979m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f150980n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f150981o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f150982p;

    /* renamed from: f, reason: collision with root package name */
    public ProgressDialog f150975f = null;

    /* renamed from: i, reason: collision with root package name */
    public boolean f150978i = false;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f150983q = null;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cla;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.bln);
        this.f150979m = (ImageView) findViewById(R.id.a_4);
        this.f150980n = (TextView) findViewById(R.id.kbq);
        this.f150981o = (TextView) findViewById(R.id.ovg);
        this.f150982p = (TextView) findViewById(R.id.jpv);
        this.f150974e = (EditText) findViewById(R.id.ls6);
        String strS = nt0.w1.s();
        if (!com.tencent.mm.storage.d3.y3(strS)) {
            this.f150974e.setText(nt0.w1.s());
            this.f150981o.setText(getString(R.string.f45977i5, strS));
        }
        EditText editText = this.f150974e;
        editText.setSelection(editText.getText().length());
        this.f150974e.setFocusable(true);
        this.f150974e.setFocusableInTouchMode(true);
        this.f150974e.addTextChangedListener(new ha(this));
        TextView textView = this.f150980n;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String strM = nt0.w1.m();
        float textSize = this.f150980n.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, strM, textSize));
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f150979m, strS);
        setBackBtn(new ia(this));
        addTextOptionMenu(0, getString(R.string.f46519y6), new ka(this), null, com.tencent.mm.ui.xa.GREEN);
        enableOptionMenu(false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f150978i = getIntent().getBooleanExtra("KFromSetAliasTips", false);
        initView();
        rg0.j1.d().a(177, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (this.f150976g != null) {
            rg0.j1.d().d(this.f150976g);
        }
        rg0.j1.d().s(177, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            if (this.f150978i) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10358, String.valueOf(1));
            }
            hideVKB();
            rg0.j1.u().d().w(42, this.f150977h);
            com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
            na naVar = new na(this);
            this.f150983q = naVar;
            s1VarD.a(255, naVar);
            rg0.j1.d().g(new com.tencent.mm.modelsimple.w0(1));
            return;
        }
        ProgressDialog progressDialog = this.f150975f;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f150975f = null;
        }
        qo4.q1 q1VarA = hp3.g.a();
        AppCompatActivity context = getContext();
        ((com.tencent.mm.app.f7) q1VarA).getClass();
        if (!com.tencent.mm.ui.ic.a(context, i16, i17, str, 4) && i16 == 4) {
            if (i17 == -7 || i17 == -10) {
                tw4.e1.i(getContext(), R.string.hv5, R.string.gyf);
            }
        }
    }
}
