package com.tencent.mm.plugin.card.ui;

import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.model.CardGiftInfo;
import com.tencent.mm.pluginsdk.ui.tools.VideoTextureView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.m5;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import com.tencent.mm.vfs.w6;
import java.io.IOException;

@tw4.a(3)
/* loaded from: classes3.dex */
public class CardGiftVideoUI extends MMActivity implements com.tencent.mm.pluginsdk.ui.tools.r3, um1.b {
    public m5 A;

    /* renamed from: e, reason: collision with root package name */
    public CardGiftInfo f89469e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f89470f;

    /* renamed from: g, reason: collision with root package name */
    public String f89471g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f89472h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f89473i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.ui.tools.w3 f89474m;

    /* renamed from: n, reason: collision with root package name */
    public RelativeLayout f89475n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f89476o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f89477p;

    /* renamed from: q, reason: collision with root package name */
    public ProgressBar f89478q;

    /* renamed from: r, reason: collision with root package name */
    public MMPinProgressBtn f89479r;

    /* renamed from: t, reason: collision with root package name */
    public Bundle f89481t;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.ui.tools.n3 f89483v;

    /* renamed from: s, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f89480s = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: u, reason: collision with root package name */
    public boolean f89482u = false;

    /* renamed from: w, reason: collision with root package name */
    public int f89484w = 0;

    /* renamed from: x, reason: collision with root package name */
    public int f89485x = 0;

    /* renamed from: y, reason: collision with root package name */
    public int f89486y = 0;

    /* renamed from: z, reason: collision with root package name */
    public int f89487z = 0;
    public final com.tencent.mm.sdk.platformtools.e4 B = new com.tencent.mm.sdk.platformtools.e4(new b2(this), true);
    public int C = 0;

    @Override // um1.b
    public void G1(String str, String str2) {
        boolean zEquals = str.equals(this.f89469e.f89282i);
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f89480s;
        if (zEquals) {
            q3Var.post(new r1(this, str2));
        } else if (str.equals(this.f89469e.f89283m)) {
            q3Var.post(new s1(this, str2));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftVideoUI", "fieldId:%s is unsuitable", str);
        }
    }

    @Override // um1.b
    public void K(String str) {
    }

    public final void K6(String str) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftVideoUI", "the videoPath is null, fail~!!!", null);
            setResult(0);
            finish();
        } else {
            if (w6.k(str)) {
                this.f89474m.setVideoPath(str);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftVideoUI", "the videoPath is %s, the file isn't exist~!!!", str);
            setResult(0);
            finish();
        }
    }

    public final void L6() {
        if (this.A == null) {
            this.A = new m5(getContext());
        }
        if (x8.K0(this.f89471g)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftVideoUI", "videoPath is null", null);
        } else {
            this.A.c((VideoTextureView) this.f89474m, new t1(this), new v1(this));
        }
    }

    public void M6() {
        this.f89483v.e(this.f89485x, this.f89484w, this.f89486y, this.f89487z);
        this.f89483v.d(this.f89472h, this.f89473i, false, new a2(this), null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // um1.b
    public void b2(String str, int i16, int i17) {
        if (str.equals(this.f89469e.f89282i)) {
            this.f89480s.post(new q1(this, i17, i16));
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        M6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44405pm;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f89472h = (RelativeLayout) findViewById(R.id.p0w);
        this.f89475n = (RelativeLayout) findViewById(R.id.p06);
        this.f89476o = (ImageView) findViewById(R.id.p0l);
        this.f89477p = (TextView) findViewById(R.id.oyr);
        this.f89479r = (MMPinProgressBtn) findViewById(R.id.f43699p01);
        this.f89478q = (ProgressBar) findViewById(R.id.ozc);
        this.f89474m = new VideoTextureView(this, null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        this.f89474m.setMute(this.f89470f);
        this.f89474m.setVideoCallback(this);
        this.f89475n.addView((View) this.f89474m, layoutParams);
        this.f89473i = (ImageView) findViewById(R.id.ght);
        this.f89472h.setOnTouchListener(new w1(this));
        ((View) this.f89474m).setOnClickListener(new x1(this));
        this.f89483v = new com.tencent.mm.ui.tools.n3(this);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() throws IllegalStateException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftVideoUI", "%d on completion", Integer.valueOf(hashCode()));
        ((VideoTextureView) this.f89474m).f(0.0d);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (getIntent().getExtras() != null) {
            getIntent().getExtras().setClassLoader(getClass().getClassLoader());
        }
        super.onCreate(bundle);
        hideTitleView();
        this.f89481t = bundle;
        getWindow().setFlags(1024, 1024);
        if (com.tencent.mm.booter.b.d() != null) {
            com.tencent.mm.booter.b.d().a();
        }
        this.f89469e = (CardGiftInfo) getIntent().getParcelableExtra("key_gift_into");
        this.f89471g = getIntent().getStringExtra("key_video_path");
        this.f89470f = getIntent().getBooleanExtra("key_is_mute", false);
        CardGiftInfo cardGiftInfo = this.f89469e;
        if (cardGiftInfo != null) {
            cardGiftInfo.toString();
        }
        initView();
        um1.c.b(this);
        L6();
        CardGiftInfo cardGiftInfo2 = this.f89469e;
        if (cardGiftInfo2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftVideoUI", "cardGiftInfo is null", null);
            return;
        }
        if (x8.K0(cardGiftInfo2.f89282i)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftVideoUI", "fromUserContentVideoUrl is null", null);
            return;
        }
        CardGiftInfo cardGiftInfo3 = this.f89469e;
        um1.c.a(cardGiftInfo3.f89283m, cardGiftInfo3.f89286p, cardGiftInfo3.f89298z, 2);
        CardGiftInfo cardGiftInfo4 = this.f89469e;
        um1.c.a(cardGiftInfo4.f89282i, cardGiftInfo4.f89285o, cardGiftInfo4.f89297y, 1);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalStateException {
        ((VideoTextureView) this.f89474m).stop();
        this.B.d();
        um1.c.c(this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) throws IllegalStateException {
        setResult(0);
        ((VideoTextureView) this.f89474m).stop();
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftVideoUI", "%d on play video error what %d extra %d.", Integer.valueOf(hashCode()), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws IllegalStateException {
        ((VideoTextureView) this.f89474m).pause();
        super.onPause();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        setResult(-1);
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f89480s;
        q3Var.post(new c2(this, true));
        q3Var.post(new d2(this));
        ((VideoTextureView) this.f89474m).start();
        this.C = this.f89474m.getDuration() / 1000;
        this.B.c(500L, 500L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftVideoUI", "onPrepared videoView.start duration:%d", Integer.valueOf(this.C));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        if (!x8.K0(this.f89471g)) {
            K6(this.f89471g);
        }
        super.onResume();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        Bundle bundle = this.f89481t;
        if (!this.f89482u) {
            this.f89482u = true;
            this.f89484w = getIntent().getIntExtra("img_top", 0);
            this.f89485x = getIntent().getIntExtra("img_left", 0);
            this.f89486y = getIntent().getIntExtra("img_width", 0);
            int intExtra = getIntent().getIntExtra("img_height", 0);
            this.f89487z = intExtra;
            this.f89483v.e(this.f89485x, this.f89484w, this.f89486y, intExtra);
            if (bundle == null) {
                this.f89472h.getViewTreeObserver().addOnPreDrawListener(new y1(this));
            }
        }
        super.onStart();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}
