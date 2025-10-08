package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

@tw4.a(32)
/* loaded from: classes4.dex */
public class VideoFullScreenActivity extends MMActivity implements com.tencent.mm.plugin.sns.ui.listener.a {

    /* renamed from: e */
    public int f157948e;

    /* renamed from: f */
    public String f157949f;

    /* renamed from: g */
    public int f157950g;

    /* renamed from: h */
    public int f157951h;

    /* renamed from: i */
    public boolean f157952i;

    /* renamed from: m */
    public boolean f157953m;

    /* renamed from: n */
    public String f157954n;

    /* renamed from: o */
    public String f157955o;

    /* renamed from: p */
    public boolean f157956p;

    /* renamed from: q */
    public int f157957q;

    /* renamed from: r */
    public int f157958r;

    /* renamed from: s */
    public SightVideoFullScreenView f157959s;

    /* renamed from: t */
    public LongVideoFullScreenView f157960t;

    /* renamed from: u */
    public FrameLayout f157961u;

    /* renamed from: v */
    public int f157962v;

    /* renamed from: w */
    public int f157963w;

    /* renamed from: x */
    public com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.q0 f157964x;

    /* renamed from: y */
    public boolean f157965y;

    /* renamed from: z */
    public long f157966z = 0;
    public long A = 0;

