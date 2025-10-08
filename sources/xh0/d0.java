package xh0;

import android.os.Bundle;
import android.os.SystemClock;
import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveCdnPlayTimeCostStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLiveConstants;
import f12.h2;
import f12.j2;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.q2;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.o7;
import x52.nl;

/* loaded from: classes13.dex */
public final class d0 implements ITXLivePlayListener {
    public static long I;
    public static q2 L;
    public final h0 A;
    public boolean B;
    public String C;
    public int D;
    public final i2 E;
    public final e3 F;
    public ITXLivePlayListener G;

    /* renamed from: d */
    public final w f423611d;

    /* renamed from: e */
    public final boolean f423612e;

    /* renamed from: f */
    public final String f423613f;

    /* renamed from: g */
    public final FinderLiveCdnPlayTimeCostStruct f423614g;

    /* renamed from: h */
    public long f423615h;

    /* renamed from: i */
    public long f423616i;

    /* renamed from: m */
    public long f423617m;

    /* renamed from: n */
    public long f423618n;

    /* renamed from: o */
    public long f423619o;

    /* renamed from: p */
    public long f423620p;

    /* renamed from: q */
    public long f423621q;

    /* renamed from: r */
    public int f423622r;

    /* renamed from: s */
    public String f423623s;

    /* renamed from: t */
    public String f423624t;

    /* renamed from: u */
    public long f423625u;

    /* renamed from: v */
    public long f423626v;

    /* renamed from: w */
    public y f423627w;

    /* renamed from: x */
    public g0 f423628x;

    /* renamed from: y */
    public f0 f423629y;

    /* renamed from: z */
    public boolean f423630z;
    public static final b0 H = new b0(null);

    /* renamed from: J */
    public static final Map f423610J = Collections.synchronizedMap(new HashMap());
    public static final Map K = Collections.synchronizedMap(new HashMap());

    public d0(w player, boolean z16) {
        kotlin.jvm.internal.o.g(player, "player");
        this.f423611d = player;
        this.f423612e = z16;
        this.f423613f = "LiveTXPlayerTicker_" + hashCode();
        this.f423614g = new FinderLiveCdnPlayTimeCostStruct();
        this.f423622r = 1;
        this.f423623s = "";
        this.f423624t = "";
        this.f423627w = y.f423695e;
        this.A = new h0(0, 0, "", 0);
        this.C = "";
        i2 i2VarA = h3.a(0);
        this.E = i2VarA;
        this.F = kotlinx.coroutines.flow.l.b(i2VarA);
    }

