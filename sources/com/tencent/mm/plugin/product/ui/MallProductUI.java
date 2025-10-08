package com.tencent.mm.plugin.product.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RcptRecentAddrEvent;

@tw4.a(3)
/* loaded from: classes13.dex */
public class MallProductUI extends MallBaseUI implements s20.e {

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f144443f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f144444g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f144445h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f144446i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f144447m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f144448n;

    /* renamed from: o, reason: collision with root package name */
    public HtmlTextView f144449o;

    /* renamed from: p, reason: collision with root package name */
    public HtmlTextView f144450p;

    /* renamed from: q, reason: collision with root package name */
    public RelativeLayout f144451q;

    /* renamed from: r, reason: collision with root package name */
    public ListView f144452r;

    /* renamed from: s, reason: collision with root package name */
    public h f144453s;

    /* renamed from: t, reason: collision with root package name */
    public ListView f144454t;

    /* renamed from: u, reason: collision with root package name */
    public u0 f144455u = null;

    /* renamed from: v, reason: collision with root package name */
    public Button f144456v;

    /* renamed from: w, reason: collision with root package name */
    public nf3.j f144457w;

    /* renamed from: x, reason: collision with root package name */
    public w f144458x;

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (str == null || !str.equals(this.f144457w.f310908k)) {
            return;
        }
        this.f144445h.post(new p1(this, bitmap));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.can;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.gsi);
        setBackBtn(new i1(this));
        this.f144443f = (LinearLayout) findViewById(R.id.j_p);
        this.f144444g = (LinearLayout) findViewById(R.id.ja_);
        this.f144445h = (ImageView) findViewById(R.id.j_n);
        this.f144446i = (TextView) findViewById(R.id.j_j);
        this.f144447m = (TextView) findViewById(R.id.j_s);
        TextView textView = (TextView) findViewById(R.id.j_q);
        this.f144448n = textView;
        textView.getPaint().setFlags(16);
        this.f144451q = (RelativeLayout) findViewById(R.id.j_l);
        this.f144449o = (HtmlTextView) findViewById(R.id.j_k);
        this.f144450p = (HtmlTextView) findViewById(R.id.j_r);
        this.f144452r = (ListView) findViewById(R.id.j_i);
        h hVar = new h(this);
        this.f144453s = hVar;
        this.f144452r.setAdapter((ListAdapter) hVar);
        this.f144452r.setOnItemClickListener(new j1(this));
        ((Button) findViewById(R.id.f42228ja2)).setOnClickListener(new k1(this));
        this.f144454t = (ListView) findViewById(R.id.jaa);
        u0 u0Var = new u0(this);
        this.f144455u = u0Var;
        u0Var.f144556f = new l1(this);
        this.f144454t.setAdapter((ListAdapter) u0Var);
        Button button = (Button) findViewById(R.id.j_m);
        this.f144456v = button;
        button.setOnClickListener(new m1(this));
        addIconOptionMenu(0, R.raw.icons_outlined_more, new o1(this));
        showOptionMenu(false);
        this.f144445h.setFocusable(true);
        this.f144445h.setFocusableInTouchMode(true);
        this.f144445h.requestFocus();
    }

    @Override // com.tencent.mm.plugin.product.ui.MallBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentViewVisibility(8);
        boolean booleanExtra = getIntent().getBooleanExtra("key_go_finish", false);
        setResult(-1);
        if (booleanExtra) {
            finish();
            return;
        }
        initView();
        this.f144457w = mf3.e.aa().da();
        w wVar = new w(getContext(), new h1(this));
        this.f144458x = wVar;
        rg0.j1.e().g(new t(wVar, getIntent(), new nf3.t()));
        wVar.f144561e = true;
        RcptRecentAddrEvent rcptRecentAddrEvent = new RcptRecentAddrEvent();
        rcptRecentAddrEvent.f51992h.f213687a = -1;
        rcptRecentAddrEvent.f181874d = new u(wVar, rcptRecentAddrEvent);
        rcptRecentAddrEvent.b(Looper.getMainLooper());
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        this.f144458x.d();
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f144458x.c();
    }
}
