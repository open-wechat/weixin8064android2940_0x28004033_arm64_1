package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Looper;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.OfflineVideoView;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerSeekBar;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class x7 extends nx3.b implements View.OnTouchListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, View.OnClickListener {
    public final Context A;
    public t7 A1;
    public final com.tencent.mm.sdk.platformtools.q3 B;
    public boolean B1;
    public boolean C;
    public View C1;
    public long D;
    public View D1;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f156081J;
    public int K;
    public ImageView L;
    public int M;
    public int N;
    public boolean P;
    public volatile int Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public String V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public VideoPlayerSeekBar Z;

    /* renamed from: l1, reason: collision with root package name */
    public volatile boolean f156082l1;

    /* renamed from: p0, reason: collision with root package name */
    public ImageView f156083p0;

    /* renamed from: p1, reason: collision with root package name */
    public final GestureDetector f156084p1;

    /* renamed from: q1, reason: collision with root package name */
    public final Runnable f156085q1;

    /* renamed from: r1, reason: collision with root package name */
    public final Runnable f156086r1;

    /* renamed from: s1, reason: collision with root package name */
    public da f156087s1;

    /* renamed from: t1, reason: collision with root package name */
    public final View.OnClickListener f156088t1;

    /* renamed from: u1, reason: collision with root package name */
    public final oq3.e f156089u1;

    /* renamed from: v1, reason: collision with root package name */
    public int f156090v1;

    /* renamed from: w1, reason: collision with root package name */
    public int f156091w1;

    /* renamed from: x, reason: collision with root package name */
    public OfflineVideoView f156092x;

    /* renamed from: x0, reason: collision with root package name */
    public View f156093x0;

    /* renamed from: x1, reason: collision with root package name */
    public int f156094x1;

    /* renamed from: y, reason: collision with root package name */
    public View f156095y;

    /* renamed from: y0, reason: collision with root package name */
    public int f156096y0;

    /* renamed from: y1, reason: collision with root package name */
    public v7 f156097y1;

    /* renamed from: z, reason: collision with root package name */
    public int f156098z;

    /* renamed from: z1, reason: collision with root package name */
    public long f156099z1;

    public x7(Context context, nx3.z zVar, ViewGroup viewGroup) {
        super(context, zVar, viewGroup);
        this.D = 0L;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.f156081J = 0;
        this.K = 0;
        this.M = 0;
        this.N = 0;
        this.P = true;
        this.Q = 0;
        this.R = false;
        this.S = true;
        this.T = true;
        this.U = true;
        this.X = false;
        this.f156082l1 = false;
        this.f156087s1 = null;
        SnsMethodCalculate.markStartTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        a7 a7Var = new a7(this);
        SnsMethodCalculate.markEndTimeMs("createProgressClickListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        this.f156088t1 = a7Var;
        SnsMethodCalculate.markStartTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        b7 b7Var = new b7(this);
        SnsMethodCalculate.markEndTimeMs("createIVideoPlaySeekCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        this.f156089u1 = b7Var;
        this.f156090v1 = 0;
        this.f156091w1 = 0;
        this.f156094x1 = 0;
        this.f156099z1 = 0L;
        this.B1 = false;
        this.A = context;
        this.B = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        try {
            this.f156084p1 = new GestureDetector(this);
            this.f156085q1 = new g7(this);
            this.f156086r1 = new h7(this);
            i7 i7Var = new i7(this, context);
            SnsMethodCalculate.markStartTimeMs("setAdLandingPageStreamVideoComponentEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            this.f156087s1 = i7Var;
            SnsMethodCalculate.markEndTimeMs("setAdLandingPageStreamVideoComponentEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 4);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", th6.toString(), null);
        }
        nr3.e0.a(zVar, false);
    }

    public static /* synthetic */ View X(x7 x7Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        View view = x7Var.f156093x0;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return view;
    }

    public static /* synthetic */ boolean Y(x7 x7Var) {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        boolean z16 = x7Var.Y;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return z16;
    }

    public static /* synthetic */ VideoPlayerSeekBar Z(x7 x7Var) {
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        VideoPlayerSeekBar videoPlayerSeekBar = x7Var.Z;
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return videoPlayerSeekBar;
    }

    public static /* synthetic */ Context a0(x7 x7Var) {
        SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        Context context = x7Var.A;
        SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return context;
    }

    public static /* synthetic */ void b0(x7 x7Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7Var.q0(z16);
        SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    public static /* synthetic */ OfflineVideoView c0(x7 x7Var) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        OfflineVideoView offlineVideoView = x7Var.f156092x;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return offlineVideoView;
    }

    public static /* synthetic */ View d0(x7 x7Var) {
        SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        View view = x7Var.C1;
        SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return view;
    }

    public static void e0(x7 x7Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onAudioFocusChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent", "onAudioFocusChanged is called" + i16, null);
        SnsMethodCalculate.markEndTimeMs("onAudioFocusChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    public static /* synthetic */ void f0(x7 x7Var, Runnable runnable) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7Var.i0(runnable);
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    public static /* synthetic */ nx3.z g0(x7 x7Var) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        nx3.z zVarJ0 = x7Var.j0();
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return zVarJ0;
    }

    public static /* synthetic */ boolean h0(x7 x7Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7Var.X = z16;
        SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        if (!super.B(jSONObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            return false;
        }
        try {
            jSONObject.put("sightDuration", this.f156098z * 1000);
            jSONObject.put("playTimeInterval", this.E);
            jSONObject.put("playCount", this.F);
            jSONObject.put("playCompletedCount", this.G);
            jSONObject.put("clickPlayControlCount", this.f156090v1);
            jSONObject.put("doubleClickCount", this.f156091w1);
            jSONObject.put("clickFullscreenBtnCount", this.f156094x1);
            jSONObject.put("clickVoiceControlCount", this.M);
            jSONObject.put("isAutoPlay", "0");
            if (j0().f315134q == 61) {
                jSONObject.put("clickSightCount", this.N);
            }
            if (!this.U) {
                String strA = com.tencent.mm.sdk.platformtools.z2.a(j0().F);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("urlMd5", strA);
                jSONObject2.put("needDownload", 1);
                jSONObject.put("sightUrlInfo", jSONObject2);
            }
            if (!this.T) {
                String strA2 = com.tencent.mm.sdk.platformtools.z2.a(j0().sightThumbUrl);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("urlMd5", strA2);
                jSONObject3.put("needDownload", 1);
                jSONObject.put("thumbUrlInfo", jSONObject3);
            }
            jSONObject.put("streamVideoEnterCount", this.H);
            jSONObject.put("streamVideoPlayCount", this.I);
            jSONObject.put("streamVideoPlayCompleteCount", this.f156081J);
            jSONObject.put("streamVideoTotalPlayTimeInMs", this.K);
            if (this.f156097y1 != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("cid", this.f156097y1.f155839d);
                jSONObject4.put(gl.m.COL_EXPOSURECOUNT, this.f156097y1.f155840e);
                jSONObject4.put("stayTime", this.f156097y1.f155841f);
                jSONObject4.put("clickCount", this.f156097y1.f155842g);
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(gl.m.COL_EXPOSURECOUNT, this.f156097y1.f155836a);
                jSONObject5.put("stayTime", this.f156097y1.f155837b);
                jSONObject5.put("clickCount", this.f156097y1.f155838c);
                jSONObject5.put("btnInfo", jSONObject4);
                jSONObject.put("fullVideoFloatBarInfo", jSONObject5);
            }
            nr3.p3.a(61, s(), u(), this.E, "MicroMsg.Sns.AdLandingPageSightVideoComponent");
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            return true;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Sns.AdLandingPageSightVideoComponent", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            return false;
        }
    }

    @Override // nx3.b, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void G() {
        SnsMethodCalculate.markStartTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        super.G();
        int iR = r();
        int height = v().getHeight();
        if (iR == 0 || height == 0) {
            SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            return;
        }
        if (iR < 0) {
            SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            return;
        }
        if (iR < height * 0.5f) {
            this.S = false;
            this.R = false;
            k0(false);
            if (this.Q == 1) {
                this.Q = 2;
            }
        } else {
            if (this.R && !this.S) {
                SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
                return;
            }
            this.S = false;
            this.R = true;
            if (this.Q == 6) {
                if (this.f156082l1) {
                    this.Q = 1;
                } else {
                    this.Q = 4;
                }
                SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
                return;
            }
            if (this.Q == 0) {
                if (this.P) {
                    N();
                } else {
                    T();
                }
                this.Q = 1;
                n0();
            } else if (this.Q == 2) {
                if (this.P) {
                    N();
                } else {
                    T();
                }
                n0();
                this.Q = 1;
            } else if (this.Q == 3) {
                if (this.P) {
                    N();
                } else {
                    T();
                }
                n0();
            }
        }
        SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // nx3.b, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        super.H();
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // nx3.b, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        super.I();
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.B;
        try {
            q3Var.removeCallbacks(this.f156085q1);
            q3Var.removeCallbacks(this.f156086r1);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", th6.toString(), null);
        }
        W();
        this.f156092x.i();
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // nx3.b, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        super.K();
        W();
        k0(false);
        if (!this.R && !this.S) {
            SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            return;
        }
        this.S = false;
        this.R = false;
        if (this.Q == 1) {
            this.Q = 2;
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // nx3.b
    public void N() {
        SnsMethodCalculate.markStartTimeMs("closeVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markStartTimeMs("closeVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        this.f315110s = false;
        SnsMethodCalculate.markEndTimeMs("closeVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        ImageView imageView = this.L;
        if (imageView != null) {
            imageView.setImageDrawable(is4.a.i(this.A, R.raw.icon_volume_off));
        }
        this.f156092x.setMute(true);
        this.P = true;
        SnsMethodCalculate.markEndTimeMs("closeVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // nx3.b
    public boolean S() {
        SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        boolean zH = this.f156092x.h();
        SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return zH;
    }

    @Override // nx3.b
    public void T() {
        SnsMethodCalculate.markStartTimeMs("openVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        if (Q()) {
            SnsMethodCalculate.markEndTimeMs("openVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("openVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        this.f315110s = true;
        SnsMethodCalculate.markEndTimeMs("openVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
        ImageView imageView = this.L;
        if (imageView != null) {
            imageView.setImageDrawable(is4.a.i(this.A, R.raw.icon_volume_on));
        }
        this.f156092x.setMute(false);
        this.P = false;
        SnsMethodCalculate.markEndTimeMs("openVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // nx3.b
    public void U() {
        SnsMethodCalculate.markStartTimeMs("pauseVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        k0(false);
        this.Q = 4;
        SnsMethodCalculate.markEndTimeMs("pauseVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // nx3.b
    public void V() {
        SnsMethodCalculate.markStartTimeMs("resumeVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        this.Q = 3;
        n0();
        SnsMethodCalculate.markEndTimeMs("resumeVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    public final void W() {
        AudioManager audioManager;
        SnsMethodCalculate.markStartTimeMs("abandonAudioFocus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        try {
            if (this.A1 != null && (audioManager = (AudioManager) this.A.getSystemService("audio")) != null) {
                audioManager.abandonAudioFocus(this.A1);
                this.A1 = null;
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent", "abandonAudioFocus has something wrong!", null);
        }
        SnsMethodCalculate.markEndTimeMs("abandonAudioFocus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        int i16;
        int i17;
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        if (!com.tencent.mm.vfs.w6.k(mx3.t0.l("adId", j0().sightThumbUrl))) {
            this.T = false;
        }
        if (!com.tencent.mm.vfs.w6.k(vj0.b.D() + "/sns_ad_landingpages/adId_stream_" + com.tencent.mm.sdk.platformtools.z2.a(j0().F))) {
            this.U = false;
        }
        View viewFindViewById = this.f155313n.findViewById(R.id.n4y);
        this.C1 = viewFindViewById;
        ViewGroup viewGroup = (ViewGroup) viewFindViewById.findViewById(R.id.n4r);
        Context context = this.A;
        OfflineVideoView offlineVideoView = new OfflineVideoView(context, null);
        this.f156092x = offlineVideoView;
        boolean z16 = true;
        offlineVideoView.setSource(1);
        this.D1 = viewGroup;
        viewGroup.addView(this.f156092x, new LinearLayout.LayoutParams(-1, -1));
        int i18 = j0().K;
        int i19 = this.f155316q;
        int i26 = this.f155315p;
        if (i18 == 0) {
            if (((int) j0().f315136s) > 0) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i26, (int) ((i26 * j0().f315137t) / j0().f315136s));
                viewGroup.setLayoutParams(layoutParams);
                viewFindViewById.setLayoutParams(layoutParams);
            } else {
                viewGroup.setLayoutParams(new RelativeLayout.LayoutParams(i26, i19));
                viewFindViewById.setLayoutParams(new RelativeLayout.LayoutParams(i26, i19));
            }
            SnsMethodCalculate.markStartTimeMs("fixVideoBlackline", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            if (j0().Q) {
                View innerVideoView = this.f156092x.getInnerVideoView();
                if (innerVideoView instanceof VideoPlayerTextureView) {
                    innerVideoView.addOnLayoutChangeListener(new e7(this));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent", "onLayoutChange, innerVideoView=" + innerVideoView + ", displayType=" + j0().K, null);
                }
                SnsMethodCalculate.markEndTimeMs("fixVideoBlackline", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent", "fixVideoBlackline, enable=false", null);
                SnsMethodCalculate.markEndTimeMs("fixVideoBlackline", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            }
            SnsMethodCalculate.markStartTimeMs("fixProgressBarLayoutParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            View innerVideoView2 = this.f156092x.getInnerVideoView();
            if (innerVideoView2 instanceof VideoPlayerTextureView) {
                innerVideoView2.addOnLayoutChangeListener(new f7(this, innerVideoView2));
            }
            SnsMethodCalculate.markEndTimeMs("fixProgressBarLayoutParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        } else if (j0().K == 1) {
            float f16 = i26;
            float f17 = i19;
            if (j0().f315136s / f16 > j0().f315137t / f17) {
                i17 = ((int) ((f16 * j0().f315137t) / j0().f315136s)) + 1;
                i16 = i26;
            } else {
                i16 = ((int) ((f17 * j0().f315136s) / j0().f315137t)) + 1;
                i17 = i19;
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i16, i17);
            int i27 = (i26 - i16) / 2;
            layoutParams2.leftMargin = i27;
            layoutParams2.rightMargin = i27;
            int i28 = (i19 - i17) / 2;
            layoutParams2.topMargin = i28;
            layoutParams2.bottomMargin = i28;
            viewGroup.setLayoutParams(layoutParams2);
            viewFindViewById.setLayoutParams(new RelativeLayout.LayoutParams(i26, i19));
        } else if (j0().K == 2) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) j0().f315136s, (int) j0().f315137t);
            viewGroup.setLayoutParams(layoutParams3);
            viewFindViewById.setLayoutParams(new RelativeLayout.LayoutParams(layoutParams3));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent", "createView, displayType=" + j0().K, null);
        String strL = mx3.t0.l("adId", j0().sightThumbUrl);
        if (com.tencent.mm.vfs.w6.k(strL)) {
            this.f156092x.e(strL);
        } else {
            mx3.t0.b("adId", j0().sightThumbUrl, false, 1000000001, 0, new j7(this));
        }
        ((TextView) viewFindViewById.findViewById(R.id.dhd)).setText(context.getString(R.string.brf));
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.f43218n54);
        this.f156095y = viewFindViewById2;
        if (viewFindViewById2 != null) {
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
            ViewParent parent = this.f156095y.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f156095y);
            }
            ((ViewGroup) viewFindViewById).addView(this.f156095y, layoutParams4);
        }
        if (Q()) {
            ImageView imageView = (ImageView) viewFindViewById.findViewById(R.id.n56);
            if (imageView != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(imageView, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                imageView.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(imageView, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            ImageView imageView2 = (ImageView) viewFindViewById.findViewById(R.id.n56);
            this.L = imageView2;
            imageView2.setVisibility(0);
            this.L.setOnClickListener(new k7(this));
            try {
                ViewParent parent2 = this.L.getParent();
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(this.L);
                }
                RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.L.getLayoutParams();
                layoutParams5.bottomMargin = is4.a.b(context, 8);
                layoutParams5.rightMargin = is4.a.b(context, 10);
                ((ViewGroup) viewFindViewById).addView(this.L, layoutParams5);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", "init voiceTypeBtn and visible", null);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", th6.toString(), null);
            }
        }
        this.f156092x.setVideoCallback(new p7(this));
        this.f156092x.setOnSeekCompleteCallback(new w7(this));
        ImageView imageView3 = this.L;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        this.f156092x.setOnClickListener(new q7(this));
        SnsMethodCalculate.markStartTimeMs("isWithStreamVideoOption", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        nx3.z zVarJ0 = j0();
        boolean z17 = zVarJ0.f315133p == 1 && zVarJ0.H.length() > 0 && zVarJ0.G.length() > 0;
        SnsMethodCalculate.markEndTimeMs("isWithStreamVideoOption", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        if (z17) {
            View viewFindViewById3 = this.f155313n.findViewById(R.id.n4s);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Button button = (Button) viewFindViewById3.findViewById(R.id.n4t);
            button.setTextColor(j0().I);
            button.setText(j0().H);
            button.setOnClickListener(new r7(this));
            viewFindViewById3.findViewById(R.id.n4u).setBackgroundColor(j0().f315246J);
        }
        SnsMethodCalculate.markStartTimeMs("initFullScreenBtn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        try {
            this.f156096y0 = is4.a.b(context, 32);
            this.f156092x.setOnTouchListener(this);
            if (P()) {
                View viewFindViewById4 = viewFindViewById.findViewById(R.id.f43219n55);
                if (viewFindViewById4 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById4, arrayList3.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "initFullScreenBtn", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "initFullScreenBtn", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                ImageView imageView4 = (ImageView) viewFindViewById.findViewById(R.id.f43219n55);
                this.f156083p0 = imageView4;
                ViewParent parent3 = imageView4.getParent();
                if (parent3 instanceof ViewGroup) {
                    ((ViewGroup) parent3).removeView(this.f156083p0);
                }
                RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) this.f156083p0.getLayoutParams();
                layoutParams6.bottomMargin = is4.a.b(context, 8);
                layoutParams6.rightMargin = is4.a.b(context, 10);
                ((ViewGroup) viewFindViewById).addView(this.f156083p0, layoutParams6);
                this.f156083p0.setOnClickListener(this);
                this.f156083p0.setVisibility(8);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", "init fullScreenBtn and visible", null);
            }
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", th7.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initFullScreenBtn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markStartTimeMs("initProgressBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        try {
            VideoPlayerSeekBar videoPlayerSeekBar = new VideoPlayerSeekBar(context);
            this.Z = videoPlayerSeekBar;
            ViewParent parent4 = videoPlayerSeekBar.getParent();
            if (parent4 instanceof ViewGroup) {
                ((ViewGroup) parent4).removeView(this.Z);
            }
            int iB = is4.a.b(context, 75);
            if (P() && Q()) {
                iB = 0;
            }
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(this.D1.getLayoutParams().width - iB, -2);
            layoutParams7.addRule(12);
            layoutParams7.bottomMargin = is4.a.b(context, 3);
            this.Z.setLayoutParams(layoutParams7);
            ((ViewGroup) this.f155313n.findViewById(R.id.chq)).addView(this.Z, layoutParams7);
            p0(0);
            this.Z.setOnPlayButtonClickListener(this.f156088t1);
            this.Z.setIplaySeekCallback(this.f156089u1);
            this.Z.setVisibility(4);
            da daVar = this.f156087s1;
            if (daVar != null) {
                if (this.Z.getVisibility() != 0) {
                    z16 = false;
                }
                daVar.a(z16);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", "init progressBar and visible", null);
        } catch (Throwable th8) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", th8.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initProgressBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markStartTimeMs("initPauseVideoUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        try {
            View viewFindViewById5 = viewFindViewById.findViewById(R.id.kqc);
            this.f156093x0 = viewFindViewById5;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById5, arrayList4.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "initPauseVideoUI", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "initPauseVideoUI", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } catch (Throwable th9) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", th9.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initPauseVideoUI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent", "createView, downloadByCdn=" + j0().R + ", forbidCdn=" + j0().S, null);
        if (j0().R) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 20);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 21);
        }
        if (j0().S) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 22);
        }
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    public final void i0(Runnable runnable) {
        SnsMethodCalculate.markStartTimeMs("after4sInvisibleComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.B;
        try {
            q3Var.removeCallbacks(runnable);
            q3Var.postDelayed(runnable, 4000L);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("after4sInvisibleComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent", x7.class.getName().concat("not support update now"), null);
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    public final nx3.z j0() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        nx3.z zVar = (nx3.z) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return zVar;
    }

    public final void k0(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        this.B.post(new d7(this, z16));
        if (this.D != 0) {
            this.E = (int) (this.E + (System.currentTimeMillis() - this.D));
            this.D = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    public final void l0() {
        SnsMethodCalculate.markStartTimeMs("requestAudioFocus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        try {
            if (this.A1 == null) {
                this.A1 = new t7(this);
                AudioManager audioManager = (AudioManager) this.A.getSystemService("audio");
                if (audioManager != null) {
                    int iRequestAudioFocus = audioManager.requestAudioFocus(this.A1, 3, 2);
                    if (iRequestAudioFocus == 1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent", "requestAudioFocus successfully!", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent", "requestAudioFocus is not granted. value = " + iRequestAudioFocus, null);
                    }
                }
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent", "requestAudioFocus has something wrong!", null);
        }
        SnsMethodCalculate.markEndTimeMs("requestAudioFocus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    public void m0(int i16, boolean z16, boolean z17, int i17, int i18, int i19, int i26, int i27, long j16, String str, long j17) {
        SnsMethodCalculate.markStartTimeMs("setNonFullScreenVideoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        try {
            this.Q = 6;
            this.f156099z1 += j17;
            this.f156082l1 = z17;
            this.f156094x1++;
            this.f156090v1 += i17;
            this.f156091w1 += i18;
            this.M += i19;
            this.G += i26;
            this.F += i27;
            this.E = (int) (this.E + j16);
            if (z17) {
                this.D = System.currentTimeMillis();
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                o0(str);
            }
            this.B.removeCallbacks(this.f156086r1);
            View view = this.f156093x0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "setNonFullScreenVideoPlay", "(IZZIIIIIJLjava/lang/String;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "setNonFullScreenVideoPlay", "(IZZIIIIIJLjava/lang/String;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.sdk.platformtools.m2.j("VideoFullScreenActivity", "currPosSec = " + i16 + ", isPlaying = " + z17 + ", bNoVoice = " + z16, null);
            int i28 = i16 / 1000;
            if (i28 >= this.f156098z || i16 < 0) {
                this.Z.a(0);
                this.f156092x.s(0, z17);
            } else {
                this.Z.a(i28);
                this.f156092x.s(i16, z17);
            }
            q0(z17);
            if (z16) {
                N();
            } else {
                T();
            }
            l0();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setNonFullScreenVideoPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    public final void n0() {
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        if (this.X) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent", "last download fail ,try again", null);
            this.f156092x.q();
            SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            return;
        }
        if (!this.W && !TextUtils.isEmpty(this.V)) {
            this.f156092x.j(this.V);
            this.W = true;
        }
        this.B.post(new c7(this));
        this.D = System.currentTimeMillis();
        this.F++;
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    public final void o0(String str) {
        SnsMethodCalculate.markStartTimeMs("updateFullScreenFloatBarInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (this.f156097y1 == null) {
                this.f156097y1 = new v7();
            }
            this.f156097y1.f155836a += jSONObject.optInt(gl.m.COL_EXPOSURECOUNT);
            this.f156097y1.f155837b += jSONObject.optLong("stayTime");
            this.f156097y1.f155838c += jSONObject.optInt("clickCount");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("btnInfo");
            this.f156097y1.f155839d = jSONObjectOptJSONObject.optString("cid");
            this.f156097y1.f155840e += jSONObjectOptJSONObject.optInt(gl.m.COL_EXPOSURECOUNT);
            this.f156097y1.f155841f += jSONObjectOptJSONObject.optLong("stayTime");
            this.f156097y1.f155842g += jSONObjectOptJSONObject.optInt("clickCount");
        } catch (Throwable th6) {
            this.f156097y1 = null;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("updateFullScreenFloatBarInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Context context = this.A;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.f43219n55) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", "click full screen btn", null);
            try {
                if (context instanceof SnsAdNativeLandingPagesUI) {
                    this.f156094x1++;
                    this.B.removeCallbacks(this.f156086r1);
                    View view2 = this.f156093x0;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = (SnsAdNativeLandingPagesUI) context;
                    u7.f155812a = j0();
                    com.tencent.mm.plugin.sns.model.a4.f154263a = s();
                    Intent intent = new Intent(snsAdNativeLandingPagesUI, (Class<?>) VideoFullScreenActivity.class);
                    intent.putExtra("KComponentVideoType", 0);
                    intent.putExtra("KComponentCid", x());
                    intent.putExtra("KComponentCurrentTime", this.f156092x.getCurrentPositionMs());
                    intent.putExtra("KComponentTotalTime", this.f156092x.getDurationMs());
                    intent.putExtra("KComponentVoiceType", this.P);
                    intent.putExtra("KComponentProgressType", S());
                    intent.putExtra("KComponentVideoSightThumbUrl", j0().sightThumbUrl);
                    intent.putExtra("KComponentStreamVideoUrlPath", j0().F);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(2000);
                    arrayList3.add(intent);
                    Collections.reverse(arrayList3);
                    ie0.a.k(snsAdNativeLandingPagesUI, arrayList3.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "onClick", "(Landroid/view/View;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1720, 1);
                } else {
                    ImageView imageView = this.f156083p0;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                }
            } catch (Throwable th6) {
                ImageView imageView2 = this.f156083p0;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                com.tencent.mm.sdk.platformtools.m2.e("VideoFullScreenActivity", th6.toString(), null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", "onDoubleTap", null);
            i0(this.f156085q1);
            if (this.C) {
                this.f156091w1++;
            }
            if (S()) {
                k0(true);
                this.Q = 4;
            } else {
                if (this.P) {
                    N();
                } else {
                    L();
                    T();
                }
                n0();
                this.Q = 3;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", th6.toString(), null);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTapEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("onDoubleTapEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDown", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("onDown", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
        SnsMethodCalculate.markEndTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onShowPress", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("onShowPress", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", "onSingleTapConfirmed", null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", th6.toString(), null);
        }
        if (j0().T) {
            SnsMethodCalculate.markEndTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            return false;
        }
        if (this.C) {
            boolean z16 = true;
            boolean z17 = this.Z.getVisibility() == 0;
            Runnable runnable = this.f156085q1;
            if (z17) {
                this.Z.setVisibility(4);
                ImageView imageView = this.f156083p0;
                if (imageView != null) {
                    imageView.setVisibility(4);
                }
                this.B.removeCallbacks(runnable);
            } else {
                this.Z.setVisibility(0);
                ImageView imageView2 = this.f156083p0;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                i0(runnable);
            }
            da daVar = this.f156087s1;
            if (daVar != null) {
                if (z17) {
                    z16 = false;
                }
                daVar.a(z16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSingleTapConfirmed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        GestureDetector gestureDetector = this.f156084p1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(motionEvent);
        Collections.reverse(arrayList2);
        ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0));
        ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return zOnTouchEvent;
    }

    public final void p0(int i16) {
        SnsMethodCalculate.markStartTimeMs("updateProgressBarSeek", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        try {
            this.B.post(new s7(this, i16));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("updateProgressBarSeek", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    public final void q0(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("useNewUIToProgressBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        try {
            this.Z.setIsPlay(z16);
            this.Z.getPlayBtn().getLayoutParams().width = this.f156096y0;
            this.Z.getPlayBtn().getLayoutParams().height = this.f156096y0;
            Context context = this.A;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", "startPlay", null);
                this.Z.getPlayBtn().setImageDrawable(is4.a.i(context, R.raw.media_player_btn_cur_status_on));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", "pausePlay", null);
                this.Z.getPlayBtn().setImageDrawable(is4.a.i(context, R.raw.media_player_btn_cur_status_off));
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent.VideoOptimize", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("useNewUIToProgressBar", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return R.layout.cpx;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public long u() {
        SnsMethodCalculate.markStartTimeMs("getStayTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        long jU = super.u() + this.f156099z1;
        SnsMethodCalculate.markEndTimeMs("getStayTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        return jU;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void z() {
        SnsMethodCalculate.markStartTimeMs("restoreToOriginState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        super.z();
        String strL = mx3.t0.l("adId", j0().sightThumbUrl);
        k0(false);
        if (com.tencent.mm.vfs.w6.k(strL)) {
            this.f156092x.e(strL);
            this.f156092x.o(false, 0.0f);
        }
        SnsMethodCalculate.markEndTimeMs("restoreToOriginState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
    }
}