    public final void a(String str) throws JSONException {
        m2.j(this.f423613f, "recordFirstFrame: source=" + str + ", firstIFrameStamp=" + this.f423619o, null);
        if (this.f423619o == 0) {
            this.f423619o = SystemClock.elapsedRealtime();
            if (kotlin.jvm.internal.o.b(str, "Local")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(ProviderConstants.API_PATH, "externalNotifyCustomRenderFirstFrameEvent");
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                this.f423611d.callExperimentalAPI(string);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xh0.d0.b():void");
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
        j2 j2Var;
        j2 j2Var2;
        long j16;
        String str;
        long j17;
        String str2;
        ITXLivePlayListener iTXLivePlayListener = this.G;
        if (iTXLivePlayListener != null) {
            iTXLivePlayListener.onNetStatus(bundle);
        }
        if (bundle != null) {
            bundle.putLong("NET_STATUS_START_TIME", this.f423617m);
        }
        o7 o7Var = (o7) n0.c(o7.class);
        long jHashCode = hashCode();
        long j18 = this.f423625u;
        long j19 = this.f423626v;
        String sessionId = this.f423623s;
        String commentScene = this.f423624t;
        String tagName = this.C;
        int i16 = this.D;
        j2 j2Var3 = (j2) o7Var;
        j2Var3.getClass();
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        kotlin.jvm.internal.o.g(tagName, "tagName");
        if (j18 == 0 || bundle == null) {
            return;
        }
        HashMap map = j2Var3.f225525d;
        if (!map.containsKey(Long.valueOf(jHashCode))) {
            m2.j("FinderLiveQosReportService", "onNetStatus: this live is not playing, commentScene=" + commentScene + ", sessionId=" + sessionId + ", objectId=" + ah0.v.t(j18) + ", liveId=" + ah0.v.t(j19) + ", tickerHashCode=" + jHashCode, null);
            return;
        }
        if (!kotlin.jvm.internal.o.b(map.get(Long.valueOf(jHashCode)), Boolean.TRUE)) {
            m2.j("FinderLiveQosReportService", "onNetStatus: this live has not render first frame, commentScene=" + commentScene + ", sessionId=" + sessionId + ", objectId=" + ah0.v.t(j18) + ", liveId=" + ah0.v.t(j19) + ", tickerHashCode=" + jHashCode, null);
            return;
        }
        int i17 = bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_FPS);
        int i18 = bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_LIGHT_BLOCK_COUNT);
        int i19 = bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_MEDIUM_BLOCK_COUNT);
        int i26 = bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_LARGE_BLOCK_COUNT);
        int i27 = bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_BLOCK_TIME);
        int i28 = bundle.getInt(TXLiveConstants.NET_STATUS_NET_SPEED);
        nl nlVar = nl.f420402a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.D).getValue()).p()).intValue();
        boolean z16 = false;
        if (iIntValue > 0) {
            j2Var = j2Var3;
            if ((j19 != 0 && j2Var.f225533o.contains(Long.valueOf(j19))) || wk5.n0.y(sessionId, "FinderTab_", false)) {
                z16 = true;
            }
        } else {
            j2Var = j2Var3;
        }
        boolean z17 = z16;
        if (z17) {
            str = sessionId;
            j2Var2 = j2Var;
            j17 = j18;
            str2 = commentScene;
            j16 = j19;
            ah0.v.N("FinderLiveQosReportService", new h2(j2Var, iIntValue, j19, bundle, i17, i28, tagName, i16));
        } else {
            j2Var2 = j2Var;
            j16 = j19;
            str = sessionId;
            j17 = j18;
            str2 = commentScene;
        }
        ah0.v.V(new f12.i2(j2Var2, jHashCode, i17, i18, i19, i26, i27, i28, str2, str, z17, iIntValue, j17, j16));
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) throws JSONException {
        String str = this.f423613f;
        if (i16 == 2003) {
            m2.j(str, "PLAY_EVT_RCV_FIRST_I_FRAME " + this.G, null);
            f0 f0Var = this.f423629y;
            if (f0Var != null) {
                f0Var.f423638e = true;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                f0Var.f423636c = jElapsedRealtime;
                f0Var.a("FirstFrame", jElapsedRealtime);
                long j16 = f0Var.f423635b;
                if (j16 > 0) {
                    f0Var.f423637d = f0Var.f423636c - j16;
                    f0Var.f423635b = 0L;
                }
            }
        }
        w wVar = this.f423611d;
        h0 h0Var = this.A;
        if (i16 == -2307) {
            h0Var.f423647a = TXLiveConstants.PLAY_ERR_STREAM_SWITCH_FAIL;
            h0Var.f423648b = 0;
            String str2 = ((t) wVar).f423681m;
            kotlin.jvm.internal.o.g(str2, "<set-?>");
            h0Var.f423649c = str2;
        } else if (i16 == -2304) {
            h0Var.f423647a = -2304;
            h0Var.f423648b = 0;
            String str3 = ((t) wVar).f423681m;
            kotlin.jvm.internal.o.g(str3, "<set-?>");
            h0Var.f423649c = str3;
        } else if (i16 == -2301) {
            h0Var.f423647a = TXLiveConstants.PLAY_ERR_NET_DISCONNECT;
            h0Var.f423648b = bundle != null ? bundle.getInt("disconnected_code") : 0;
            String str4 = ((t) wVar).f423681m;
            kotlin.jvm.internal.o.g(str4, "<set-?>");
            h0Var.f423649c = str4;
        } else if (i16 != 2001) {
            boolean z16 = this.f423612e;
            if (i16 == 2033) {
                m2.j(str, "onPlayEvent: PLAY_EVT_RENDER_FIRST_FRAME_ON_VIEW, useCustomRender=" + z16 + ", firstFrameRenderTimeStamp=" + this.f423620p, null);
                if (this.f423620p == 0) {
                    this.f423620p = SystemClock.elapsedRealtime();
                    b();
                }
                f0 f0Var2 = this.f423629y;
                if (f0Var2 != null) {
                    f0Var2.a("FirstRender", SystemClock.elapsedRealtime());
                }
            } else if (i16 == 2103) {
                h0Var.f423647a = TXLiveConstants.PLAY_WARNING_RECONNECT;
                h0Var.f423648b = bundle != null ? bundle.getInt("disconnected_code") : 0;
                String str5 = ((t) wVar).f423681m;
                kotlin.jvm.internal.o.g(str5, "<set-?>");
                h0Var.f423649c = str5;
            } else if (i16 == 999999) {
                m2.j(str, "onPlayEvent: PLAY_EVT_LOCAL_AFTER_RENDER_FIRST_FRAME, useCustomRender=" + z16, null);
                if (z16) {
                    a("Local");
                }
            } else if (i16 == 2003) {
                m2.j(str, "onPlayEvent: PLAY_EVT_RCV_FIRST_I_FRAME, useCustomRender" + z16, null);
                if (!z16) {
                    a("sdk");
                    b();
                }
                this.f423630z = true;
            } else if (i16 == 2004) {
                m2.j(str, "onPlayEvent: PLAY_EVT_PLAY_BEGIN", null);
                f0 f0Var3 = this.f423629y;
                if (f0Var3 != null) {
                    f0Var3.a("playBegin", SystemClock.elapsedRealtime());
                }
                this.f423621q = SystemClock.elapsedRealtime();
            }
        } else {
            m2.j(str, "onPlayEvent: PLAY_EVT_CONNECT_SUCC", null);
            f0 f0Var4 = this.f423629y;
            if (f0Var4 != null) {
                f0Var4.a("connectSuc", SystemClock.elapsedRealtime());
            }
            this.f423618n = SystemClock.elapsedRealtime();
        }
        if (i16 != 999999) {
            ((g3) this.E).i(Integer.valueOf(i16));
            ITXLivePlayListener iTXLivePlayListener = this.G;
            if (iTXLivePlayListener != null) {
                iTXLivePlayListener.onPlayEvent(i16, bundle);
            }
        }
        if (i16 != 2012) {
            vi0.g0 g0Var = vi0.g0.f381988a;
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            m2.j(str, "onPlayEvent:" + i16 + ' ', null);
        }
    }
}
