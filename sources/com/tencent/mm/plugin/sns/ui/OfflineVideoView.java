package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.tools.VideoTextureView;
import com.tencent.mm.pointers.PString;

/* loaded from: classes4.dex */
public class OfflineVideoView extends RelativeLayout implements com.tencent.mm.pluginsdk.ui.tools.r3 {

    /* renamed from: d */
    public int f156675d;

    /* renamed from: e */
    public final Context f156676e;

    /* renamed from: f */
    public g7 f156677f;

    /* renamed from: g */
    public RelativeLayout f156678g;

    /* renamed from: h */
    public ImageView f156679h;

    /* renamed from: i */
    public com.tencent.mm.pluginsdk.ui.tools.w3 f156680i;

    /* renamed from: m */
    public ProgressBar f156681m;

    /* renamed from: n */
    public boolean f156682n;

    /* renamed from: o */
    public boolean f156683o;

    /* renamed from: p */
    public boolean f156684p;

    /* renamed from: q */
    public boolean f156685q;

    /* renamed from: r */
    public int f156686r;

    /* renamed from: s */
    public int f156687s;

    /* renamed from: t */
    public int f156688t;

    /* renamed from: u */
    public final com.tencent.mm.sdk.platformtools.q3 f156689u;

    /* renamed from: v */
    public int f156690v;

    /* renamed from: w */
    public boolean f156691w;

    /* renamed from: x */
    public final com.tencent.mm.sdk.platformtools.e4 f156692x;

    /* renamed from: y */
    public final com.tencent.mm.pluginsdk.ui.tools.v3 f156693y;

    public OfflineVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static /* synthetic */ com.tencent.mm.pluginsdk.ui.tools.w3 a(OfflineVideoView offlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = offlineVideoView.f156680i;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        return w3Var;
    }

    public static /* synthetic */ RelativeLayout b(OfflineVideoView offlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        RelativeLayout relativeLayout = offlineVideoView.f156678g;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        return relativeLayout;
    }