    public nx3.n0 K6() {
        SnsMethodCalculate.markStartTimeMs("getAdLandingPageData", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        nx3.n0 n0Var = com.tencent.mm.plugin.sns.model.a4.f154263a;
        if (n0Var != null) {
            SnsMethodCalculate.markEndTimeMs("getAdLandingPageData", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
            return n0Var;
        }
        nx3.n0 n0Var2 = new nx3.n0();
        SnsMethodCalculate.markEndTimeMs("getAdLandingPageData", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        return n0Var2;
    }

    public final void L6(nx3.q0 q0Var) {
        SnsMethodCalculate.markStartTimeMs("initFloatBarView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        if (q0Var != null && this.f157961u != null && this.f157964x == null) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(q0Var.F) || q0Var.I == null) {
                SnsMethodCalculate.markEndTimeMs("initFloatBarView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
                return;
            }
            this.f157964x = new com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.q0(this, q0Var, this.f157961u, 0);
            if (getResources().getConfiguration().orientation == 1) {
                this.f157964x.Q();
            } else if (getResources().getConfiguration().orientation == 2) {
                this.f157964x.P();
            }
            SnsMethodCalculate.markStartTimeMs("hideFloatBarView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.q0 q0Var2 = this.f157964x;
            if (q0Var2 != null) {
                q0Var2.O(false, 0L);
            }
            SnsMethodCalculate.markEndTimeMs("hideFloatBarView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        }
        SnsMethodCalculate.markEndTimeMs("initFloatBarView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
    }

    public void M6(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("progressBarStatus", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        com.tencent.mm.sdk.platformtools.m2.j("VideoFullScreenActivity", "progressBarStatus visiblity = " + z16, null);
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("hideFloatBarView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.q0 q0Var = this.f157964x;
            if (q0Var != null) {
                q0Var.O(true, 0L);
            }
            SnsMethodCalculate.markEndTimeMs("hideFloatBarView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        } else {
            SnsMethodCalculate.markStartTimeMs("showFloatBarView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.q0 q0Var2 = this.f157964x;
            if (q0Var2 != null) {
                q0Var2.S(true, 0L);
            }
            SnsMethodCalculate.markEndTimeMs("showFloatBarView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        }
        SnsMethodCalculate.markEndTimeMs("progressBarStatus", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        try {
            int i16 = this.f157948e;
            Intent intentM = i16 == 0 ? this.f157959s.m() : i16 == 1 ? this.f157960t.l() : null;
            if (intentM != null) {
                long jCurrentTimeMillis = this.A + (System.currentTimeMillis() - this.f157966z);
                this.A = jCurrentTimeMillis;
                intentM.putExtra("KComponentFullScreenStayTime", jCurrentTimeMillis);
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.q0 q0Var = this.f157964x;
                if (q0Var != null) {
                    q0Var.I();
                    intentM.putExtra("KComponentFullVideoFloatBarReportInfo", this.f157964x.N());
                }
            }
            setResult(1000, intentM);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th6.toString(), null);
        }
        super.finish();
        SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        return R.layout.cb;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onCancel() {
        SnsMethodCalculate.markStartTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        super.onCancel();
        setRequestedOrientation(4);
        SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        super.onConfigurationChanged(configuration);
        try {
            int i16 = configuration.orientation;
            if (i16 == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("VideoFullScreenActivity", "ORIENTATION_LANDSCAPE", null);
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.q0 q0Var = this.f157964x;
                if (q0Var != null) {
                    q0Var.P();
                }
            } else if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("VideoFullScreenActivity", "ORIENTATION_PORTRAIT", null);
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.q0 q0Var2 = this.f157964x;
                if (q0Var2 != null) {
                    q0Var2.Q();
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        super.onCreate(bundle);
        this.f157966z = System.currentTimeMillis();
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.g(this);
        this.mController.K();
        SnsMethodCalculate.markStartTimeMs("initParams", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        try {
            this.f157948e = getIntent().getIntExtra("KComponentVideoType", 0);
            this.f157949f = getIntent().getStringExtra("KComponentCid");
            this.f157950g = getIntent().getIntExtra("KComponentCurrentTime", 0);
            this.f157951h = getIntent().getIntExtra("KComponentTotalTime", 0);
            this.f157952i = getIntent().getBooleanExtra("KComponentVoiceType", false);
            this.f157953m = getIntent().getBooleanExtra("KComponentProgressType", false);
            this.f157954n = getIntent().getStringExtra("KComponentVideoSightThumbUrl");
            this.f157955o = getIntent().getStringExtra("KComponentStreamVideoUrlPath");
            this.f157956p = getIntent().getBooleanExtra("KComponentIsWaiting", false);
            this.f157957q = getIntent().getIntExtra("KComponentSeekTimeDueWaiting", 0);
            this.f157958r = getIntent().getIntExtra("KComponentKComponentCacheTime", 0);
            this.f157965y = getIntent().getBooleanExtra("KComponentForceLandMode", false);
            com.tencent.mm.sdk.platformtools.m2.j("VideoFullScreenActivity", "videoType = " + this.f157948e + ", cid = " + this.f157949f + ", currPosSec = " + this.f157950g + " , videoDurationSec = " + this.f157951h + ", bNoVoice = " + this.f157952i + ", isPlaying = " + this.f157953m + ", streamVideoUrlPath = " + this.f157955o + ", isWaiting = " + this.f157956p + ", seekTime = " + this.f157957q + ", forceLandscapeMode=" + this.f157965y, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initParams", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        SnsMethodCalculate.markStartTimeMs("handleOriention", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        if (this.f157948e == 1 && this.f157965y) {
            setRequestedOrientation(0);
            com.tencent.mm.sdk.platformtools.x3.i(new vy(this), 5000L);
        }
        SnsMethodCalculate.markEndTimeMs("handleOriention", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        SnsMethodCalculate.markStartTimeMs("initScreenParams", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        try {
            int[] iArrC = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.c(this);
            this.f157962v = iArrC[0];
            this.f157963w = iArrC[1];
            if (com.tencent.mm.ui.oj.u(this, false) && getResources().getConfiguration().orientation == 1) {
                this.f157963w -= com.tencent.mm.ui.oj.p(this);
            } else if (com.tencent.mm.ui.oj.u(this, false) && getResources().getConfiguration().orientation == 2) {
                this.f157962v -= com.tencent.mm.ui.oj.p(this);
            }
            com.tencent.mm.sdk.platformtools.m2.j("VideoFullScreenActivity", "screenHeight = " + this.f157963w + ", screenWidth = " + this.f157962v, null);
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th7.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initScreenParams", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        int i16 = this.f157948e;
        if (i16 != 0) {
            if (i16 == 1) {
                SnsMethodCalculate.markStartTimeMs("initLongVideoView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
                try {
                    this.f157961u = (FrameLayout) findViewById(R.id.m7g);
                    LongVideoFullScreenView longVideoFullScreenView = new LongVideoFullScreenView(this);
                    this.f157960t = longVideoFullScreenView;
                    this.f157961u.addView(longVideoFullScreenView);
                    this.f157960t.r(this.f157962v, this.f157963w);
                    str = "onCreate";
                } catch (Throwable th8) {
                    th = th8;
                    str = "onCreate";
                }
                try {
                    this.f157960t.t(this.f157948e, this.f157949f, this.f157950g, this.f157951h, this.f157952i, this.f157953m, this.f157954n, this.f157955o, this.f157956p, this.f157957q, this.f157958r);
                    this.f157960t.s();
                    this.f157960t.setProgressBarStatusListener(this);
                    try {
                        nx3.u0 u0Var = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z8.f156149a;
                        if (u0Var != null) {
                            L6(u0Var.f315234J);
                        }
                    } catch (Throwable th9) {
                        com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th9.toString(), null);
                    }
                } catch (Throwable th10) {
                    th = th10;
                    com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th.toString(), null);
                    SnsMethodCalculate.markEndTimeMs("initLongVideoView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
                    SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
                }
                SnsMethodCalculate.markEndTimeMs("initLongVideoView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
            }
            SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        }
        SnsMethodCalculate.markStartTimeMs("initSightVideoView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        try {
            this.f157961u = (FrameLayout) findViewById(R.id.m7g);
            SightVideoFullScreenView sightVideoFullScreenView = new SightVideoFullScreenView(this);
            this.f157959s = sightVideoFullScreenView;
            this.f157961u.addView(sightVideoFullScreenView);
            this.f157959s.p(this.f157962v, this.f157963w);
            this.f157959s.t(this.f157948e, this.f157949f, this.f157950g, this.f157951h, this.f157952i, this.f157953m, this.f157954n, this.f157955o);
            this.f157959s.s();
            this.f157959s.setProgressBarStatusListener(this);
            try {
                nx3.z zVar = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u7.f155812a;
                if (zVar != null) {
                    L6(zVar.U);
                }
            } catch (Throwable th11) {
                com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th11.toString(), null);
            }
        } catch (Throwable th12) {
            com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th12.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initSightVideoView", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        str = "onCreate";
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        try {
            com.tencent.mm.plugin.sns.model.a4.f154263a = null;
            int i16 = this.f157948e;
            if (i16 == 0) {
                this.f157959s.u();
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u7.f155812a = null;
            } else if (i16 == 1) {
                this.f157960t.u();
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z8.f156149a = null;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th6.toString(), null);
        }
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        super.onPause();
        try {
            this.A += System.currentTimeMillis() - this.f157966z;
            int i16 = this.f157948e;
            if (i16 == 0) {
                SightVideoFullScreenView sightVideoFullScreenView = this.f157959s;
                sightVideoFullScreenView.getClass();
                SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                try {
                    sightVideoFullScreenView.f156932z = false;
                    com.tencent.mm.sdk.platformtools.x3.l(sightVideoFullScreenView.W);
                    com.tencent.mm.sdk.platformtools.x3.l(sightVideoFullScreenView.f156922p0);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            } else if (i16 == 1) {
                LongVideoFullScreenView longVideoFullScreenView = this.f157960t;
                longVideoFullScreenView.getClass();
                SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
                try {
                    longVideoFullScreenView.f156618J = false;
                    com.tencent.mm.sdk.platformtools.x3.l(longVideoFullScreenView.f156641y0);
                    com.tencent.mm.sdk.platformtools.x3.l(longVideoFullScreenView.f156625l1);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th7.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            }
        } catch (Throwable th8) {
            com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th8.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        super.onResume();
        try {
            this.f157966z = System.currentTimeMillis();
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.g(this);
            int i16 = this.f157948e;
            if (i16 == 0) {
                SightVideoFullScreenView sightVideoFullScreenView = this.f157959s;
                sightVideoFullScreenView.getClass();
                SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                sightVideoFullScreenView.f156932z = true;
                SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            } else if (i16 == 1) {
                LongVideoFullScreenView longVideoFullScreenView = this.f157960t;
                longVideoFullScreenView.getClass();
                SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
                longVideoFullScreenView.f156618J = true;
                SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        super.onStart();
        try {
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.g(this);
            int i16 = this.f157948e;
            if (i16 == 0) {
                this.f157959s.v();
            } else if (i16 == 1) {
                this.f157960t.v();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        super.onStop();
        try {
            int i16 = this.f157948e;
            if (i16 == 0) {
                SightVideoFullScreenView sightVideoFullScreenView = this.f157959s;
                sightVideoFullScreenView.getClass();
                SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
                try {
                    sightVideoFullScreenView.A = false;
                    if (sightVideoFullScreenView.f156916h.h()) {
                        sightVideoFullScreenView.y();
                        sightVideoFullScreenView.B = true;
                    }
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            } else if (i16 == 1) {
                LongVideoFullScreenView longVideoFullScreenView = this.f157960t;
                longVideoFullScreenView.getClass();
                SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
                try {
                    longVideoFullScreenView.K = false;
                    if (longVideoFullScreenView.f156626m.isPlaying()) {
                        longVideoFullScreenView.x();
                        longVideoFullScreenView.L = true;
                    }
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th7.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            }
        } catch (Throwable th8) {
            com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th8.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMOrientation() {
        SnsMethodCalculate.markStartTimeMs("setMMOrientation", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
        SnsMethodCalculate.markEndTimeMs("setMMOrientation", "com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity");
    }
}
