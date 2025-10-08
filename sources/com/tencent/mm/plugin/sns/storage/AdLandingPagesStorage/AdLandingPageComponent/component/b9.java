package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdLandingVideoWrapper;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar;
import com.tencent.thumbplayer.api.ITPPlayer;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class b9 extends j8 implements com.tencent.mm.pluginsdk.ui.h1, oq3.e, View.OnTouchListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, View.OnClickListener, com.tencent.mm.pluginsdk.ui.j1 {
    public ImageView A;
    public int A1;
    public ProgressBar B;
    public View B1;
    public boolean C;
    public View D;
    public ImageView E;
    public final Context F;
    public final com.tencent.mm.sdk.platformtools.q3 G;
    public final Runnable H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f155350J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean P;
    public int Q;
    public long R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public da X;
    public final View.OnClickListener Y;
    public final View.OnClickListener Z;

    /* renamed from: l1, reason: collision with root package name */
    public View f155351l1;

    /* renamed from: p0, reason: collision with root package name */
    public final View.OnClickListener f155352p0;

    /* renamed from: p1, reason: collision with root package name */
    public int f155353p1;

    /* renamed from: q1, reason: collision with root package name */
    public final GestureDetector f155354q1;

    /* renamed from: r1, reason: collision with root package name */
    public final Runnable f155355r1;

    /* renamed from: s1, reason: collision with root package name */
    public volatile boolean f155356s1;

    /* renamed from: t1, reason: collision with root package name */
    public volatile boolean f155357t1;

    /* renamed from: u1, reason: collision with root package name */
    public volatile int f155358u1;

    /* renamed from: v1, reason: collision with root package name */
    public int f155359v1;

    /* renamed from: w1, reason: collision with root package name */
    public int f155360w1;

    /* renamed from: x, reason: collision with root package name */
    public AdLandingVideoWrapper f155361x;

    /* renamed from: x0, reason: collision with root package name */
    public final View.OnClickListener f155362x0;

    /* renamed from: x1, reason: collision with root package name */
    public a9 f155363x1;

    /* renamed from: y, reason: collision with root package name */
    public VideoPlayerSeekBar f155364y;

    /* renamed from: y0, reason: collision with root package name */
    public ImageView f155365y0;

    /* renamed from: y1, reason: collision with root package name */
    public long f155366y1;

    /* renamed from: z, reason: collision with root package name */
    public ImageView f155367z;

    /* renamed from: z1, reason: collision with root package name */
    public long f155368z1;

    public b9(Context context, nx3.u0 u0Var, ViewGroup viewGroup) {
        super(context, u0Var, viewGroup);
        this.I = false;
        this.f155350J = true;
        this.K = true;
        this.L = false;
        this.M = true;
        this.N = false;
        this.P = false;
        this.Q = 0;
        this.R = 0L;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = null;
        SnsMethodCalculate.markStartTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        u8 u8Var = new u8(this);
        SnsMethodCalculate.markEndTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        this.Y = u8Var;
        SnsMethodCalculate.markStartTimeMs("createVoiceTypeClickListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        v8 v8Var = new v8(this);
        SnsMethodCalculate.markEndTimeMs("createVoiceTypeClickListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        this.Z = v8Var;
        SnsMethodCalculate.markStartTimeMs("createVideoStatusClickListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        x8 x8Var = new x8(this);
        SnsMethodCalculate.markEndTimeMs("createVideoStatusClickListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        this.f155352p0 = x8Var;
        SnsMethodCalculate.markStartTimeMs("createVideoViewClickListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        y8 y8Var = new y8(this);
        SnsMethodCalculate.markEndTimeMs("createVideoViewClickListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        this.f155362x0 = y8Var;
        this.f155356s1 = false;
        this.f155357t1 = false;
        this.f155358u1 = 0;
        this.f155359v1 = 0;
        this.f155360w1 = 0;
        this.f155366y1 = 0L;
        this.F = context;
        this.G = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        try {
            this.f155354q1 = new GestureDetector(this);
            this.f155355r1 = new o8(this);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 5);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", th6.toString(), null);
        }
        this.H = new p8(this);
        q8 q8Var = new q8(this, context);
        SnsMethodCalculate.markStartTimeMs("setAdLandingPageStreamVideoComponentEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        this.X = q8Var;
        SnsMethodCalculate.markEndTimeMs("setAdLandingPageStreamVideoComponentEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    public static /* synthetic */ void W(b9 b9Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        b9Var.f0(z16);
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    public static /* synthetic */ AdLandingVideoWrapper X(b9 b9Var) {
        SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        AdLandingVideoWrapper adLandingVideoWrapper = b9Var.f155361x;
        SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return adLandingVideoWrapper;
    }

    public static /* synthetic */ View Y(b9 b9Var) {
        SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        View view = b9Var.B1;
        SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return view;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        if (!super.B(jSONObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
            return false;
        }
        try {
            jSONObject.put("streamVideoDuraion", this.f155361x.getVideoDurationSec() * 1000);
            jSONObject.put("playTimeInterval", this.S);
            jSONObject.put("playCount", this.T);
            jSONObject.put("playCompletedCount", this.U);
            jSONObject.put("clickFullscreenBtnCount", this.f155360w1);
            jSONObject.put("doubleClickCount", this.f155359v1);
            jSONObject.put("clickPlayControlCount", this.V);
            jSONObject.put("clickVoiceControlCount", this.W);
            jSONObject.put("isAutoPlay", this.N ? "1" : "0");
            String strA = com.tencent.mm.sdk.platformtools.z2.a(b0().streamVideoThumb);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("urlMd5", strA);
            jSONObject2.put("needDownload", 1);
            jSONObject.put("thumbUrlInfo", jSONObject2);
            String strA2 = com.tencent.mm.sdk.platformtools.z2.a(b0().F);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("urlMd5", strA2);
            jSONObject3.put("needDownload", 1);
            jSONObject.put("streamVideoUrlInfo", jSONObject3);
            if (this.f155363x1 != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("cid", this.f155363x1.f155328d);
                jSONObject4.put(gl.m.COL_EXPOSURECOUNT, this.f155363x1.f155329e);
                jSONObject4.put("stayTime", this.f155363x1.f155330f);
                jSONObject4.put("clickCount", this.f155363x1.f155331g);
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(gl.m.COL_EXPOSURECOUNT, this.f155363x1.f155325a);
                jSONObject5.put("stayTime", this.f155363x1.f155326b);
                jSONObject5.put("clickCount", this.f155363x1.f155327c);
                jSONObject5.put("btnInfo", jSONObject4);
                jSONObject.put("fullVideoFloatBarInfo", jSONObject5);
            }
            nr3.p3.a(62, s(), u(), this.S, "MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent");
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
            return true;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
            return false;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoEnded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent", "onVideoEnded", null);
        this.U++;
        f0(true);
        this.f155361x.m();
        if (this.R != 0) {
            this.S = (int) (this.S + (System.currentTimeMillis() - this.R));
            this.R = 0L;
        }
        this.Q = 5;
        this.f155361x.e();
        SnsMethodCalculate.markEndTimeMs("onVideoEnded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // nx3.b, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void G() {
        SnsMethodCalculate.markStartTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        super.G();
        int iR = r();
        int height = v().getHeight();
        if (iR == 0 || height == 0) {
            this.f155361x.setNeedPause(true);
            SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
            return;
        }
        if (iR < 0) {
            this.f155361x.setNeedPause(true);
            SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
            return;
        }
        if (iR < height * 0.5f) {
            this.M = false;
            this.L = false;
            this.f155361x.setNeedPause(true);
            d0(false);
            if (this.Q == 1) {
                this.Q = 2;
            }
        } else {
            if (this.L && !this.M) {
                SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
                return;
            }
            this.f155361x.setNeedPause(false);
            this.M = false;
            this.L = true;
            if (this.Q == 6) {
                if (this.f155356s1) {
                    this.Q = 1;
                    if (this.E.getVisibility() == 0) {
                        this.E.setVisibility(8);
                    }
                } else {
                    this.Q = 4;
                }
                SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
                return;
            }
            this.A.setVisibility(0);
            boolean z16 = this.K;
            if (!z16 || (z16 && c0())) {
                f0(true);
                com.tencent.mm.sdk.platformtools.x3.i(new m8(this), 3000L);
            }
            if (this.K) {
                if (!c0()) {
                    this.E.setVisibility(0);
                    this.N = false;
                    this.K = false;
                    SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
                    return;
                }
                this.N = true;
                this.K = false;
            }
            int i16 = this.Q;
            if (i16 == 0) {
                if (c0()) {
                    if (this.f155350J) {
                        N();
                    } else {
                        T();
                    }
                    this.Q = 1;
                    h0();
                }
            } else if (i16 == 2) {
                if (this.f155350J) {
                    N();
                } else {
                    T();
                }
                h0();
                this.Q = 1;
            } else if (i16 == 3) {
                if (this.f155350J) {
                    N();
                } else {
                    T();
                }
                h0();
            }
        }
        SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // nx3.b, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        super.H();
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        SnsMethodCalculate.markStartTimeMs("onVideoWaiting", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        this.f155357t1 = true;
        this.f155368z1 = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent", "mediaId = " + str2 + ", start loading", null);
        SnsMethodCalculate.markEndTimeMs("onVideoWaiting", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // nx3.b, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        super.I();
        try {
            this.f155361x.m();
            com.tencent.mm.sdk.platformtools.q3 q3Var = this.G;
            q3Var.removeCallbacks(this.H);
            q3Var.removeCallbacks(this.f155355r1);
            a0();
            pw3.d0.a("landing_page_video_comp_loading_time", String.valueOf(this.A1), 1, 0, "");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", th6.toString(), null);
        }
        this.f155361x.c();
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markEndTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // nx3.b, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        super.K();
        this.f155361x.setNeedPause(true);
        d0(false);
        if (!this.L && !this.M) {
            SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
            return;
        }
        this.M = false;
        this.L = false;
        if (this.Q == 1) {
            this.Q = 2;
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent", "online play error, %s", str3);
        this.P = true;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1579, 17);
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // nx3.b
    public void N() {
        SnsMethodCalculate.markStartTimeMs("closeVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markStartTimeMs("closeVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        this.f315110s = false;
        SnsMethodCalculate.markEndTimeMs("closeVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        ImageView imageView = this.f155367z;
        if (imageView != null) {
            imageView.setImageDrawable(is4.a.i(this.F, R.raw.icon_volume_off));
        }
        this.f155361x.setMute(true);
        this.f155350J = true;
        SnsMethodCalculate.markEndTimeMs("closeVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // nx3.b
    public boolean S() {
        SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        boolean zIsPlaying = this.f155361x.isPlaying();
        SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return zIsPlaying;
    }

    @Override // nx3.b
    public void T() {
        SnsMethodCalculate.markStartTimeMs("openVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        if (Q()) {
            SnsMethodCalculate.markEndTimeMs("openVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("openVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        this.f315110s = true;
        SnsMethodCalculate.markEndTimeMs("openVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        ImageView imageView = this.f155367z;
        if (imageView != null) {
            imageView.setImageDrawable(is4.a.i(this.F, R.raw.icon_volume_on));
        }
        this.f155361x.setMute(false);
        this.f155350J = false;
        SnsMethodCalculate.markEndTimeMs("openVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // nx3.b
    public void U() {
        SnsMethodCalculate.markStartTimeMs("pauseVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        d0(false);
        this.Q = 4;
        SnsMethodCalculate.markEndTimeMs("pauseVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // nx3.b
    public void V() {
        SnsMethodCalculate.markStartTimeMs("resumeVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        this.Q = 3;
        h0();
        SnsMethodCalculate.markEndTimeMs("resumeVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    public final void Z(Runnable runnable) {
        SnsMethodCalculate.markStartTimeMs("after4sInvisibleComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.G;
        try {
            q3Var.removeCallbacks(runnable);
            q3Var.postDelayed(runnable, 4000L);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("after4sInvisibleComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // oq3.e
    public void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("onSeekTo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent", "onSeek time " + i16, null);
        this.f155358u1 = i16;
        if (this.f155350J) {
            N();
        } else {
            L();
            T();
        }
        this.G.removeCallbacks(this.f155355r1);
        View view = this.f155351l1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "onSeekTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "onSeekTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        e0(i16, true);
        this.Q = 3;
        SnsMethodCalculate.markEndTimeMs("onSeekTo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    public final void a0() {
        SnsMethodCalculate.markStartTimeMs("calcVideoLoadingTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        if (this.f155368z1 != 0) {
            this.A1 = (int) (this.A1 + (System.currentTimeMillis() - this.f155368z1));
            this.f155368z1 = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("calcVideoLoadingTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // oq3.e
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onSeekPre", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        this.I = true;
        Z(this.H);
        SnsMethodCalculate.markEndTimeMs("onSeekPre", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    public final nx3.u0 b0() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        nx3.u0 u0Var = (nx3.u0) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return u0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.j1
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onLoopCompletion", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent", "onLoopCompletion", null);
        this.U++;
        ys3.a aVar = this.f315112u;
        if (aVar != null) {
            SnsMethodCalculate.markStartTimeMs("recordVideoCompletion", "com.tencent.mm.plugin.sns.ad.landingpage.helper.video.VideoCompletionMessageHelper");
            aVar.f439219a = true;
            SnsMethodCalculate.markEndTimeMs("recordVideoCompletion", "com.tencent.mm.plugin.sns.ad.landingpage.helper.video.VideoCompletionMessageHelper");
        }
        SnsMethodCalculate.markEndTimeMs("onLoopCompletion", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    public final boolean c0() {
        SnsMethodCalculate.markStartTimeMs("needAutoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markStartTimeMs("isWifi", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        boolean zY = com.tencent.mm.sdk.platformtools.w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a);
        SnsMethodCalculate.markEndTimeMs("isWifi", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        boolean z16 = zY || b0().K;
        SnsMethodCalculate.markEndTimeMs("needAutoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return z16;
    }

    @Override // oq3.e
    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("onSeeking", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markEndTimeMs("onSeeking", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    public final void d0(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        this.G.post(new l8(this, z16));
        if (this.R != 0) {
            this.S = (int) (this.S + (System.currentTimeMillis() - this.R));
            this.R = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    public final void e0(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("seekTo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        if (this.f155361x != null) {
            this.E.setVisibility(8);
            if (this.A.getVisibility() == 0) {
                this.B.setVisibility(0);
            }
            this.f155361x.a(i16, z16);
        }
        SnsMethodCalculate.markEndTimeMs("seekTo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    public final void f0(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setFocus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        Runnable runnable = this.H;
        if (z16) {
            this.f155364y.setVisibility(0);
            ImageView imageView = this.f155367z;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            View view = this.D;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "setFocus", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "setFocus", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ImageView imageView2 = this.f155365y0;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            da daVar = this.X;
            if (daVar != null) {
                daVar.a(true);
            }
            Z(runnable);
        } else {
            this.I = false;
            this.f155364y.setVisibility(4);
            ImageView imageView3 = this.f155367z;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            View view2 = this.D;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "setFocus", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "setFocus", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ImageView imageView4 = this.f155365y0;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            da daVar2 = this.X;
            if (daVar2 != null) {
                daVar2.a(false);
            }
            this.G.removeCallbacks(runnable);
        }
        SnsMethodCalculate.markEndTimeMs("setFocus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:0|2|(28:4|(1:6)|9|(1:11)(5:12|(1:22)(1:21)|23|(1:29)(1:28)|30)|31|(3:33|(1:35)(1:36)|37)|38|(1:42)|43|(5:45|97|46|(1:48)|49)(2:53|(1:55))|56|99|57|(3:59|(1:61)|62)|66|93|67|(1:69)|70|(1:74)|75|(3:77|(1:79)(1:80)|81)|82|86|95|87|91|92)(1:7)|8|9|(0)(0)|31|(0)|38|(2:40|42)|43|(0)(0)|56|99|57|(0)|66|93|67|(0)|70|(2:72|74)|75|(0)|82|86|95|87|91|92) */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x03b4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x03b5, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", r0.toString(), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0441, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0442, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", r0.toString(), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x04a3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x04a4, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", r0.toString(), null);
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x036f A[Catch: all -> 0x03b4, TryCatch #3 {all -> 0x03b4, blocks: (B:57:0x035e, B:59:0x036f, B:61:0x0382, B:62:0x0389), top: B:99:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03d9 A[Catch: all -> 0x0441, TryCatch #0 {all -> 0x0441, blocks: (B:67:0x03c4, B:69:0x03d9, B:70:0x03e0, B:72:0x03ea, B:75:0x03f1, B:77:0x042d, B:81:0x0438, B:82:0x043b), top: B:93:0x03c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x042d A[Catch: all -> 0x0441, TryCatch #0 {all -> 0x0441, blocks: (B:67:0x03c4, B:69:0x03d9, B:70:0x03e0, B:72:0x03ea, B:75:0x03f1, B:77:0x042d, B:81:0x0438, B:82:0x043b), top: B:93:0x03c4 }] */
    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() {
        /*
            Method dump skipped, instructions count: 1202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.b9.g():void");
    }

    public void g0(int i16, boolean z16, boolean z17, int i17, int i18, int i19, int i26, int i27, long j16, boolean z18, int i28, String str, long j17) {
        SnsMethodCalculate.markStartTimeMs("setNonFullScreenVideoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        try {
            this.f155361x.setNeedPause(false);
            this.Q = 6;
            this.f155366y1 += j17;
            this.f155356s1 = z17;
            this.f155360w1++;
            this.V += i17;
            this.f155359v1 += i18;
            this.W += i19;
            this.U += i26;
            this.T += i27;
            this.S = (int) (this.S + j16);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                i0(str);
            }
            if (z17) {
                this.R = System.currentTimeMillis();
            }
            this.G.removeCallbacks(this.f155355r1);
            View view = this.f155351l1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "setNonFullScreenVideoPlay", "(IZZIIIIIJZILjava/lang/String;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "setNonFullScreenVideoPlay", "(IZZIIIIIJZILjava/lang/String;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.sdk.platformtools.m2.j("VideoFullScreenActivity", "currPosSec = " + i16 + ", isPlaying = " + z17 + ", bNoVoice = " + z16, null);
            if (z18) {
                if (i28 == this.f155361x.getVideoDurationSec() || i28 < 0) {
                    this.f155364y.a(0);
                    this.f155361x.a(0.0d, true);
                } else {
                    this.f155364y.a(this.f155361x.getCacheTimeSec());
                    this.f155361x.a(r0.getCacheTimeSec(), true);
                }
                this.R = System.currentTimeMillis();
                j0(true);
            } else {
                if (i16 == this.f155361x.getVideoDurationSec() || i16 < 0) {
                    this.f155364y.a(0);
                    this.f155361x.a(0.0d, z17);
                } else {
                    this.f155364y.a(i16);
                    this.f155361x.a(i16, z17);
                }
                j0(z17);
            }
            if (z16) {
                N();
            } else {
                T();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setNonFullScreenVideoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onVideoWaitingEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        this.f155357t1 = false;
        this.f155358u1 = 0;
        a0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent", "mediaId = " + str2 + ", end loading", null);
        SnsMethodCalculate.markEndTimeMs("onVideoWaitingEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    public final void h0() {
        Context context = this.F;
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent", "starting play, downFailed=" + this.P, null);
        if (!this.P) {
            this.G.post(new k8(this));
            this.R = System.currentTimeMillis();
            this.T++;
            SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent", "last download fail ,try again", null);
        VideoPlayerSeekBar videoPlayerSeekBar = this.f155364y;
        if (videoPlayerSeekBar != null && videoPlayerSeekBar.getParent() != null) {
            ((ViewGroup) this.f155364y.getParent()).removeView(this.f155364y);
        }
        this.f155361x.setFullScreen(false);
        this.f155361x.i(false, b0().F, 0);
        try {
            int i16 = this.f155315p;
            VideoPlayerSeekBar videoPlayerSeekBar2 = this.f155364y;
            if (videoPlayerSeekBar2 != null && videoPlayerSeekBar2.getParent() != null) {
                ((ViewGroup) this.f155364y.getParent()).removeView(this.f155364y);
            }
            int iB = is4.a.b(context, 75);
            if (P() && Q()) {
                iB = 0;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i16 - iB, -2);
            layoutParams.addRule(12);
            layoutParams.bottomMargin = is4.a.b(context, 3);
            this.f155364y.setLayoutParams(layoutParams);
            ((ViewGroup) this.f155313n.findViewById(R.id.chq)).addView(this.f155364y, layoutParams);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent", "startPlay exp=" + com.tencent.mm.sdk.platformtools.c4.c(e16), null);
        }
        e0(0, true);
        this.f155361x.l();
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    public final void i0(String str) {
        SnsMethodCalculate.markStartTimeMs("updateFullScreenFloatBarInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (this.f155363x1 == null) {
                this.f155363x1 = new a9();
            }
            this.f155363x1.f155325a += jSONObject.optInt(gl.m.COL_EXPOSURECOUNT);
            this.f155363x1.f155326b += jSONObject.optLong("stayTime");
            this.f155363x1.f155327c += jSONObject.optInt("clickCount");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("btnInfo");
            this.f155363x1.f155328d = jSONObjectOptJSONObject.optString("cid");
            this.f155363x1.f155329e += jSONObjectOptJSONObject.optInt(gl.m.COL_EXPOSURECOUNT);
            this.f155363x1.f155330f += jSONObjectOptJSONObject.optLong("stayTime");
            this.f155363x1.f155331g += jSONObjectOptJSONObject.optInt("clickCount");
        } catch (Throwable th6) {
            this.f155363x1 = null;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("updateFullScreenFloatBarInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoFirstFrameDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markEndTimeMs("onVideoFirstFrameDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    public final void j0(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("useNewUIToProgressBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        try {
            this.f155364y.setIsPlay(z16);
            this.f155364y.getPlayBtn().getLayoutParams().width = this.f155353p1;
            this.f155364y.getPlayBtn().getLayoutParams().height = this.f155353p1;
            Context context = this.F;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", "startPlay", null);
                this.f155364y.getPlayBtn().setImageDrawable(is4.a.i(context, R.raw.media_player_btn_cur_status_on));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", "pausePlay", null);
                this.f155364y.getPlayBtn().setImageDrawable(is4.a.i(context, R.raw.media_player_btn_cur_status_off));
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("useNewUIToProgressBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent", "the onVideoPlay is called!", null);
        ys3.a aVar = this.f315112u;
        if (aVar != null) {
            aVar.a();
        }
        this.A.setVisibility(8);
        this.B.setVisibility(8);
        try {
            this.G.removeCallbacks(this.f155355r1);
            View view = this.f155351l1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "onVideoPlay", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "onVideoPlay", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            j0(true);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onPrepared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        this.P = false;
        SnsMethodCalculate.markEndTimeMs("onPrepared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.f43219n55) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", "click full screen btn", null);
            try {
                if (this.F instanceof SnsAdNativeLandingPagesUI) {
                    this.f155360w1++;
                    this.G.removeCallbacks(this.f155355r1);
                    View view2 = this.f155351l1;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = (SnsAdNativeLandingPagesUI) this.F;
                    z8.f156149a = b0();
                    com.tencent.mm.plugin.sns.model.a4.f154263a = s();
                    Intent intent = new Intent(snsAdNativeLandingPagesUI, (Class<?>) VideoFullScreenActivity.class);
                    intent.putExtra("KComponentVideoType", 1);
                    intent.putExtra("KComponentCid", x());
                    intent.putExtra("KComponentCurrentTime", this.f155361x.getCurrPosSec());
                    intent.putExtra("KComponentTotalTime", this.f155361x.getVideoDurationSec());
                    intent.putExtra("KComponentVoiceType", this.f155350J);
                    intent.putExtra("KComponentProgressType", S());
                    intent.putExtra("KComponentStreamVideoUrlPath", b0().F);
                    intent.putExtra("KComponentIsWaiting", this.f155357t1);
                    intent.putExtra("KComponentSeekTimeDueWaiting", this.f155358u1);
                    intent.putExtra("KComponentKComponentCacheTime", this.f155361x.getCacheTimeSec());
                    intent.putExtra("KComponentForceLandMode", b0().L);
                    this.f155361x.setNeedPause(true);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(2000);
                    arrayList3.add(intent);
                    Collections.reverse(arrayList3);
                    ie0.a.k(snsAdNativeLandingPagesUI, arrayList3.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "onClick", "(Landroid/view/View;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 2);
                } else {
                    ImageView imageView = this.f155365y0;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                }
            } catch (Throwable th6) {
                ImageView imageView2 = this.f155365y0;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th6.toString(), null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", "onDoubleTap", null);
            Z(this.H);
            if (!this.P) {
                this.f155359v1++;
            }
            if (S()) {
                d0(true);
                this.Q = 4;
            } else {
                if (this.f155350J) {
                    N();
                } else {
                    L();
                    T();
                }
                h0();
                this.Q = 3;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", th6.toString(), null);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTapEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markEndTimeMs("onDoubleTapEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDown", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markEndTimeMs("onDown", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
        SnsMethodCalculate.markEndTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        SnsMethodCalculate.markStartTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markEndTimeMs("onSeekComplete", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onShowPress", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markEndTimeMs("onShowPress", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", "onSingleTapConfirmed", null);
            if (this.I) {
                this.I = false;
                f0(false);
            } else {
                this.I = true;
                f0(true);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageStreamVideoPlayerComponent.VideoOptimize", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        GestureDetector gestureDetector = this.f155354q1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(motionEvent);
        Collections.reverse(arrayList2);
        ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0));
        ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageStreamVideoPlayerComponent", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return zOnTouchEvent;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoPlayFps", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markEndTimeMs("onGetVideoPlayFps", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return R.layout.cpt;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public long u() {
        SnsMethodCalculate.markStartTimeMs("getStayTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        long jU = super.u() + this.f155366y1;
        SnsMethodCalculate.markEndTimeMs("getStayTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        return jU;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void z() {
        SnsMethodCalculate.markStartTimeMs("restoreToOriginState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
        super.z();
        d0(false);
        String strL = mx3.t0.l("adId", b0().streamVideoThumb);
        if (com.tencent.mm.vfs.w6.k(strL)) {
            this.A.setImageBitmap(com.tencent.mm.sdk.platformtools.x.F(strL, null));
            this.A.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("restoreToOriginState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageStreamVideoPlayerComponent");
    }
}