    public static /* synthetic */ ProgressBar c(OfflineVideoView offlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        ProgressBar progressBar = offlineVideoView.f156681m;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        return progressBar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        SnsMethodCalculate.markEndTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("clearTimer", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        this.f156692x.d();
        SnsMethodCalculate.markEndTimeMs("clearTimer", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void e(String str) {
        SnsMethodCalculate.markStartTimeMs("freshThumbImage", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("freshThumbImage", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        } else {
            this.f156689u.post(new z6(this, str));
            SnsMethodCalculate.markEndTimeMs("freshThumbImage", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        }
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        this.f156689u.post(new d7(this));
        SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public boolean g() {
        SnsMethodCalculate.markStartTimeMs("isPlayerPlaying", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f156680i;
        if (!(w3Var instanceof VideoPlayerTextureView)) {
            boolean zH = h();
            SnsMethodCalculate.markEndTimeMs("isPlayerPlaying", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
            return zH;
        }
        VideoPlayerTextureView videoPlayerTextureView = (VideoPlayerTextureView) w3Var;
        boolean z16 = (videoPlayerTextureView.f181015t != null && !videoPlayerTextureView.E) && h();
        SnsMethodCalculate.markEndTimeMs("isPlayerPlaying", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        return z16;
    }

    public int getCurrentPosition() {
        SnsMethodCalculate.markStartTimeMs("getCurrentPosition", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f156680i;
        if (w3Var == null) {
            SnsMethodCalculate.markEndTimeMs("getCurrentPosition", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
            return 0;
        }
        int currentPosition = w3Var.getCurrentPosition() / 1000;
        SnsMethodCalculate.markEndTimeMs("getCurrentPosition", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        return currentPosition;
    }

    public int getCurrentPositionMs() {
        SnsMethodCalculate.markStartTimeMs("getCurrentPositionMs", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f156680i;
        if (w3Var == null) {
            SnsMethodCalculate.markEndTimeMs("getCurrentPositionMs", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
            return 0;
        }
        int currentPosition = w3Var.getCurrentPosition();
        SnsMethodCalculate.markEndTimeMs("getCurrentPositionMs", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        return currentPosition;
    }

    public int getDurationMs() {
        SnsMethodCalculate.markStartTimeMs("getDurationMs", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f156680i;
        if (w3Var == null) {
            SnsMethodCalculate.markEndTimeMs("getDurationMs", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
            return 0;
        }
        int duration = w3Var.getDuration();
        SnsMethodCalculate.markEndTimeMs("getDurationMs", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        return duration;
    }

    public View getInnerVideoView() {
        SnsMethodCalculate.markStartTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        Object obj = this.f156680i;
        if (!(obj instanceof View)) {
            SnsMethodCalculate.markEndTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
            return null;
        }
        View view = (View) obj;
        SnsMethodCalculate.markEndTimeMs("getInnerVideoView", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        return view;
    }

    public int getTimerInterval() {
        SnsMethodCalculate.markStartTimeMs("getTimerInterval", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        int i16 = this.f156690v;
        SnsMethodCalculate.markEndTimeMs("getTimerInterval", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        return i16;
    }

    public String getVideoPath() {
        SnsMethodCalculate.markStartTimeMs("getVideoPath", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f156680i;
        if (w3Var == null) {
            SnsMethodCalculate.markEndTimeMs("getVideoPath", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
            return "";
        }
        String f164603m = w3Var.getF164603m();
        SnsMethodCalculate.markEndTimeMs("getVideoPath", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        return f164603m;
    }

    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f156680i;
        boolean zIsPlaying = w3Var != null ? w3Var.isPlaying() : false;
        SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        return zIsPlaying;
    }

    public void i() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        hashCode();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        SnsMethodCalculate.markStartTimeMs("unInit", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d logic unInit", Integer.valueOf(hashCode()));
        this.f156689u.removeCallbacksAndMessages(null);
        d();
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f156680i;
        if (w3Var != null) {
            w3Var.stop();
        }
        SnsMethodCalculate.markEndTimeMs("unInit", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void j(String str) {
        SnsMethodCalculate.markStartTimeMs("prepareVideo", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d prepare video  filePath %s", Integer.valueOf(hashCode()), str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OfflineVideoView", "%d prepare video but filepath is null.", Integer.valueOf(hashCode()));
            SnsMethodCalculate.markEndTimeMs("prepareVideo", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
            return;
        }
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f156680i;
        if (w3Var != null) {
            w3Var.setOneTimeVideoTextureUpdateCallback(this.f156693y);
            this.f156680i.setVideoPath(str);
        }
        SnsMethodCalculate.markEndTimeMs("prepareVideo", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void k(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("seek", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d seek second %d afterSeekPlay %b", Integer.valueOf(hashCode()), Integer.valueOf(i16), Boolean.valueOf(z16));
        f();
        this.f156680i.a(i16, z16);
        n();
        SnsMethodCalculate.markEndTimeMs("seek", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void l() {
        SnsMethodCalculate.markStartTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        this.f156689u.post(new c7(this));
        SnsMethodCalculate.markEndTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void m() {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d start curPos [%d], duration [%d]", Integer.valueOf(hashCode()), Integer.valueOf(this.f156680i.getCurrentPosition()), Integer.valueOf(this.f156680i.getDuration()));
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f156680i.getF164603m())) {
            if (this.f156680i.getCurrentPosition() >= this.f156680i.getDuration()) {
                this.f156680i.a(0.0d, true);
                g7 g7Var = this.f156677f;
                if (g7Var != null) {
                    g7Var.d(this.f156688t);
                }
            } else {
                this.f156680i.start();
            }
            n();
        }
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void n() {
        SnsMethodCalculate.markStartTimeMs("startTimer", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f156692x;
        long j16 = this.f156690v;
        e4Var.c(j16, j16);
        SnsMethodCalculate.markEndTimeMs("startTimer", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void o(boolean z16, float f16) {
        SnsMethodCalculate.markStartTimeMs("switchVideoModel", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        this.f156689u.post(new b7(this, z16, f16));
        SnsMethodCalculate.markEndTimeMs("switchVideoModel", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d on completion", Integer.valueOf(hashCode()));
        g7 g7Var = this.f156677f;
        if (g7Var != null) {
            g7Var.onCompletion();
        } else if (eo.h.b(18) || !this.f156682n) {
            k(0, true);
        } else {
            com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f156680i;
            if (w3Var != null) {
                String f164603m = w3Var.getF164603m();
                this.f156680i.stop();
                j(f164603m);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OfflineVideoView", "%d on play video error what %d extra %d isMMVideoPlayer %b errorCount %d", Integer.valueOf(hashCode()), Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(this.f156682n), Integer.valueOf(this.f156687s));
        this.f156687s++;
        String f164603m = this.f156680i.getF164603m();
        this.f156680i.stop();
        this.f156683o = true;
        o(false, 0.0f);
        int i18 = 3;
        if (this.f156687s <= 3) {
            this.f156689u.postDelayed(new a7(this, f164603m), 200L);
        } else {
            try {
                long jL = -1;
                if (com.tencent.mm.sdk.platformtools.x8.K0(f164603m)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OfflineVideoView", "onError, filepath==null", null);
                } else if (com.tencent.mm.vfs.w6.k(f164603m)) {
                    jL = com.tencent.mm.vfs.w6.l(f164603m);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "onError, fileLen=" + jL + ", delRet=" + com.tencent.mm.vfs.w6.h(f164603m), null);
                    i18 = 1;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OfflineVideoView", "onError, file not exists", null);
                    i18 = 2;
                }
                if (!this.f156691w) {
                    pw3.d0.a("offline_video_error2", this.f156682n ? "1" : "0", i18, (int) jL, getClass().getSimpleName());
                    this.f156691w = true;
                }
                int i19 = this.f156675d;
                if (i19 == 1) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1579, 9);
                } else if (i19 == 2) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1579, 16);
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OfflineVideoView", "onError, exp=" + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        SnsMethodCalculate.markStartTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        o(true, 0.0f);
        this.f156683o = false;
        f();
        this.f156688t = this.f156680i.getDuration() / 1000;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d on prepared. shouldPlayWhenPrepared [%b] shouldSeekTimeWhenPrepared[%d]", Integer.valueOf(hashCode()), Boolean.valueOf(this.f156685q), Integer.valueOf(this.f156686r));
        if (this.f156685q) {
            int i16 = this.f156686r;
            if (i16 <= 0) {
                this.f156680i.start();
            } else {
                k(i16, true);
            }
            n();
            g7 g7Var = this.f156677f;
            if (g7Var != null) {
                g7Var.d(this.f156688t);
            }
        } else {
            int i17 = this.f156686r;
            if (i17 <= 0) {
                i17 = 0;
            }
            k(i17, false);
        }
        this.f156686r = -1;
        SnsMethodCalculate.markEndTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onPlayTime", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        SnsMethodCalculate.markEndTimeMs("onPlayTime", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        return 0;
    }

    public void q() {
        SnsMethodCalculate.markStartTimeMs("toggleVideo", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        if (this.f156677f != null) {
            PString pString = new PString();
            PString pString2 = new PString();
            if (this.f156677f.e(pString, pString2)) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(pString2.value)) {
                    e(pString2.value);
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(pString.value)) {
                    j(pString.value);
                }
            } else {
                l();
                o(false, 0.0f);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OfflineVideoView", "%d toggle video but video callback is null", Integer.valueOf(hashCode()));
        }
        SnsMethodCalculate.markEndTimeMs("toggleVideo", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void r() {
        SnsMethodCalculate.markStartTimeMs("uiTouchPause", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d pause", Integer.valueOf(hashCode()));
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d on pause %s ", numValueOf, new com.tencent.mm.sdk.platformtools.c4());
        this.f156685q = false;
        if (this.f156680i.isPlaying()) {
            this.f156686r = this.f156680i.getCurrentPosition();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d pause play", Integer.valueOf(hashCode()));
            this.f156680i.pause();
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        f();
        d();
        SnsMethodCalculate.markEndTimeMs("uiTouchPause", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void s(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("uiTouchSeek", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d ui touch seek second %d afterSeekPlay %b", Integer.valueOf(hashCode()), Integer.valueOf(i16), Boolean.valueOf(z16));
        k(i16, z16);
        n();
        SnsMethodCalculate.markEndTimeMs("uiTouchSeek", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void setMute(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setMute", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        this.f156680i.setMute(z16);
        SnsMethodCalculate.markEndTimeMs("setMute", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void setOnSeekCompleteCallback(com.tencent.mm.pluginsdk.ui.tools.t3 t3Var) {
        SnsMethodCalculate.markStartTimeMs("setOnSeekCompleteCallback", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f156680i;
        if (w3Var != null) {
            w3Var.setOnSeekCompleteCallback(t3Var);
        }
        SnsMethodCalculate.markEndTimeMs("setOnSeekCompleteCallback", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void setSource(int i16) {
        SnsMethodCalculate.markStartTimeMs("setSource", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        this.f156675d = i16;
        SnsMethodCalculate.markEndTimeMs("setSource", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void setTimerInterval(int i16) {
        SnsMethodCalculate.markStartTimeMs("setTimerInterval", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        if (i16 < 200) {
            i16 = 200;
        }
        this.f156690v = i16;
        SnsMethodCalculate.markEndTimeMs("setTimerInterval", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void setVideoCallback(g7 g7Var) {
        SnsMethodCalculate.markStartTimeMs("setVideoCallback", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        this.f156677f = g7Var;
        SnsMethodCalculate.markEndTimeMs("setVideoCallback", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public void t(int i16) {
        SnsMethodCalculate.markStartTimeMs("updateVideoUI", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        g7 g7Var = this.f156677f;
        if (g7Var != null) {
            g7Var.c(i16);
        }
        SnsMethodCalculate.markEndTimeMs("updateVideoUI", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }

    public OfflineVideoView(Context context, AttributeSet attributeSet, int i16) {
        boolean z16;
        super(context, attributeSet, i16);
        this.f156675d = 0;
        this.f156676e = null;
        this.f156683o = false;
        this.f156684p = false;
        this.f156685q = true;
        this.f156686r = -1;
        this.f156687s = 0;
        this.f156688t = 0;
        this.f156689u = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f156690v = 1000;
        this.f156691w = false;
        this.f156692x = new com.tencent.mm.sdk.platformtools.e4(new e7(this), true);
        this.f156693y = new f7(this);
        this.f156676e = context;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d ui init view.", Integer.valueOf(hashCode()));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        SnsMethodCalculate.markStartTimeMs("layoutId", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        SnsMethodCalculate.markEndTimeMs("layoutId", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        layoutInflaterFrom.inflate(R.layout.cuy, this);
        this.f156679h = (ImageView) findViewById(R.id.p0l);
        this.f156678g = (RelativeLayout) findViewById(R.id.p06);
        this.f156681m = (ProgressBar) findViewById(R.id.ozc);
        SnsMethodCalculate.markStartTimeMs("checkCanUseMMVideoPlayer", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        if (eo.h.a(18)) {
            SnsMethodCalculate.markEndTimeMs("checkCanUseMMVideoPlayer", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
            z16 = false;
        } else {
            SnsMethodCalculate.markEndTimeMs("checkCanUseMMVideoPlayer", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
            z16 = true;
        }
        if (z16) {
            this.f156682n = true;
            this.f156680i = new VideoPlayerTextureView(context, null);
        } else {
            this.f156682n = false;
            this.f156680i = new VideoTextureView(context, null);
        }
        this.f156680i.setVideoCallback(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        this.f156678g.addView((View) this.f156680i, layoutParams);
        o(false, 0.0f);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
    }
}
