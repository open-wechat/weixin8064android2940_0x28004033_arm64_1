package com.tencent.mm.plugin.appbrand.jsapi.video.videoview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import c71.g1;
import c71.h1;
import c71.m1;
import c71.o1;
import c71.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.VideoPlayerSeekBar;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Objects;
import t71.a0;
import t71.b0;
import t71.c0;
import t71.d0;
import t71.e0;
import t71.f0;
import t71.o;
import t71.q;
import t71.r;
import t71.s;
import t71.t;
import t71.u;
import t71.v;
import t71.w;
import t71.x;
import t71.y;
import t71.z;

/* loaded from: classes14.dex */
public abstract class AbstractVideoView extends RelativeLayout implements o1, z, d0, b0, a0, c0 {
    public final e4 A;
    public boolean B;
    public final Runnable C;

    /* renamed from: d */
    public final Context f78763d;

    /* renamed from: e */
    public boolean f78764e;

    /* renamed from: f */
    public ImageView f78765f;

    /* renamed from: g */
    public RelativeLayout f78766g;

    /* renamed from: h */
    public ProgressBar f78767h;

    /* renamed from: i */
    public LinearLayout f78768i;

    /* renamed from: m */
    public VideoPlayerSeekBar f78769m;

    /* renamed from: n */
    public g1 f78770n;

    /* renamed from: o */
    public e0 f78771o;

    /* renamed from: p */
    public boolean f78772p;

    /* renamed from: q */
    public h1 f78773q;

    /* renamed from: r */
    public final q3 f78774r;

    /* renamed from: s */
    public int f78775s;

    /* renamed from: t */
    public boolean f78776t;

    /* renamed from: u */
    public int f78777u;

    /* renamed from: v */
    public int f78778v;

    /* renamed from: w */
    public boolean f78779w;

    /* renamed from: x */
    public s1 f78780x;

    /* renamed from: y */
    public final e4 f78781y;

    /* renamed from: z */
    public final e4 f78782z;

    public AbstractVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // c71.o1
    public boolean a(double d16, boolean z16) {
        e0 e0Var = this.f78771o;
        boolean z17 = (e0Var == null || x8.K0(e0Var.getVideoPath()) || !this.f78779w) ? false : true;
        int videoDurationSec = getVideoDurationSec();
        int i16 = (int) d16;
        if (videoDurationSec > 0 && d16 > videoDurationSec) {
            i16 = videoDurationSec;
        }
        e0 e0Var2 = this.f78771o;
        m2.o("MicroMsg.Video.AbstractVideoView", this.f78780x + " seek to [%d %s] seconds afterPlay[%b] isPrepared[%b] duration[%d] hadSetPath[%b]", Integer.valueOf(i16), Double.valueOf(d16), Boolean.valueOf(z16), Boolean.valueOf(z17), Integer.valueOf(videoDurationSec), Boolean.valueOf((e0Var2 == null || x8.K0(e0Var2.getVideoPath())) ? false : true));
        if (!z17) {
            this.f78777u = i16;
            this.f78776t = z16;
        } else if (this.f78771o != null) {
            o();
            r(i16);
            AbstractVideoTextureView abstractVideoTextureView = (AbstractVideoTextureView) this.f78771o;
            abstractVideoTextureView.k(i16 * 1000);
            abstractVideoTextureView.f78750n = z16;
            return z16;
        }
        return false;
    }

    public e0 b(Context context) {
        return null;
    }

    @Override // c71.o1
    public void c() {
        k("MicroMsg.Video.AbstractVideoView", "onUIDestroy", new Object[0]);
        stop();
        this.f78774r.removeCallbacksAndMessages(null);
        q();
        this.A.d();
    }

    @Override // c71.o1
    public void e() {
        boolean z16 = x8.f182599a;
        k("MicroMsg.Video.AbstractVideoView", "onUIPause %s", new c4());
        getCurrPosSec();
        this.f78772p = isPlaying();
        pause();
        q();
        this.f78764e = false;
    }

    @Override // c71.o1
    public boolean f(double d16) {
        return a(d16, isPlaying());
    }

    @Override // c71.o1
    public void g() {
        boolean z16 = x8.f182599a;
        k("MicroMsg.Video.AbstractVideoView", "onUIResume %s", new c4());
        this.f78764e = true;
    }

    @Override // c71.o1
    public int getCacheTimeSec() {
        return 0;
    }

