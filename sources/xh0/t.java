package xh0;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.live2.impl.V2TXLiveDefInner;
import com.tencent.mm.live.core.core.player.FinderNewLivePlayerDetector;
import com.tencent.mm.live.core.core.player.FinderPageExitPlayerDetector;
import com.tencent.mm.live.core.core.trtc.sdkadapter.feature.WeixinAudioJitterBufferControllerFactory;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLivePlayConfig;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;
import f12.c2;
import f12.j2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.p1;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.o7;
import qb2.nc;
import rd5.t0;
import wk5.n0;
import wq4.b02;
import wq4.i62;
import wq4.jp1;
import wq4.rz3;
import wq4.tz3;
import wq4.uz3;

/* loaded from: classes13.dex */
public abstract class t implements w {
    public final StringBuilder A;
    public g0 B;
    public boolean C;
    public int D;
    public int E;
    public final oh5.g F;
    public final oh5.g G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J */
    public final oh5.g f423674J;
    public b02 K;
    public long L;
    public long M;
    public TXLivePlayConfig N;
    public boolean P;
    public boolean Q;
    public final oh5.g R;

    /* renamed from: d */
    public final Context f423675d;

    /* renamed from: e */
    public final sb5.f f423676e;

    /* renamed from: f */
    public final sb5.d f423677f;

    /* renamed from: g */
    public final ArrayList f423678g;

    /* renamed from: h */
    public WeakReference f423679h;

    /* renamed from: i */
    public boolean f423680i;

    /* renamed from: m */
    public String f423681m;

    /* renamed from: n */
    public String f423682n;

    /* renamed from: o */
    public int f423683o;

    /* renamed from: p */
    public rz3 f423684p;

    /* renamed from: q */
    public final oh5.g f423685q;

    /* renamed from: r */
    public int f423686r;

    /* renamed from: s */
    public int f423687s;

    /* renamed from: t */
    public boolean f423688t;

    /* renamed from: u */
    public final WeixinAudioJitterBufferControllerFactory f423689u;

    /* renamed from: v */
    public int f423690v;

    /* renamed from: w */
    public final oh5.g f423691w;

    /* renamed from: x */
    public final oh5.g f423692x;

    /* renamed from: y */
    public int f423693y;

    /* renamed from: z */
    public int f423694z;

