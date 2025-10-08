package com.tencent.mm.plugin.card.ui;

import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SpinnerAdapter;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.model.CardGiftInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.ui.tools.m5;

@tw4.a(3)
/* loaded from: classes3.dex */
public class CardGiftImageUI extends MMActivity implements um1.b {

    /* renamed from: e, reason: collision with root package name */
    public CardGiftInfo f89430e;

    /* renamed from: f, reason: collision with root package name */
    public String f89431f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f89432g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f89433h;

    /* renamed from: i, reason: collision with root package name */
    public MMGestureGallery f89434i;

    /* renamed from: m, reason: collision with root package name */
    public ProgressBar f89435m;

    /* renamed from: o, reason: collision with root package name */
    public m5 f89437o;

    /* renamed from: p, reason: collision with root package name */
    public Bundle f89438p;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.ui.tools.n3 f89440r;

    /* renamed from: w, reason: collision with root package name */
    public d1 f89445w;

    /* renamed from: n, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f89436n = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: q, reason: collision with root package name */
    public boolean f89439q = false;

    /* renamed from: s, reason: collision with root package name */
    public int f89441s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f89442t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f89443u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f89444v = 0;

    @Override // um1.b
    public void G1(String str, String str2) {
        this.f89436n.post(new c1(this, str2));
    }

    @Override // um1.b
    public void K(String str) {
    }

    public void K6() {
        this.f89440r.e(this.f89442t, this.f89441s, this.f89443u, this.f89444v);
        this.f89440r.d(this.f89433h, this.f89432g, false, new a1(this), null);
    }

    @Override // um1.b
    public void b2(String str, int i16, int i17) {
        this.f89436n.post(new b1(this));
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        K6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44403pk;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f89432g = (ImageView) findViewById(R.id.ght);
        this.f89435m = (ProgressBar) findViewById(R.id.h_0);
        this.f89433h = (RelativeLayout) findViewById(R.id.h_t);
        MMGestureGallery mMGestureGallery = (MMGestureGallery) findViewById(R.id.ghs);
        this.f89434i = mMGestureGallery;
        mMGestureGallery.setVerticalFadingEdgeEnabled(false);
        this.f89434i.setHorizontalFadingEdgeEnabled(false);
        d1 d1Var = new d1(this, null);
        this.f89445w = d1Var;
        this.f89434i.setAdapter((SpinnerAdapter) d1Var);
        this.f89434i.setSingleClickOverListener(new u0(this));
        this.f89434i.setOnItemLongClickListener(new v0(this));
        this.f89440r = new com.tencent.mm.ui.tools.n3(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (getIntent().getExtras() != null) {
            getIntent().getExtras().setClassLoader(getClass().getClassLoader());
        }
        super.onCreate(bundle);
        hideTitleView();
        this.f89438p = bundle;
        getWindow().setFlags(1024, 1024);
        CardGiftInfo cardGiftInfo = (CardGiftInfo) getIntent().getParcelableExtra("key_gift_into");
        this.f89430e = cardGiftInfo;
        if (cardGiftInfo != null) {
            cardGiftInfo.toString();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftImageUI", "imgPath:%s", this.f89431f);
        initView();
        um1.c.b(this);
        CardGiftInfo cardGiftInfo2 = this.f89430e;
        if (cardGiftInfo2 == null || x8.K0(cardGiftInfo2.f89281h)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftImageUI", "fromUserContentPicUrl is null", null);
        } else {
            CardGiftInfo cardGiftInfo3 = this.f89430e;
            um1.c.a(cardGiftInfo3.f89281h, cardGiftInfo3.f89284n, cardGiftInfo3.f89295x, 2);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        um1.c.c(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        d1 d1Var = this.f89445w;
        if (d1Var != null) {
            d1Var.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        Bundle bundle = this.f89438p;
        if (!this.f89439q) {
            this.f89439q = true;
            this.f89441s = getIntent().getIntExtra("img_top", 0);
            this.f89442t = getIntent().getIntExtra("img_left", 0);
            this.f89443u = getIntent().getIntExtra("img_width", 0);
            int intExtra = getIntent().getIntExtra("img_height", 0);
            this.f89444v = intExtra;
            this.f89440r.e(this.f89442t, this.f89441s, this.f89443u, intExtra);
            if (bundle == null) {
                this.f89433h.getViewTreeObserver().addOnPreDrawListener(new y0(this));
            }
        }
        super.onStart();
    }
}