    @Override // c71.o1
    public int getCurrPosMs() {
        e0 e0Var = this.f78771o;
        if (e0Var != null) {
            return e0Var.getCurrentPosition();
        }
        return 0;
    }

    @Override // c71.o1
    public int getCurrPosSec() {
        if (this.f78771o != null) {
            return Math.round((r0.getCurrentPosition() * 1.0f) / 1000.0f);
        }
        return 0;
    }

    public String getMediaId() {
        return "";
    }

    @Override // c71.o1
    public int getPlayerType() {
        return this.f78775s;
    }

    public String getSessionId() {
        return "";
    }

    @Override // c71.o1
    public int getVideoDurationSec() {
        if (this.f78771o != null) {
            return Math.round((r0.getDuration() * 1.0f) / 1000.0f);
        }
        return -1;
    }

    public int getVideoSource() {
        return 0;
    }

    @Override // c71.o1
    public abstract /* synthetic */ View getView();

    public void h() {
        q3 q3Var = this.f78774r;
        q3Var.removeCallbacks(this.C);
        q3Var.post(new w(this));
    }

    @Override // c71.o1
    public boolean isPlaying() {
        e0 e0Var = this.f78771o;
        if (e0Var != null) {
            return ((AbstractVideoTextureView) e0Var).c();
        }
        return false;
    }

    public final void k(String str, String str2, Object... objArr) {
        m2.j(str, this.f78780x + " " + str2, objArr);
    }

