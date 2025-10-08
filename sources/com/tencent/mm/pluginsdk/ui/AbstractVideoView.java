package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.story.EnvelopeStoryVideoView;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public abstract class AbstractVideoView extends RelativeLayout implements l1, com.tencent.mm.pluginsdk.ui.tools.r3, com.tencent.mm.pluginsdk.ui.tools.v3, com.tencent.mm.pluginsdk.ui.tools.t3, com.tencent.mm.pluginsdk.ui.tools.s3, com.tencent.mm.pluginsdk.ui.tools.u3 {
    public boolean A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public long F;
    public int G;
    public final com.tencent.mm.sdk.platformtools.e4 H;
    public final com.tencent.mm.sdk.platformtools.e4 I;

    /* renamed from: J */
    public final com.tencent.mm.sdk.platformtools.e4 f179438J;
    public final oq3.e K;
    public final View.OnClickListener L;
    public boolean M;
    public final Runnable N;
    public final Runnable P;
    public i1 Q;
    public final i3 R;

    /* renamed from: d */
    public String f179439d;

    /* renamed from: e */
    public String f179440e;

    /* renamed from: f */
    public Context f179441f;

    /* renamed from: g */
    public boolean f179442g;

    /* renamed from: h */
    public ImageView f179443h;

    /* renamed from: i */
    public RelativeLayout f179444i;

    /* renamed from: m */
    public ProgressBar f179445m;

    /* renamed from: n */
    public LinearLayout f179446n;

    /* renamed from: o */
    public VideoPlayerSeekBar f179447o;

    /* renamed from: p */
    public f1 f179448p;

    /* renamed from: q */
    public com.tencent.mm.pluginsdk.ui.tools.w3 f179449q;

    /* renamed from: r */
    public int f179450r;

    /* renamed from: s */
    public boolean f179451s;

    /* renamed from: t */
    public h1 f179452t;

    /* renamed from: u */
    public j1 f179453u;

    /* renamed from: v */
    public boolean f179454v;

    /* renamed from: w */
    public final int f179455w;

    /* renamed from: x */
    public boolean f179456x;

    /* renamed from: y */
    public final com.tencent.mm.sdk.platformtools.q3 f179457y;

    /* renamed from: z */
    public int f179458z;

    public AbstractVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void A() {
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f179457y;
        q3Var.removeMessages(1);
        q3Var.sendEmptyMessage(2);
    }

    public void F(long j16, long j17, long j18, boolean z16) {
        i1 i1Var = this.Q;
        if (i1Var != null) {
            i1Var.idkeyStat(j16, j17, j18, z16);
        }
    }

    public void K() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s init view ", N());
        LayoutInflater.from(this.f179441f).inflate(M(), this);
        this.f179443h = (ImageView) findViewById(R.id.p0l);
        this.f179444i = (RelativeLayout) findViewById(R.id.p06);
        this.f179445m = (ProgressBar) findViewById(R.id.ozc);
        this.f179446n = (LinearLayout) findViewById(R.id.oz2);
        VideoPlayerSeekBar videoPlayerSeekBar = (VideoPlayerSeekBar) findViewById(R.id.ozz);
        this.f179447o = videoPlayerSeekBar;
        this.f179448p = videoPlayerSeekBar;
        if (videoPlayerSeekBar != null) {
            videoPlayerSeekBar.setIplaySeekCallback(this.K);
            this.f179447o.setOnClickListener(this.L);
        }
        com.tencent.mm.pluginsdk.ui.tools.w3 w3VarY = y(this.f179441f);
        this.f179449q = w3VarY;
        w3VarY.setVideoCallback(this);
        this.f179449q.setOnSeekCompleteCallback(this);
        this.f179449q.setOnInfoCallback(this);
        this.f179449q.setOnSurfaceCallback(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        this.f179444i.addView((View) this.f179449q, 0, layoutParams);
    }

    public boolean L() {
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f179449q;
        boolean z16 = false;
        if (w3Var != null && !x8.K0(w3Var.getF164603m()) && this.E) {
            z16 = true;
        }
        N();
        return z16;
    }

    public int M() {
        return R.layout.zr;
    }

    public String N() {
        return "" + hashCode();
    }

    public boolean O() {
        return !(this instanceof EnvelopeStoryVideoView);
    }

    public boolean P() {
        return false;
    }

    public void Q() {
        i3 i3Var = this.R;
        if (i3Var.f180425a == 0) {
            boolean z16 = x8.f182599a;
            i3Var.f180425a = System.currentTimeMillis();
        }
    }

    public void R() {
        int i16;
        int i17;
        i3 i3Var = this.R;
        long j16 = i3Var.f180430f;
        if (j16 > 0) {
            long j17 = i3Var.f180429e;
            if (j17 > 0) {
                int i18 = (int) ((j16 - j17) / 1000);
                if (w4.y(this.f179441f)) {
                    i16 = 70;
                    i17 = 74;
                } else if (w4.q(this.f179441f)) {
                    i16 = 75;
                    i17 = 79;
                } else if (w4.p(this.f179441f)) {
                    i16 = 80;
                    i17 = 84;
                } else {
                    if (!w4.o(this.f179441f)) {
                        return;
                    }
                    i16 = 85;
                    i17 = 89;
                }
                int iQ1 = x8.q1((Integer) ql3.f.u(i18, new int[]{1, 2, 3, 4}, i16 + getReportIdkey(), i17 + getReportIdkey()));
                N();
                F(600L, iQ1, 1L, false);
            }
        }
    }

    public void R4(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s on get video size [%d, %d]", N(), Integer.valueOf(i16), Integer.valueOf(i17));
        h1 h1Var = this.f179452t;
        if (h1Var != null) {
            h1Var.J(getSessionId(), getMediaId(), i16, i17);
        }
        F(600L, getReportIdkey() + 8, 1L, false);
    }

    public boolean S(double d16) {
        return a(d16, isPlaying());
    }

    public void T() {
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f179457y;
        if (q3Var.hasMessages(1) || this.M) {
            return;
        }
        q3Var.sendEmptyMessageDelayed(1, 500L);
    }

    public void U(boolean z16) {
        N();
        this.H.c(500L, 500L);
    }

    public void V() {
        this.H.d();
        this.I.d();
    }

    public void W(int i16) {
        f1 f1Var = this.f179448p;
        if (f1Var != null) {
            f1Var.c(i16);
        }
    }

    public final void X(boolean z16) {
        f1 f1Var = this.f179448p;
        if (f1Var != null) {
            f1Var.e(z16);
        }
    }

    public boolean a(double d16, boolean z16) {
        boolean zL = L();
        int videoDurationSec = getVideoDurationSec();
        int i16 = (videoDurationSec <= 0 || d16 <= ((double) videoDurationSec)) ? (int) d16 : videoDurationSec;
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f179449q;
        boolean z17 = (w3Var == null || x8.K0(w3Var.getF164603m())) ? false : true;
        com.tencent.mm.sdk.platformtools.m2.o(this.f179440e, "%s seek to [%d %s] seconds afterPlay[%b] isPrepared[%b] duration[%d] hadSetPath[%b]", N(), Integer.valueOf(i16), Double.valueOf(d16), Boolean.valueOf(z16), Boolean.valueOf(zL), Integer.valueOf(videoDurationSec), Boolean.valueOf(z17));
        F(600L, getReportIdkey() + 5, 1L, false);
        if (!zL) {
            this.B = i16;
            if (z17) {
                this.A = true;
            } else {
                this.A = z16;
                start();
            }
        } else if (this.f179449q != null) {
            T();
            W(i16);
            this.f179449q.a(i16 * 1000, z16);
            return z16;
        }
        return false;
    }

    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s onUIDestroy", N());
        stop();
        this.f179457y.removeCallbacksAndMessages(null);
        V();
        this.f179438J.d();
        F(600L, getReportIdkey() + 12, 1L, false);
    }

    public void e() {
        String str = this.f179440e;
        String strN = N();
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j(str, "%s onUIPause %s", strN, new com.tencent.mm.sdk.platformtools.c4());
        this.f179450r = getCurrPosSec();
        this.f179451s = isPlaying();
        this.G = 0;
        this.F = 0;
        pause();
        V();
        this.f179442g = false;
        F(600L, getReportIdkey() + 11, 1L, false);
    }

    public void g() {
        String str = this.f179440e;
        String strN = N();
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j(str, "%s onUIResume %s", strN, new com.tencent.mm.sdk.platformtools.c4());
        this.f179442g = true;
        F(600L, getReportIdkey() + 10, 1L, false);
    }

    public int getCacheTimeSec() {
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getCurrPosMs() {
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f179449q;
        if (w3Var != null) {
            return w3Var.getCurrentPosition();
        }
        return 0;
    }

    public int getCurrPosSec() {
        if (this.f179449q != null) {
            return Math.round((r0.getCurrentPosition() * 1.0f) / 1000.0f);
        }
        return 0;
    }

    public String getMediaId() {
        return "";
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public int getPlayerType() {
        return this.f179458z;
    }

    public abstract int getReportIdkey();

    public String getSessionId() {
        return "";
    }

    public int getVideoDurationSec() {
        if (this.f179449q != null) {
            return Math.round((r0.getDuration() * 1.0f) / 1000.0f);
        }
        return -1;
    }

    public int getVideoSource() {
        return 0;
    }

    public void h() {
        Object obj = this.f179448p;
        if (obj != null) {
            this.f179446n.removeView((View) obj);
        }
    }

    public boolean isPlaying() {
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f179449q;
        boolean zIsPlaying = w3Var != null ? w3Var.isPlaying() : false;
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s is playing[%b]", N(), Boolean.valueOf(zIsPlaying));
        return zIsPlaying;
    }

    public void l() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s on surface available", N());
        U(false);
    }

    public void onCompletion() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s onCompletion, curMs %d, duration %d", N(), Integer.valueOf(getCurrPosSec()), Integer.valueOf(getVideoDurationSec()));
        W(getVideoDurationSec());
        A();
        V();
        h1 h1Var = this.f179452t;
        if (h1Var != null) {
            h1Var.F(getSessionId(), getMediaId());
        }
        this.G = 0;
        this.F = 0;
        F(600L, getReportIdkey() + 7, 1L, false);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.s(this.f179440e, "%s onError info [%d %d] errorCount[%d]", N(), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(this.C));
        F(600L, getReportIdkey() + 90, 1L, false);
        int i18 = this.C + 1;
        this.C = i18;
        if (i18 <= 5) {
            int currPosSec = getCurrPosSec();
            int i19 = this.B;
            if (i19 == -1) {
                i19 = currPosSec;
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s onError now, try to start again. currPlaySec[%d] seekTimeWhenPrepared[%d] currPosSec[%d]", N(), Integer.valueOf(i19), Integer.valueOf(this.B), Integer.valueOf(currPosSec));
            stop();
            T();
            this.f179457y.postDelayed(new c(this, i19), 200L);
            return;
        }
        F(600L, getReportIdkey() + 92, 1L, false);
        i3 i3Var = this.R;
        i3Var.f180435k = i16;
        i3Var.f180436l = i17;
        h1 h1Var = this.f179452t;
        if (h1Var != null) {
            String sessionId = getSessionId();
            String mediaId = getMediaId();
            String str = "MEDIA_ERR_SRC_NOT_SUPPORTED";
            if (i16 != -1010 && i16 != -1007) {
                str = "MEDIA_ERR_NETWORK";
                if (i16 != -1004 ? w4.s(this.f179441f) : w4.s(this.f179441f)) {
                    str = "MEDIA_ERR_DECODE";
                }
            }
            h1Var.M(sessionId, mediaId, str, i16, i17);
        }
        stop();
        A();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        int i16;
        int i17;
        com.tencent.mm.sdk.platformtools.m2.j(this.f179439d, "video is onPrepared", null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s onPrepared startWhenPrepared[%b] seekTimeWhenPrepared[%d] isPrepared[%b]", N(), Boolean.valueOf(this.A), Integer.valueOf(this.B), Boolean.valueOf(this.E));
        this.E = true;
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f179449q;
        if (w3Var != null) {
            w3Var.setOneTimeVideoTextureUpdateCallback(this);
        }
        setVideoTotalTime(getVideoDurationSec());
        boolean z16 = this.A;
        if (!z16) {
            int i18 = this.B;
            a(i18 <= -1 ? 0.0d : i18, z16);
        } else if (this.B <= -1) {
            if (play() && O()) {
                this.I.c(1000L, 1000L);
            }
        } else if (j()) {
            play();
        } else {
            a(this.B, this.A);
        }
        this.B = -1;
        this.A = true;
        this.G = 0;
        this.F = 0;
        h1 h1Var = this.f179452t;
        if (h1Var != null) {
            h1Var.n(getSessionId(), getMediaId());
        }
        if (this.C > 0) {
            N();
            this.f179438J.c(5000L, 5000L);
        }
        F(600L, getReportIdkey() + 2, 1L, false);
        i3 i3Var = this.R;
        if (i3Var.f180426b == 0) {
            boolean z17 = x8.f182599a;
            i3Var.f180426b = System.currentTimeMillis();
        }
        i3Var.f180434j = getVideoDurationSec();
        long j16 = i3Var.f180425a;
        if (j16 > 0) {
            long j17 = i3Var.f180426b;
            if (j17 > 0) {
                int i19 = (int) ((j17 - j16) / 1000);
                if (w4.y(this.f179441f)) {
                    i16 = 20;
                    i17 = 24;
                } else if (w4.q(this.f179441f)) {
                    i16 = 25;
                    i17 = 29;
                } else if (w4.p(this.f179441f)) {
                    i16 = 30;
                    i17 = 34;
                } else {
                    if (!w4.o(this.f179441f)) {
                        return;
                    }
                    i16 = 35;
                    i17 = 39;
                }
                int iQ1 = x8.q1((Integer) ql3.f.u(i19, new int[]{1, 2, 3, 4}, i16 + getReportIdkey(), i17 + getReportIdkey()));
                N();
                F(600L, iQ1, 1L, false);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }

    public boolean pause() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s pause", N());
        F(600L, getReportIdkey() + 4, 1L, false);
        if (this.f179449q == null) {
            return false;
        }
        X(false);
        this.f179449q.pause();
        V();
        h1 h1Var = this.f179452t;
        if (h1Var != null) {
            h1Var.h(getSessionId(), getMediaId());
        }
        boolean z16 = x8.f182599a;
        this.R.f180428d = System.currentTimeMillis();
        return true;
    }

    public boolean play() {
        if (!this.f179442g) {
            String str = this.f179440e;
            String strN = N();
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.s(str, "%s ui on pause now, why u call me to play? [%s]", strN, new com.tencent.mm.sdk.platformtools.c4());
            return false;
        }
        F(600L, getReportIdkey() + 3, 1L, false);
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f179449q;
        if (w3Var == null) {
            return false;
        }
        boolean zStart = w3Var.start();
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s video play [%b] isPlayOnUiPause[%b]", N(), Boolean.valueOf(zStart), Boolean.valueOf(this.f179451s));
        X(zStart);
        if (zStart) {
            this.f179451s = false;
            com.tencent.mm.sdk.platformtools.m2.j(this.f179439d, "play, start is true", null);
            U(false);
            h1 h1Var = this.f179452t;
            if (h1Var != null) {
                h1Var.k(getSessionId(), getMediaId());
            }
        }
        return zStart;
    }

    public void q() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s onTextureUpdate ", N());
        A();
    }

    public void r(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s on seek complete startPlay[%b]", N(), Boolean.valueOf(z16));
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f179449q;
        if (w3Var != null) {
            w3Var.setOneTimeVideoTextureUpdateCallback(this);
        }
        A();
        X(z16);
        int currPosSec = getCurrPosSec();
        com.tencent.mm.sdk.platformtools.m2.j(this.f179439d, "onSeekComplete, startPlay is " + z16 + ", updateUI and currPosSec is " + currPosSec, null);
        W(currPosSec);
        if (z16) {
            U(false);
            this.f179451s = false;
            h1 h1Var = this.f179452t;
            if (h1Var != null) {
                h1Var.k(getSessionId(), getMediaId());
            }
        }
    }

    public boolean s() {
        long lastSurfaceUpdateTime = this.f179449q.getLastSurfaceUpdateTime();
        int currentPosition = this.f179449q.getCurrentPosition();
        N();
        if (lastSurfaceUpdateTime <= 0 || lastSurfaceUpdateTime != this.F || currentPosition == this.G) {
            this.F = lastSurfaceUpdateTime;
            this.G = currentPosition;
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s(this.f179440e, "%s check surface is update error", N());
        a(this.G / 1000, true);
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setCover(Bitmap bitmap) {
        ImageView imageView;
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s set cover", N());
        if (bitmap == null || bitmap.isRecycled() || (imageView = this.f179443h) == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setFullDirection(int i16) {
    }

    public void setIMMVideoViewCallback(h1 h1Var) {
        this.f179452t = h1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setIsShowBasicControls(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s is show seek bar[%b]", N(), Boolean.valueOf(z16));
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f179457y;
        if (z16) {
            q3Var.post(new l(this));
        } else {
            q3Var.post(new a(this));
        }
    }

    public abstract /* synthetic */ void setLoop(boolean z16);

    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setLoopCompletionCallback(j1 j1Var) {
        this.f179453u = j1Var;
    }

    public void setMute(boolean z16) {
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f179449q;
        if (w3Var != null) {
            w3Var.setMute(z16);
        }
    }

    public void setReporter(i1 i1Var) {
        this.Q = i1Var;
    }

    public abstract /* synthetic */ void setScaleType(k1 k1Var);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.pluginsdk.ui.l1
    public void setVideoFooterView(f1 f1Var) {
        if (!(f1Var instanceof View)) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f179440e, "%s set video footer view but is not view", N());
            return;
        }
        h();
        this.f179448p = f1Var;
        this.f179446n.addView((View) f1Var);
    }

    public void setVideoTotalTime(int i16) {
        f1 f1Var = this.f179448p;
        if (f1Var == null || f1Var.getVideoTotalTime() == i16) {
            return;
        }
        this.f179448p.setVideoTotalTime(i16);
    }

    public void stop() {
        int i16;
        int i17;
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s stop", N());
        F(600L, getReportIdkey() + 6, 1L, false);
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f179449q;
        if (w3Var != null) {
            w3Var.stop();
        }
        this.f179456x = false;
        this.B = -1;
        this.A = true;
        this.E = false;
        this.G = 0;
        this.F = 0;
        V();
        this.f179457y.postDelayed(new b(this), 10L);
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        i3 i3Var = this.R;
        i3Var.f180427c = jCurrentTimeMillis;
        if (i3Var.f180432h > 0) {
            if (w4.y(this.f179441f)) {
                i16 = 41;
                i17 = 45;
            } else if (w4.q(this.f179441f)) {
                i16 = 46;
                i17 = 50;
            } else if (w4.p(this.f179441f)) {
                i16 = 51;
                i17 = 55;
            } else if (w4.o(this.f179441f)) {
                i16 = 56;
                i17 = 60;
            }
            int iQ1 = x8.q1((Integer) ql3.f.u(i3Var.f180432h, new int[]{1, 2, 3, 4}, i16 + getReportIdkey(), i17 + getReportIdkey()));
            N();
            F(600L, iQ1, 1L, false);
        }
        if (i3Var.f180425a == 0) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i3Var.f180425a);
        stringBuffer.append(",");
        stringBuffer.append(i3Var.f180426b);
        stringBuffer.append(",");
        stringBuffer.append(i3Var.f180427c);
        stringBuffer.append(",");
        stringBuffer.append(i3Var.f180428d);
        stringBuffer.append(",");
        stringBuffer.append(i3Var.f180429e);
        stringBuffer.append(",");
        stringBuffer.append(i3Var.f180430f);
        stringBuffer.append(",");
        stringBuffer.append(i3Var.f180431g);
        stringBuffer.append(",");
        stringBuffer.append(i3Var.f180432h);
        stringBuffer.append(",");
        long j16 = i3Var.f180426b;
        stringBuffer.append(j16 > 0 ? j16 - i3Var.f180425a : 0L);
        stringBuffer.append(",");
        stringBuffer.append(i3Var.f180433i);
        stringBuffer.append(",");
        stringBuffer.append(i3Var.f180434j);
        stringBuffer.append(",");
        stringBuffer.append(i3Var.f180435k);
        stringBuffer.append(",");
        stringBuffer.append(i3Var.f180436l);
        stringBuffer.append(",");
        stringBuffer.append(i3Var.f180437m);
        stringBuffer.append(",");
        long j17 = i3Var.f180437m;
        long j18 = i3Var.f180425a;
        stringBuffer.append(j17 > j18 ? j17 - j18 : 0L);
        stringBuffer.append(",");
        stringBuffer.append(getPlayerType());
        stringBuffer.append(",");
        stringBuffer.append(getVideoSource());
        String string = stringBuffer.toString();
        com.tencent.mm.sdk.platformtools.m2.j(this.f179440e, "%s rpt video kv stat{%s}", N(), string);
        i1 i1Var = this.Q;
        if (i1Var != null) {
            i1Var.kvStat(14349, string);
        }
        i3Var.f180425a = 0L;
        i3Var.f180426b = 0L;
        i3Var.f180427c = 0L;
        i3Var.f180428d = 0L;
        i3Var.f180429e = 0L;
        i3Var.f180430f = 0L;
        i3Var.f180431g = 0L;
        i3Var.f180432h = 0;
        i3Var.f180433i = "";
        i3Var.f180434j = 0;
        i3Var.f180435k = 0;
        i3Var.f180436l = 0;
        i3Var.f180437m = 0L;
    }

    public oq3.e t() {
        return new h(this);
    }

    public boolean w(double d16, boolean z16, int i16) {
        return a(d16, z16);
    }

    public com.tencent.mm.pluginsdk.ui.tools.w3 y(Context context) {
        return null;
    }

    public AbstractVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f179439d = "VideoView.AbstractVideoView";
        this.f179440e = "MicroMsg.AbstractVideoView";
        this.f179442g = true;
        this.f179450r = 0;
        this.f179451s = false;
        this.f179454v = false;
        this.f179456x = false;
        this.f179457y = new d(this, Looper.getMainLooper());
        this.f179458z = 0;
        this.A = true;
        this.B = -1;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = 0L;
        this.G = 0;
        this.H = new com.tencent.mm.sdk.platformtools.e4(new e(this), true);
        this.I = new com.tencent.mm.sdk.platformtools.e4(new f(this), false);
        this.f179438J = new com.tencent.mm.sdk.platformtools.e4(new g(this), true);
        this.K = t();
        this.L = new i(this);
        this.M = false;
        this.N = new j(this);
        this.P = new k(this);
        this.Q = null;
        this.R = new i3();
        this.f179441f = context;
        K();
    }

    public AbstractVideoView(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16);
        this.f179439d = "VideoView.AbstractVideoView";
        this.f179440e = "MicroMsg.AbstractVideoView";
        this.f179442g = true;
        this.f179450r = 0;
        this.f179451s = false;
        this.f179454v = false;
        this.f179456x = false;
        this.f179457y = new d(this, Looper.getMainLooper());
        this.f179458z = 0;
        this.A = true;
        this.B = -1;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = 0L;
        this.G = 0;
        this.H = new com.tencent.mm.sdk.platformtools.e4(new e(this), true);
        this.I = new com.tencent.mm.sdk.platformtools.e4(new f(this), false);
        this.f179438J = new com.tencent.mm.sdk.platformtools.e4(new g(this), true);
        this.K = t();
        this.L = new i(this);
        this.M = false;
        this.N = new j(this);
        this.P = new k(this);
        this.Q = null;
        this.R = new i3();
        this.f179455w = i17;
        this.f179441f = context;
        K();
    }
}