    public t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f423675d = context;
        sb5.f fVar = new sb5.f(this);
        this.f423676e = fVar;
        this.f423677f = new sb5.d(fVar.b());
        this.f423678g = new ArrayList();
        this.f423681m = "";
        this.f423682n = "";
        this.f423685q = oh5.h.a(new j(this));
        if (WeixinAudioJitterBufferControllerFactory.f64566b == null) {
            WeixinAudioJitterBufferControllerFactory.f64566b = new WeixinAudioJitterBufferControllerFactory();
        }
        this.f423689u = WeixinAudioJitterBufferControllerFactory.f64566b;
        this.f423691w = oh5.h.a(new f(this));
        this.f423692x = oh5.h.a(new g(this));
        this.A = new StringBuilder("");
        this.F = oh5.h.a(r.f423672d);
        this.G = oh5.h.a(i.f423651d);
        this.H = oh5.h.a(q.f423671d);
        this.I = oh5.h.a(e.f423631d);
        this.f423674J = oh5.h.a(new n(this));
        this.R = oh5.h.a(new s(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object b(xh0.t r4, di5.l r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof xh0.c
            if (r0 == 0) goto L13
            r0 = r6
            xh0.c r0 = (xh0.c) r0
            int r1 = r0.f423604f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f423604f = r1
            goto L18
        L13:
            xh0.c r0 = new xh0.c
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f423602d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f423604f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            xh0.d0 r4 = r4.k()
            kotlinx.coroutines.flow.e3 r4 = r4.F
            xh0.d r6 = new xh0.d
            r6.<init>(r5)
            r0.f423604f = r3
            kotlinx.coroutines.flow.k2 r4 = (kotlinx.coroutines.flow.k2) r4
            java.lang.Object r4 = r4.a(r6, r0)
            if (r4 != r1) goto L48
            return r1
        L48:
            oh5.d r4 = new oh5.d
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: xh0.t.b(xh0.t, di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void B() {
        String str = this.f423681m;
        if (!(str == null || str.length() == 0)) {
            w(this.f423681m, this.f423683o, this.f423684p, 2, this.K, false);
        }
        m2.j(this.f423676e.b(), "BaseLiveTXPlayer resume curPlayerUrl: " + this.f423681m + " curStreamType: " + this.f423683o, null);
        ah0.v.V(new l(this));
        qh0.g gVar = qh0.g.f336979a;
        if (qh0.g.f336980b != null) {
            nc.f334681a.S(true);
        }
    }

    public void C(TXLivePlayConfig tXLivePlayConfig) {
        m2.j("BaseLiveTXPlayer", "setConfig config:" + tXLivePlayConfig, null);
        this.N = tXLivePlayConfig;
        m().setConfig(tXLivePlayConfig);
    }

    public void D(boolean z16) {
        m2.j(this.f423676e.b(), "BaseLiveTXPlayer setMute: " + z16, null);
        m().setMute(z16);
        this.f423680i = z16;
    }

    public void E(ITXLivePlayListener iTXLivePlayListener) {
        k().G = iTXLivePlayListener;
        m().setPlayListener(k());
    }

    @Override // xh0.w
    public void F(String jsonStr) {
        kotlin.jvm.internal.o.g(jsonStr, "jsonStr");
        m2.j("BaseLiveTXPlayer", "callDecryExperimentalAPI jsonStr:".concat(n0.m0(jsonStr, "encKey", jsonStr)), null);
        if (jsonStr.length() == 0) {
            return;
        }
        m().callExperimentalAPI(jsonStr);
        int iHashCode = m().hashCode();
        u2 u2Var = vh0.c.f381648a;
        if (iHashCode != 0) {
            if (!(jsonStr.length() == 0)) {
                u2 u2Var2 = vh0.c.f381648a;
                vh0.b bVar = (vh0.b) u2Var2.get(Integer.valueOf(iHashCode));
                if (bVar == null) {
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    vh0.b bVar2 = new vh0.b(iHashCode, true, jsonStr, false);
                    m2.j("LiveCacheInfo", "setDecryptParams new, " + bVar2, null);
                    return;
                }
                bVar.f381644a = iHashCode;
                bVar.f381645b = true;
                bVar.f381646c = jsonStr;
                bVar.f381647d = false;
                m2.j("LiveCacheInfo", "setDecryptParams reuse, " + bVar, null);
                return;
            }
        }
        m2.e("LiveCacheInfo", "setDecryptParams error,key:" + iHashCode + ",decrypString:" + jsonStr, null);
    }

    public void G(y scene, int i16) {
        kotlin.jvm.internal.o.g(scene, "scene");
        d0 d0VarK = k();
        d0VarK.getClass();
        d0VarK.f423627w = scene;
        if (!d0VarK.B) {
            d0VarK.B = true;
            Map map = d0.f423610J;
            synchronized (map) {
                if (!map.containsKey(scene) || map.get(scene) == null) {
                    map.put(scene, 1);
                } else {
                    Integer num = (Integer) map.get(scene);
                    map.put(scene, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                }
            }
            d0.H.a();
        }
        this.E = i16;
    }

    public void H(g0 info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.B = info;
        jp1 jp1Var = info.f423645f;
        this.C = ah0.v.z(jp1Var != null ? jp1Var.getLong(32) : 0L, 256L);
        d0 d0VarK = k();
        f0 playStep = i();
        d0VarK.getClass();
        kotlin.jvm.internal.o.g(playStep, "playStep");
        m2.j(d0VarK.f423613f, "setPlayerInfoData info:" + info + ", playStep:" + playStep, null);
        d0VarK.f423628x = info;
        d0VarK.f423629y = playStep;
    }

    public void I(TXCloudVideoView tXCloudVideoView, di5.a aVar) {
        SurfaceView f64624g;
        TextureView videoView;
        String strB = this.f423676e.b();
        StringBuilder sb6 = new StringBuilder("BaseLiveTXPlayer setPlayerView ");
        sb6.append(tXCloudVideoView != null ? Integer.valueOf(tXCloudVideoView.hashCode()) : null);
        sb6.append(", text:");
        sb6.append((tXCloudVideoView == null || (videoView = tXCloudVideoView.getVideoView()) == null) ? null : Integer.valueOf(videoView.hashCode()));
        sb6.append(",surface:");
        sb6.append((tXCloudVideoView == null || (f64624g = tXCloudVideoView.getF64624g()) == null) ? null : Boolean.valueOf(f64624g.hasFocus()));
        m2.j(strB, sb6.toString(), null);
        if (m() instanceof yh0.i) {
            TXLivePlayer tXLivePlayerM = m();
            kotlin.jvm.internal.o.e(tXLivePlayerM, "null cannot be cast to non-null type com.tencent.mm.live.core.core.postprocessor.customrender.CustomTXLivePlayer<*>");
            ((yh0.i) tXLivePlayerM).b(tXCloudVideoView, aVar != null ? new m(aVar) : null);
        } else {
            m().setPlayerView(tXCloudVideoView);
        }
        if (tXCloudVideoView != null) {
            View f64624g2 = tXCloudVideoView.getF64624g();
            if (f64624g2 == null) {
                f64624g2 = tXCloudVideoView.getVideoView();
            }
            sb5.d dVar = this.f423677f;
            if (f64624g2 != null) {
                Activity activityC = dVar.c(f64624g2);
                View rootView = f64624g2.getRootView();
                Object layoutParams = rootView != null ? rootView.getLayoutParams() : null;
                WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
                boolean z16 = (layoutParams2 != null ? layoutParams2.type : 0) > 99;
                if (activityC != null) {
                    dVar.a(dVar.d(activityC));
                } else if (z16) {
                    dVar.a("Window");
                } else {
                    f64624g2.getViewTreeObserver().addOnGlobalLayoutListener(new sb5.c(f64624g2, dVar));
                }
            } else {
                dVar.getClass();
            }
            tXCloudVideoView.post(new o(this, tXCloudVideoView));
        }
        this.f423679h = new WeakReference(tXCloudVideoView);
    }

    public void J(boolean z16) throws JSONException {
        int i16 = z16 ? 2 : 1;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ProviderConstants.API_PATH, V2TXLiveDefInner.TXLivePropertyKey.kV2SetPreferLocalIPStack);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("mode", i16);
            jSONObject.put("params", jSONObject2);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            callExperimentalAPI(string);
        } catch (JSONException unused) {
        }
    }

    public void K(int i16) {
        m2.j(this.f423676e.b(), "BaseLiveTXPlayer setRenderMode " + i16, null);
        m().setRenderMode(i16);
    }

    public void M(String url, int i16, rz3 rz3Var, b02 b02Var, boolean z16) {
        kotlin.jvm.internal.o.g(url, "url");
        w(url, i16, rz3Var, 1, b02Var, z16);
    }

    public void N(jp1 liveInfo, b02 b02Var) {
        rz3 rz3Var;
        com.tencent.mm.protobuf.g gVar;
        kotlin.jvm.internal.o.g(liveInfo, "liveInfo");
        vi0.g0 g0Var = vi0.g0.f381988a;
        tz3 tz3Var = (tz3) liveInfo.getCustom(23);
        if (tz3Var == null || (gVar = tz3Var.f411177m) == null) {
            rz3Var = null;
        } else {
            uz3 uz3Var = new uz3();
            uz3Var.parseFrom(gVar.g());
            rz3Var = uz3Var.f412116f;
        }
        rz3 rz3Var2 = rz3Var;
        String string = liveInfo.getString(3);
        if (string == null) {
            string = "";
        }
        w.A(this, string, 1, rz3Var2, b02Var, false, 16, null);
    }

    public void O(boolean z16, boolean z17, boolean z18) {
        boolean z19;
        d0 d0Var;
        int iD;
        String str;
        ah0.v.V(new p(z17, this, z16, z18));
        d0 d0VarK = k();
        m2.j(d0VarK.f423613f, "stopPlay needClearLastImg: " + z16 + " hadReceiveFirstFrame: " + d0VarK.f423630z, null);
        o7 o7Var = (o7) bv4.n0.c(o7.class);
        long jHashCode = (long) d0VarK.hashCode();
        long j16 = d0VarK.f423625u;
        long j17 = d0VarK.f423626v;
        String sessionId = d0VarK.f423623s;
        String commentScene = d0VarK.f423624t;
        boolean z26 = d0VarK.f423630z;
        j2 j2Var = (j2) o7Var;
        j2Var.getClass();
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        if (j16 == 0) {
            d0Var = d0VarK;
            z19 = true;
        } else {
            boolean z27 = j2Var.f225525d.remove(Long.valueOf(jHashCode)) != null;
            m2.j("FinderLiveQosReportService", "onStopPlay: hadReceiveFirstFrame=" + z26 + ", hasData=" + z27 + ", commentScene=" + commentScene + ", sessionId=" + sessionId + ", objectId=" + ah0.v.t(j16) + ", liveId=" + ah0.v.t(j17) + ", tickerHashCode=" + jHashCode, null);
            if (z26 || !z27) {
                z19 = true;
            } else {
                Long l16 = (Long) j2Var.f225526e.get(Long.valueOf(jHashCode));
                if (l16 == null) {
                    l16 = 0L;
                }
                long jLongValue = l16.longValue();
                if (j16 == 0 || jLongValue <= 0) {
                    z19 = true;
                    m2.j("FinderLiveQosReportService", "reportPlayFail: error, startPlayTime=" + jLongValue + ", commentScene=" + commentScene + ", sessionId=" + sessionId + ", objectId=" + ah0.v.t(j16) + ", liveId=" + ah0.v.t(j17), null);
                } else {
                    long jC = kc.c();
                    long j18 = jC - jLongValue;
                    i62 i62Var = new i62();
                    i62Var.set(2, Long.valueOf(jLongValue));
                    i62Var.set(3, Long.valueOf(jC));
                    i62Var.set(0, Long.valueOf(j16));
                    i62Var.set(1, Long.valueOf(j17));
                    Context context = a3.f181960a;
                    if (!nt4.d.f314665h) {
                        iD = w4.d(context);
                    } else if (nt4.d.f314662e == -100) {
                        iD = w4.d(context);
                        nt4.d.f314662e = iD;
                    } else {
                        ((t0) t0.f344539d).h(new nt4.c(context), "SystemServiceCallingCache-UpdateNetWorkCache");
                        m2.j("NetWorkCache", "getIOSNetTypeFromCache, iosNetworkType = " + nt4.d.f314662e, null);
                        iD = nt4.d.f314662e;
                    }
                    i62Var.set(6, Integer.valueOf(iD));
                    i62Var.set(5, commentScene);
                    i62Var.set(4, sessionId);
                    int i16 = (int) j18;
                    i62Var.set(13, Integer.valueOf(i16));
                    i62Var.set(14, Integer.valueOf(i16));
                    z19 = true;
                    i62Var.set(15, 1);
                    m2.j("FinderLiveQosReportService", "reportPlayFail: exitCost=" + j18 + ", commentScene=" + commentScene + ", sessionId=" + sessionId + ", network_type=" + i62Var.getInteger(6) + ", objectId=" + ah0.v.t(j16) + ", liveId=" + ah0.v.t(j17), null);
                    ah0.v.V(new c2(j2Var, i62Var, "reportPlayFail"));
                }
            }
            d0Var = d0VarK;
        }
        h0 h0Var = d0Var.A;
        h0Var.f423647a = 0;
        h0Var.f423648b = 0;
        h0Var.f423649c = "";
        h0Var.f423650d = 0;
        if (d0Var.f423616i == 0) {
            d0Var.f423616i = SystemClock.elapsedRealtime();
        }
        if (z16) {
            d0Var.f423630z = false;
        }
        ((FinderPageExitPlayerDetector) tb5.f.f363403a.b(FinderPageExitPlayerDetector.class)).d(this.f423676e);
        sb5.d dVar = this.f423677f;
        String str2 = dVar.f354641c;
        if (!((str2 == null || str2.length() == 0) ? z19 : false) && dVar.f354642d > 0 && (str = dVar.f354641c) != null) {
            kotlinx.coroutines.l.d(h2.f293122d, p1.f293216c, null, new sb5.b(6, str, dVar, null), 2, null);
        }
        if (wh0.p.W == null) {
            wh0.p.W = new wh0.p();
        }
        wh0.p pVar = wh0.p.W;
        kotlin.jvm.internal.o.d(pVar);
        pVar.e();
    }

    public void P(int i16, int i17, float f16, float f17) {
        int i18;
        int i19 = this.f423687s;
        WeixinAudioJitterBufferControllerFactory weixinAudioJitterBufferControllerFactory = this.f423689u;
        if (i19 != i16) {
            long jA = i16 != 0 ? weixinAudioJitterBufferControllerFactory.a() : 0L;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ProviderConstants.API_PATH, "setAudioJitterBufferFactory");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("controllerFactory", jA);
            jSONObject.put("params", jSONObject2);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            callExperimentalAPI(string);
            this.f423687s = i16;
        }
        oh5.g gVar = this.H;
        Integer num = (Integer) ((oh5.n) gVar).getValue();
        xb5.p[] pVarArr = xb5.p.f422302d;
        if (num != null && num.intValue() == 1 && (i18 = this.f423686r) > 0 && i18 < 5000) {
            i17 = 2;
        }
        m2.j("WaveJBM:", "BaseLiveTXPlayer updateAudioJitterBufferConfigs: waveJbmFlag:" + i16 + ", waveJbmMode:" + i17 + ", waveJbmMinSpeed:" + f16 + ", waveJbmMaxSpeed:" + f17 + ", waveJbmFactoryInstance:" + weixinAudioJitterBufferControllerFactory, null);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(ProviderConstants.API_PATH, "SetJitterBufferConfigs");
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("wavejbmMode", i17);
        jSONObject4.put("wavejbmMinSpeedRate", Float.valueOf(f16));
        jSONObject4.put("wavejbmMaxSpeedRate", Float.valueOf(f17));
        jSONObject4.put("wavejbmLowDelayMode", (Integer) ((oh5.n) gVar).getValue());
        jSONObject4.put("wavejbmInitialDelay", this.f423686r);
        jSONObject3.put("params", jSONObject4);
        String string2 = jSONObject3.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        weixinAudioJitterBufferControllerFactory.c(string2);
        this.f423688t = true;
    }

    public void a(x listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        ArrayList arrayList = this.f423678g;
        arrayList.remove(listener);
        arrayList.add(listener);
        m2.j(this.f423676e.b(), "addStateChangeListener listener: " + listener, null);
    }

    public abstract TXLivePlayer c(Context context);

    @Override // xh0.w
    public void callExperimentalAPI(String jsonStr) {
        kotlin.jvm.internal.o.g(jsonStr, "jsonStr");
        m2.j("BaseLiveTXPlayer", "callExperimentalAPI jsonStr:".concat(jsonStr), null);
        if (jsonStr.length() == 0) {
            return;
        }
        m().callExperimentalAPI(jsonStr);
    }

    public boolean d(boolean z16) {
        return m().enableHardwareDecode(z16);
    }

    public void e(String commentScene, String sessionId, long j16) {
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        try {
            boolean z16 = true;
            if (commentScene.length() == 0) {
                m2.j("BaseLiveTXPlayer", "endExternalDataReport but commentScene is empty!", null);
                return;
            }
            StringBuilder sb6 = new StringBuilder("CommentScene=" + commentScene + ';');
            if (sessionId.length() <= 0) {
                z16 = false;
            }
            if (z16) {
                sb6.append("EnterSessionID=" + sessionId + ';');
            }
            StringBuilder sb7 = new StringBuilder("LiveType=");
            sb7.append(g());
            sb7.append(";PlayerScene=");
            sb7.append(this.E);
            sb7.append(";IsSmallScale=");
            b02 b02Var = this.K;
            sb7.append(b02Var != null ? b02Var.getInteger(5) : 0);
            sb7.append(';');
            sb6.append(sb7.toString());
            sb6.append("FirstFrameMS=" + j16 + ';');
            this.A.append(sb6.toString());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ProviderConstants.API_PATH, "reportExternalBusinessData");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("endReportData", sb6.toString());
            jSONObject.put("params", jSONObject2);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            callExperimentalAPI(string);
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap f(android.graphics.Bitmap.Config r5) {
        /*
            r4 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.o.g(r5, r0)
            boolean r0 = r4.u()
            r1 = 0
            if (r0 == 0) goto L33
            com.tencent.rtmp.TXLivePlayer r0 = r4.m()
            boolean r2 = r0 instanceof yh0.i
            if (r2 == 0) goto L17
            yh0.i r0 = (yh0.i) r0
            goto L18
        L17:
            r0 = r1
        L18:
            if (r0 == 0) goto L2f
            java.lang.String r2 = "CustomRender.CustomTXLivePlayer"
            java.lang.String r3 = "setPlayerView with function"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            boolean r2 = r0.f436888a
            if (r2 == 0) goto L2f
            yh0.o r0 = r0.f436889b
            if (r0 == 0) goto L2f
            android.graphics.Bitmap r5 = r0.h8(r5)
            goto L30
        L2f:
            r5 = r1
        L30:
            if (r5 == 0) goto L33
            return r5
        L33:
            java.lang.ref.WeakReference r5 = r4.f423679h
            if (r5 == 0) goto L49
            java.lang.Object r5 = r5.get()
            com.tencent.rtmp.ui.TXCloudVideoView r5 = (com.tencent.rtmp.ui.TXCloudVideoView) r5
            if (r5 == 0) goto L49
            android.view.TextureView r5 = r5.getVideoView()
            if (r5 == 0) goto L49
            android.graphics.Bitmap r1 = r5.getBitmap()
        L49:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: xh0.t.f(android.graphics.Bitmap$Config):android.graphics.Bitmap");
    }

    public final void finalize() {
        m2.j(this.f423676e.b(), "finalize invoke", null);
        TXLivePlayer tXLivePlayerM = m();
        yh0.x xVar = tXLivePlayerM instanceof yh0.x ? (yh0.x) tXLivePlayerM : null;
        if (xVar != null) {
            ((FinderNewLivePlayerDetector) tb5.f.f363403a.b(FinderNewLivePlayerDetector.class)).d(xVar.f436936c);
            ((yh0.p) xVar.f436889b).release();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x004e, code lost:
    
        if (r5.C != false) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g() {
        /*
            r5 = this;
            int r0 = r5.D
            r1 = 3
            r2 = 1
            if (r0 != r2) goto L7
            goto L51
        L7:
            xh0.g0 r0 = r5.B
            r3 = 73
            r4 = 0
            if (r0 == 0) goto L1f
            wq4.jp1 r0 = r0.f423645f
            if (r0 == 0) goto L1f
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r3)
            wq4.hu1 r0 = (wq4.hu1) r0
            if (r0 == 0) goto L1f
            int r0 = r0.getInteger(r4)
            goto L20
        L1f:
            r0 = r4
        L20:
            if (r0 == r2) goto L2d
            r2 = 2
            if (r0 == r2) goto L2b
            if (r0 == r1) goto L29
        L27:
            r1 = r4
            goto L51
        L29:
            r1 = 5
            goto L51
        L2b:
            r1 = r2
            goto L51
        L2d:
            xh0.g0 r0 = r5.B
            if (r0 == 0) goto L47
            wq4.jp1 r0 = r0.f423645f
            if (r0 == 0) goto L47
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r3)
            wq4.hu1 r0 = (wq4.hu1) r0
            if (r0 == 0) goto L47
            int r0 = r0.getInteger(r2)
            r1 = 8
            if (r0 != r1) goto L47
            r0 = r2
            goto L48
        L47:
            r0 = r4
        L48:
            if (r0 == 0) goto L4c
            r0 = 4
            return r0
        L4c:
            boolean r0 = r5.C
            if (r0 == 0) goto L27
            goto L2b
        L51:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: xh0.t.g():int");
    }

    @Override // sb5.m
    public sb5.k getEventDetectorAdapter() {
        return this.f423677f;
    }

    public final int h() {
        return ((Number) ((oh5.n) this.f423692x).getValue()).intValue();
    }

    public final f0 i() {
        return (f0) this.G.getValue();
    }

    public long j() {
        long j16;
        long jC = this.M;
        if (jC == 0) {
            jC = kc.c();
            j16 = this.L;
        } else {
            j16 = this.L;
        }
        return jC - j16;
    }

    public final d0 k() {
        return (d0) this.f423685q.getValue();
    }

    public TXCloudVideoView l() {
        WeakReference weakReference = this.f423679h;
        if (weakReference != null) {
            return (TXCloudVideoView) weakReference.get();
        }
        return null;
    }

    public TXLivePlayer m() {
        return (TXLivePlayer) this.R.getValue();
    }

    @Override // xh0.w
    public void n(Surface surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }

    public final void o() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_live_audio_jbm_param_part1_android, -1);
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_live_audio_jbm_param_part2_android, -1);
        int i16 = (iSa <= -1 || iSa2 <= -1) ? 0 : (iSa / 10000000) % 10;
        m2.j("WaveJBM:", "BaseLiveTXPlayer init wavejbm configs: Xparams:" + iSa + ',' + iSa2 + ",initWaveJbmFlag:" + i16 + ",initWavejbmMode:1,initWavejbmMinSpeed:0.5,initWavejbmMaxSpeed:1.5", null);
        P(i16, 1, 0.5f, 1.5f);
    }

    public void p(String commentScene, String sessionId, int i16, int i17) throws JSONException {
        long jElapsedRealtime;
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        try {
            this.C = ah0.v.y(i16, 2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ProviderConstants.API_PATH, "reportExternalBusinessData");
            JSONObject jSONObject2 = new JSONObject();
            StringBuilder sb6 = new StringBuilder("CommentScene=" + commentScene + ";EnterSessionID=" + sessionId + ';');
            StringBuilder sb7 = new StringBuilder("LiveType=");
            sb7.append(g());
            sb7.append(";PlayerScene=");
            sb7.append(this.E);
            sb7.append(";IsSmallScale=");
            b02 b02Var = this.K;
            sb7.append(b02Var != null ? b02Var.getInteger(5) : 0);
            sb7.append(';');
            sb6.append(sb7.toString());
            if (i16 != 0) {
                sb6.append("AnchorStatus=" + i16 + ';');
            }
            if (i17 > 0) {
                sb6.append("DelayMs=" + i17 + ';');
            }
            b bVar = (b) ((oh5.n) this.F).getValue();
            if (bVar.f423600a <= 0) {
                jElapsedRealtime = 0;
            } else {
                jElapsedRealtime = bVar.f423601b;
                if (jElapsedRealtime <= 0) {
                    jElapsedRealtime = SystemClock.elapsedRealtime() - bVar.f423600a;
                    bVar.f423601b = jElapsedRealtime;
                }
            }
            if (jElapsedRealtime > 0) {
                sb6.append("SwitchFrameMs=" + jElapsedRealtime + ';');
            }
            jSONObject2.put("intervalReportData", sb6.toString());
            jSONObject.put("params", jSONObject2);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            callExperimentalAPI(string);
        } catch (JSONException unused) {
        }
    }

    @Override // xh0.w
    public void q(TXCloudVideoView glRootView, int i16, int i17) {
        kotlin.jvm.internal.o.g(glRootView, "glRootView");
    }

    @Override // xh0.w
    public void r(int i16, int i17) {
    }

    public boolean u() {
        return m().isPlaying();
    }

    public void v(boolean z16) {
        w.s(this, false, false, false, 6, null);
        ah0.v.V(new h(this));
        m2.j(this.f423676e.b(), "BaseLiveTXPlayer pause curPlayerUrl: " + this.f423681m + " curStreamType: " + this.f423683o + " isInitiative: " + z16, null);
        if (z16) {
            qh0.g gVar = qh0.g.f336979a;
            if (qh0.g.f336980b != null) {
                nc.f334681a.c();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:397:0x00f1, code lost:
    
        if (r15 == ii0.e.f270151h) goto L398;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:351:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0840  */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(java.lang.String r33, int r34, wq4.rz3 r35, int r36, wq4.b02 r37, boolean r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xh0.t.w(java.lang.String, int, wq4.rz3, int, wq4.b02, boolean):void");
    }

    public void x() {
        TXLivePlayer tXLivePlayerM = m();
        yh0.x xVar = tXLivePlayerM instanceof yh0.x ? (yh0.x) tXLivePlayerM : null;
        if (xVar != null) {
            ((FinderNewLivePlayerDetector) tb5.f.f363403a.b(FinderNewLivePlayerDetector.class)).d(xVar.f436936c);
            ((yh0.p) xVar.f436889b).release();
        }
    }

    public void z(x listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f423678g.remove(listener);
        m2.j(this.f423676e.b(), "removeStateChangeListener listener: " + listener, null);
    }
}