    public final void m(String str, String str2, Object... objArr) {
        m2.s(str, this.f78780x + " " + str2, objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0033 A[PHI: r1
  0x0033: PHI (r1v5 java.lang.String) = (r1v3 java.lang.String), (r1v3 java.lang.String), (r1v4 java.lang.String), (r1v4 java.lang.String) binds: [B:35:0x0031, B:38:0x0037, B:46:0x004f, B:43:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(int r9, int r10) {
        /*
            r8 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            int r2 = r8.f78778v
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2}
            java.lang.String r1 = "MicroMsg.Video.AbstractVideoView"
            java.lang.String r2 = "onError info [%d %d] errorCount[%d]"
            r8.m(r1, r2, r0)
            int r0 = r8.f78778v
            int r0 = r0 + 1
            r8.f78778v = r0
            if (r0 <= 0) goto L5e
            c71.h1 r2 = r8.f78773q
            if (r2 == 0) goto L57
            java.lang.String r3 = r8.getSessionId()
            java.lang.String r4 = r8.getMediaId()
            r0 = -1010(0xfffffffffffffc0e, float:NaN)
            java.lang.String r1 = "MEDIA_ERR_SRC_NOT_SUPPORTED"
            if (r9 != r0) goto L35
        L33:
            r5 = r1
            goto L52
        L35:
            r0 = -1007(0xfffffffffffffc11, float:NaN)
            if (r9 != r0) goto L3a
            goto L33
        L3a:
            r0 = -1004(0xfffffffffffffc14, float:NaN)
            java.lang.String r1 = "MEDIA_ERR_NETWORK"
            java.lang.String r5 = "MEDIA_ERR_DECODE"
            android.content.Context r6 = r8.f78763d
            if (r9 != r0) goto L4b
            boolean r0 = com.tencent.mm.sdk.platformtools.w4.s(r6)
            if (r0 != 0) goto L52
            goto L33
        L4b:
            boolean r0 = com.tencent.mm.sdk.platformtools.w4.s(r6)
            if (r0 != 0) goto L52
            goto L33
        L52:
            r6 = r9
            r7 = r10
            r2.M(r3, r4, r5, r6, r7)
        L57:
            r8.stop()
            r8.h()
            goto L91
        L5e:
            int r9 = r8.getCurrPosSec()
            int r10 = r8.f78777u
            r0 = -1
            if (r10 != r0) goto L68
            r10 = r9
        L68:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            int r2 = r8.f78777u
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r0, r2, r9}
            java.lang.String r0 = "onError now, try to start again. currPlaySec[%d] seekTimeWhenPrepared[%d] currPosSec[%d]"
            r8.k(r1, r0, r9)
            r8.stop()
            r8.o()
            com.tencent.mm.sdk.platformtools.q3 r9 = r8.f78774r
            t71.p r0 = new t71.p
            r0.<init>(r8, r10)
            r1 = 200(0xc8, double:9.9E-322)
            r9.postDelayed(r0, r1)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView.n(int, int):void");
    }

    public void o() {
        q3 q3Var = this.f78774r;
        Runnable runnable = this.C;
        q3Var.removeCallbacks(runnable);
        q3Var.postDelayed(runnable, 500L);
    }

    @Override // t71.z
    public void onCompletion() {
        k("MicroMsg.Video.AbstractVideoView", "onCompletion, curMs %d, duration %d", Integer.valueOf(getCurrPosSec()), Integer.valueOf(getVideoDurationSec()));
        r(getVideoDurationSec());
        h();
        q();
        h1 h1Var = this.f78773q;
        if (h1Var != null) {
            h1Var.F(getSessionId(), getMediaId());
        }
    }

    public void p(boolean z16) {
        Objects.toString(this.f78780x);
        this.f78781y.c(500L, 500L);
    }

    @Override // c71.o1
    public boolean pause() {
        k("MicroMsg.Video.AbstractVideoView", "pause", new Object[0]);
        if (this.f78771o == null) {
            return false;
        }
        s(false);
        ((AbstractVideoTextureView) this.f78771o).i();
        q();
        h1 h1Var = this.f78773q;
        if (h1Var != null) {
            h1Var.h(getSessionId(), getMediaId());
        }
        return true;
    }

    @Override // c71.o1
    public boolean play() {
        if (!this.f78764e) {
            boolean z16 = x8.f182599a;
            m("MicroMsg.Video.AbstractVideoView", "ui on pause now, why u call me to play? [%s]", new c4());
            return false;
        }
        e0 e0Var = this.f78771o;
        if (e0Var == null) {
            return false;
        }
        boolean zL = ((AbstractVideoTextureView) e0Var).l();
        k("MicroMsg.Video.AbstractVideoView", "video play [%b] isPlayOnUiPause[%b]", Boolean.valueOf(zL), Boolean.valueOf(this.f78772p));
        s(zL);
        if (zL) {
            this.f78772p = false;
            p(false);
            h1 h1Var = this.f78773q;
            if (h1Var != null) {
                h1Var.k(getSessionId(), getMediaId());
            }
        }
        return zL;
    }

    public void q() {
        this.f78781y.d();
        this.f78782z.d();
    }

    public void r(int i16) {
        g1 g1Var = this.f78770n;
        if (g1Var != null) {
            ((VideoPlayerSeekBar) g1Var).a(i16);
        }
    }

    public final void s(boolean z16) {
        g1 g1Var = this.f78770n;
        if (g1Var != null) {
            ((VideoPlayerSeekBar) g1Var).setIsPlay(z16);
        }
    }

    @Override // c71.o1
    public void setCover(Bitmap bitmap) {
        ImageView imageView;
        k("MicroMsg.Video.AbstractVideoView", "set cover", new Object[0]);
        if (bitmap == null || bitmap.isRecycled() || (imageView = this.f78765f) == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }

    @Override // c71.o1
    public void setFullDirection(int i16) {
    }

    @Override // c71.o1
    public void setIMMVideoViewCallback(h1 h1Var) {
        this.f78773q = h1Var;
    }

    @Override // c71.o1
    public void setIsShowBasicControls(boolean z16) {
        k("MicroMsg.Video.AbstractVideoView", "is show seek bar[%b]", Boolean.valueOf(z16));
        q3 q3Var = this.f78774r;
        if (z16) {
            q3Var.post(new x(this));
        } else {
            q3Var.post(new y(this));
        }
    }

    @Override // c71.o1
    public void setMinBufferDuration(long j16) {
        e0 e0Var = this.f78771o;
        if (e0Var != null) {
            e0Var.setMinBufferDuration(j16);
        }
    }

    @Override // c71.o1
    public void setMute(boolean z16) {
        e0 e0Var = this.f78771o;
        if (e0Var != null) {
            e0Var.setMute(z16);
        }
    }

    @Override // c71.o1
    public abstract /* synthetic */ void setScaleType(m1 m1Var);

    @Override // c71.o1
    public void setVideoContext(s1 s1Var) {
        this.f78780x = s1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c71.o1
    public void setVideoFooterView(g1 g1Var) {
        if (!(g1Var instanceof View)) {
            m("MicroMsg.Video.AbstractVideoView", "set video footer view but is not view", new Object[0]);
            return;
        }
        Object obj = this.f78770n;
        if (obj != null) {
            this.f78768i.removeView((View) obj);
        }
        this.f78770n = g1Var;
        this.f78768i.addView((View) g1Var);
    }

    @Override // c71.o1
    public abstract /* synthetic */ void setVideoSource(int i16);

    public void setVideoTotalTime(int i16) {
        g1 g1Var = this.f78770n;
        if (g1Var == null || g1Var.getVideoTotalTime() == i16) {
            return;
        }
        this.f78770n.setVideoTotalTime(i16);
    }

    @Override // c71.o1
    public void stop() {
        SurfaceTexture surfaceTexture;
        k("MicroMsg.Video.AbstractVideoView", "stop", new Object[0]);
        e0 e0Var = this.f78771o;
        if (e0Var != null) {
            AbstractVideoTextureView abstractVideoTextureView = (AbstractVideoTextureView) e0Var;
            long j16 = abstractVideoTextureView.f78757u;
            long j17 = j16 > 0 ? j16 - abstractVideoTextureView.f78756t : 2147483647L;
            long jI1 = x8.i1() - abstractVideoTextureView.f78756t;
            if (((int) (j17 > jI1 ? jI1 : j17)) * 1000 > abstractVideoTextureView.getDuration()) {
                abstractVideoTextureView.getDuration();
            }
            abstractVideoTextureView.e("stop : dur:%d stop:%d comp:%d", Integer.valueOf(abstractVideoTextureView.getDuration()), Long.valueOf(jI1), Long.valueOf(j17));
            if (abstractVideoTextureView.f78751o != null) {
                abstractVideoTextureView.getDuration();
            }
            abstractVideoTextureView.j();
            f0 f0Var = abstractVideoTextureView.N;
            f0Var.f361965d = 0;
            f0Var.f361964c = 0;
            f0Var.f361967f = 0;
            f0Var.f361966e = 0;
            f0Var.f361969h = 0;
            f0Var.f361968g = 0;
            try {
                if (abstractVideoTextureView.f78745f != null && abstractVideoTextureView.f78747h && (surfaceTexture = abstractVideoTextureView.getSurfaceTexture()) != null) {
                    abstractVideoTextureView.e("releaseSurface", new Object[0]);
                    abstractVideoTextureView.a(surfaceTexture);
                }
            } catch (Exception e16) {
                abstractVideoTextureView.f(e16, "release surface", new Object[0]);
            }
            abstractVideoTextureView.f78743d = "";
            abstractVideoTextureView.f78758v = 0;
            abstractVideoTextureView.f78747h = false;
            abstractVideoTextureView.f78750n = false;
            abstractVideoTextureView.G = 0L;
        }
        this.f78777u = -1;
        this.f78776t = true;
        this.f78779w = false;
        q();
        this.f78774r.postDelayed(new o(this), 10L);
    }

    public AbstractVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f78764e = true;
        this.f78772p = false;
        this.f78774r = new q3(Looper.getMainLooper());
        this.f78775s = 0;
        this.f78776t = true;
        this.f78777u = -1;
        this.f78778v = 0;
        this.f78779w = false;
        this.f78780x = null;
        this.f78781y = new e4(new q(this), true);
        this.f78782z = new e4(new r(this), false);
        this.A = new e4(new s(this), true);
        t tVar = new t(this);
        u uVar = new u(this);
        this.B = false;
        this.C = new v(this);
        this.f78763d = context;
        k("MicroMsg.Video.AbstractVideoView", "init abstract video view", new Object[0]);
        LayoutInflater.from(context).inflate(R.layout.e1, this);
        this.f78765f = (ImageView) findViewById(R.id.p0l);
        this.f78766g = (RelativeLayout) findViewById(R.id.p06);
        this.f78767h = (ProgressBar) findViewById(R.id.ozc);
        this.f78768i = (LinearLayout) findViewById(R.id.oz2);
        VideoPlayerSeekBar videoPlayerSeekBar = (VideoPlayerSeekBar) findViewById(R.id.ozz);
        this.f78769m = videoPlayerSeekBar;
        this.f78770n = videoPlayerSeekBar;
        if (videoPlayerSeekBar != null) {
            videoPlayerSeekBar.setIplaySeekCallback(tVar);
            this.f78769m.setOnClickListener(uVar);
        }
        e0 e0VarB = b(context);
        this.f78771o = e0VarB;
        e0VarB.setVideoCallback(this);
        this.f78771o.setOnSeekCompleteCallback(this);
        this.f78771o.setOnInfoCallback(this);
        this.f78771o.setOnSurfaceCallback(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        this.f78766g.addView((View) this.f78771o, 0, layoutParams);
    }
}
