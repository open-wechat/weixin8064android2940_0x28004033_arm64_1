package ei0;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraAccessException;
import android.opengl.EGLContext;
import android.os.Bundle;
import android.os.Looper;
import android.util.Size;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.live2.impl.V2TXLiveProperty;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.LiveVisitorExceptionClientStruct;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.live.core.core.trtc.screencast.LiveScreenCastForegroundService;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;
import com.tencent.trtc.TRTCCloudListener;
import com.tencent.xweb.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.r3;
import md2.k4;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.nc;
import ri0.a2;
import ri0.u1;
import ri0.w1;
import v52.g5;
import wm4.d2;
import wm4.v2;
import wq4.lg1;
import wq4.mz3;
import wq4.rz3;
import x52.c2;
import zd2.p2;

/* loaded from: classes3.dex */
public abstract class v0 implements sh0.h, gi0.f, ki0.a0, jn0.d, qi0.a {
    public sh0.i A;
    public long A1;
    public sh0.i B;
    public long B1;
    public vh0.i C;
    public float C1;
    public final vh0.p D;
    public float D1;
    public boolean E;
    public final wm4.z0 F;
    public final wm4.y0 G;
    public final wm4.s0 H;
    public final oh5.g I;

    /* renamed from: J */
    public long f221483J;
    public int K;
    public TXAudioEffectManager.AudioMusicParam L;
    public lg1 M;
    public boolean N;
    public int P;
    public int Q;
    public boolean R;
    public final vh0.d S;
    public int T;
    public int U;
    public final oh5.g V;
    public ITPPlayer W;
    public final kotlinx.coroutines.x0 X;
    public String Y;
    public Integer Z;

    /* renamed from: d */
    public final boolean f221484d;

    /* renamed from: e */
    public final boolean f221485e;

    /* renamed from: h */
    public boolean f221488h;

    /* renamed from: l1 */
    public final a f221490l1;

    /* renamed from: m */
    public gi0.e f221491m;

    /* renamed from: p */
    public final qi0.n f221494p;

    /* renamed from: p0 */
    public int f221495p0;

    /* renamed from: p1 */
    public final LinkedList f221496p1;

    /* renamed from: q */
    public j1 f221497q;

    /* renamed from: q1 */
    public final c f221498q1;

    /* renamed from: r */
    public final ri0.j0 f221499r;

    /* renamed from: r1 */
    public final List f221500r1;

    /* renamed from: s */
    public final ri0.l0 f221501s;

    /* renamed from: s1 */
    public final List f221502s1;

    /* renamed from: t */
    public final sh0.f f221503t;

    /* renamed from: t1 */
    public final List f221504t1;

    /* renamed from: u */
    public LivePreviewView f221505u;

    /* renamed from: u1 */
    public Boolean f221506u1;

    /* renamed from: v */
    public wm0.o f221507v;

    /* renamed from: v1 */
    public fi0.h f221508v1;

    /* renamed from: w */
    public wm0.c f221509w;

    /* renamed from: w1 */
    public TXAudioEffectManager.AudioMusicParam f221510w1;

    /* renamed from: x */
    public boolean f221511x;

    /* renamed from: x0 */
    public boolean f221512x0;

    /* renamed from: x1 */
    public long f221513x1;

    /* renamed from: y */
    public sh0.i f221514y;

    /* renamed from: y0 */
    public w0 f221515y0;

    /* renamed from: y1 */
    public boolean f221516y1;

    /* renamed from: z */
    public sh0.i f221517z;

    /* renamed from: z1 */
    public Boolean f221518z1;

    /* renamed from: f */
    public final q3 f221486f = new q3(Looper.getMainLooper());

    /* renamed from: g */
    public final oh5.g f221487g = oh5.h.a(new t0(this));

    /* renamed from: i */
    public final oh5.g f221489i = oh5.h.a(new u0(this));

    /* renamed from: n */
    public final TRTCCloudDef.TRTCVideoFrame f221492n = new TRTCCloudDef.TRTCVideoFrame();

    /* renamed from: o */
    public final TRTCCloudDef.TRTCTexture f221493o = new TRTCCloudDef.TRTCTexture();

    public v0(boolean z16, boolean z17) {
        this.f221484d = z16;
        this.f221485e = z17;
        new TRTCCloudDef.TRTCAudioFrame();
        this.f221494p = new qi0.n(this);
        ri0.j0 j0Var = new ri0.j0(z16, z17);
        this.f221499r = j0Var;
        this.f221501s = new ri0.l0(z16);
        this.f221503t = new sh0.t(this, j0Var);
        this.f221511x = true;
        vh0.p pVar = new vh0.p();
        this.D = pVar;
        wm4.z0 z0Var = new wm4.z0();
        this.F = z0Var;
        ((kc0.k) ((lc0.a0) bv4.n0.c(lc0.a0.class))).getClass();
        this.G = new d2(z0Var);
        ((kc0.k) ((lc0.a0) bv4.n0.c(lc0.a0.class))).getClass();
        this.H = new wm4.d1(z0Var);
        this.I = oh5.h.a(e.f221392d);
        this.K = 5;
        this.P = 15;
        vh0.d dVar = new vh0.d(0, 1, null);
        this.S = dVar;
        this.T = 0;
        this.U = 100;
        this.V = oh5.h.a(new q(this));
        this.X = kotlinx.coroutines.y0.a(((b3) r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c).plus(new kotlinx.coroutines.w0("Sei_Message_Handler")));
        this.f221490l1 = new a(this);
        this.f221496p1 = new LinkedList();
        this.f221498q1 = new c(this);
        this.f221500r1 = new ArrayList();
        this.f221502s1 = new ArrayList();
        this.f221504t1 = new ArrayList();
        m2.j("MicroMsg.LiveCore", "live anchor use trtc,ver:" + TRTCCloud.getSDKVersion(), null);
        String debugText = "use trtc sdk,ver:" + TRTCCloud.getSDKVersion();
        kotlin.jvm.internal.o.g(debugText, "debugText");
        m2.j("MicroMsg.LiveCore", debugText, null);
        vi0.g0.f381988a.f(pVar.f381738l);
        dVar.f381649a = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_live_mic_wave_threshold, 20);
        j0Var.t(new ri0.a0(j0Var, z0Var));
    }

    public static TXAudioEffectManager.AudioMusicParam F(v0 v0Var, int i16, String str, boolean z16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: genAudioMusicParam");
        }
        if ((i18 & 4) != 0) {
            z16 = true;
        }
        if ((i18 & 8) != 0) {
            i17 = 0;
        }
        v0Var.getClass();
        TXAudioEffectManager.AudioMusicParam audioMusicParam = new TXAudioEffectManager.AudioMusicParam(i16, str);
        audioMusicParam.publish = z16;
        audioMusicParam.loopCount = i17;
        if (i16 == 0) {
            audioMusicParam.f27776id = new Random().nextInt();
            m2.j("MicroMsg.LiveCore", "generated random id " + audioMusicParam.f27776id + " for music play", null);
        }
        return audioMusicParam;
    }

    public static final int q(v0 v0Var) {
        boolean z16;
        if (v0Var.T != 1) {
            return 1080;
        }
        String lowerCase = vn.w0.m().toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_finder_live_capture_res_white_list_android, "", true);
        String strFa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_finder_live_capture_res_black_list_android, "", true);
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_live_capture_res_enum_android, 114);
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_live_cpu_capacity_thres_android, 60);
        String strAa = ((v2) ((lc0.s) bv4.n0.c(lc0.s.class))).aa(lc0.u.f297412g, "FaceBeautyLevel");
        if (strAa == null || strAa.length() == 0) {
            m2.j("MicroMsg.LiveCore", "xnet miss", null);
            z16 = false;
        } else {
            z16 = true ^ (x8.B1(strAa) == 1.0f);
            m2.j("MicroMsg.LiveCore", "xnet isLowDevice:" + z16, null);
        }
        ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        int iIntValue = ((Number) ((o32.g) ((oh5.n) c2.f420116m).getValue()).p()).intValue();
        if (iIntValue <= 0) {
            iIntValue = TAVExporter.VIDEO_EXPORT_WIDTH;
            if (!z16) {
                if (!x8.K0(strFa)) {
                    kotlin.jvm.internal.o.d(strFa);
                    if (wk5.n0.y(strFa, lowerCase, false)) {
                        m2.j("MicroMsg.LiveCore", "resolution white list:".concat(strFa), null);
                        if (iSa != 110) {
                            if (iSa != 112) {
                                return 1080;
                            }
                        }
                        return TAVPlayer.VIDEO_PLAYER_WIDTH;
                    }
                }
                if (!x8.K0(strFa2)) {
                    kotlin.jvm.internal.o.d(strFa2);
                    if (wk5.n0.y(strFa2, lowerCase, false)) {
                        m2.j("MicroMsg.LiveCore", "resolution black list:".concat(strFa2), null);
                    }
                }
                int iA = vn.r.a() & 255;
                m2.j("MicroMsg.LiveCore", "camera param prepare. exptResolution:" + iSa + " exptCpuThreshold:" + iSa2 + " cpuCapacity:" + iA, null);
                if (iA > iSa2) {
                    if (iSa != 110) {
                        if (iSa != 112) {
                            return 1080;
                        }
                    }
                    return TAVPlayer.VIDEO_PLAYER_WIDTH;
                }
            }
        }
        return iIntValue;
    }

    public static final void r(v0 v0Var, String str, lm0.c cVar) {
        if (!v0Var.E) {
            m2.j("MicroMsg.LiveCore", str + " skip sendCustomVideoData by isPushing:" + v0Var.E, null);
            return;
        }
        if (v0Var.f221516y1) {
            m2.j("MicroMsg.LiveCore", str + " skip sendCustomVideoData by isBlockPushingByScreenCastModeInPrepare:" + v0Var.f221516y1, null);
            ah0.z.a(np2.b.f313277b, "BlockPushingByScreenCastModeInPrepare", false, null, null, false, false, null, 124, null);
            return;
        }
        if (kotlin.jvm.internal.o.b(Boolean.valueOf(v0Var.U()), v0Var.f221518z1)) {
            v0Var.B1 = System.currentTimeMillis();
        } else {
            Boolean bool = v0Var.f221518z1;
            if (bool != null) {
                long j16 = v0Var.A1;
                if (j16 != 0) {
                    long j17 = v0Var.B1;
                    if (j17 != 0) {
                        long j18 = j17 - j16;
                        if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
                            v0Var.C1 += j18;
                            m2.j("MicroMsg.LiveCore", "#recordCameraUseTime backCameraUseSeconds:" + v0Var.C1, null);
                        } else {
                            v0Var.D1 += j18;
                            m2.j("MicroMsg.LiveCore", "#recordCameraUseTime frontCameraUseSeconds:" + v0Var.D1, null);
                        }
                    }
                }
            }
            v0Var.f221518z1 = Boolean.valueOf(v0Var.U());
            v0Var.A1 = System.currentTimeMillis();
            v0Var.B1 = 0L;
        }
        vh0.p pVar = v0Var.D;
        boolean z16 = pVar.f381735i;
        ri0.j0 renderManager = v0Var.f221499r;
        if (z16 && v0Var.f221484d) {
            m2.j("MicroMsg.LiveCore", str + " skip sendCustomVideoData by isDocMode:" + pVar.f381735i, null);
            i1 i1VarO = v0Var.O();
            i1VarO.getClass();
            kotlin.jvm.internal.o.g(renderManager, "renderManager");
            lm0.c previewTexture = renderManager.getPreviewTexture();
            if (previewTexture != null) {
                if (previewTexture.f298751m != i1VarO.f221436l.getWidth() || previewTexture.f298752n != i1VarO.f221436l.getHeight()) {
                    i1VarO.f221436l = new Size(previewTexture.f298751m, previewTexture.f298752n);
                }
                ri0.z0 z0Var = i1VarO.f221430f;
                if (z0Var != null) {
                    z0Var.e(previewTexture.f298746e, i1VarO.f221435k, i1VarO.f221436l, i1VarO.f221437m);
                    return;
                }
                return;
            }
            return;
        }
        if (cVar == null) {
            m2.e("MicroMsg.LiveCore", str + " sendCustomVideoData but render preview texture is null!", null);
            return;
        }
        EGLContext eGLContext = renderManager.getEGLContext();
        if (eGLContext != null) {
            v0Var.p0(eGLContext, cVar.f298746e, cVar.f298751m, cVar.f298752n, 0L, v0Var.f221485e);
            return;
        }
        if (v0Var.f221511x) {
            sh0.g gVar = qh0.g.f336980b;
            if (gVar != null) {
                ((g5) gVar).aa("sendCustomVideoData_error1", false);
            }
            v0Var.f221511x = false;
        }
        m2.e("MicroMsg.LiveCore", str + " sendCustomVideoData but glContext is null!", null);
    }

    public static final String s(v0 v0Var, byte[] bArr) {
        v0Var.getClass();
        String str = new String(bArr, wk5.c.f393260a);
        String strO0 = wk5.n0.o0(str, "\\0", str);
        if (!(strO0.length() == str.length() + (-2))) {
            strO0 = null;
        }
        return strO0 == null ? str : strO0;
    }

    public static final void t(v0 v0Var, String str) {
        v0Var.getClass();
        m2.j("MicroMsg.LiveCore", "#progressGestureSeiInfo " + str, null);
        li0.a aVarA = li0.b.f298268a.a(str);
        if (aVarA != null) {
            Iterator it = ((ArrayList) v0Var.f221500r1).iterator();
            while (it.hasNext()) {
                ((di5.b) it.next()).S(aVarA.f298258a, Float.valueOf(aVarA.f298259b), aVarA.f298260c, aVarA.f298261d, Float.valueOf(aVarA.f298262e), Float.valueOf(aVarA.f298263f), Float.valueOf(aVarA.f298264g), Float.valueOf(aVarA.f298265h), aVarA.f298266i, aVarA.f298267j);
            }
        }
    }

    public static final void u(v0 v0Var, JSONObject jSONObject) {
        v0Var.getClass();
        m2.j("MicroMsg.LiveCore", "#progressScreenCastGameSeiInfo " + jSONObject, null);
        int iOptInt = jSONObject.optInt("recordScreenScene", 0);
        Iterator it = ((ArrayList) v0Var.f221502s1).iterator();
        while (it.hasNext()) {
            di5.l lVar = (di5.l) it.next();
            boolean z16 = true;
            if (iOptInt != 1) {
                z16 = false;
            }
            lVar.invoke(Boolean.valueOf(z16));
        }
    }

    public static final void v(v0 v0Var, lf0.g gVar, String str) {
        v0Var.getClass();
        Bundle bundle = new Bundle();
        sh0.v vVar = sh0.v.f356151e;
        v0Var.n0(16, gVar.optString("d"));
        bundle.putString("live_cdn_sei_msg", gVar.optString("d"));
        bundle.putString("live_link_mic_info_in_anchor_sei_msg", gVar.optString("m"));
        bundle.putString("live_link_mic_info_in_anchor_sei_msg_am", gVar.optString("am"));
        bundle.putString("LIVE_LINK_MIC_INFO_FULL_SEI_MSG", str);
        sh0.i iVar = v0Var.A;
        if (iVar != null) {
            iVar.callback(20, bundle);
        }
    }

    public final void A(boolean z16) {
        B(!z16);
        lf0.g gVar = new lf0.g();
        gVar.h(ProviderConstants.API_PATH, "enableBlackStream");
        lf0.g gVar2 = new lf0.g();
        gVar2.r("enable", z16);
        gVar2.o("width", 96);
        gVar2.o("height", 160);
        gVar.h("params", gVar2);
        y(gVar.toString());
        if (!z16) {
            gi0.e eVar = this.f221491m;
            if (eVar != null) {
                eVar.c(this.D.e());
                return;
            }
            return;
        }
        sh0.h.b(this, null, 0, 2, null);
        gi0.e eVar2 = this.f221491m;
        if (eVar2 != null) {
            eVar2.d();
        }
    }

    public void A0() {
        StringBuilder sb6 = new StringBuilder("stopBgMusic path:");
        TXAudioEffectManager.AudioMusicParam audioMusicParam = this.L;
        sb6.append(audioMusicParam != null ? audioMusicParam.path : null);
        sb6.append(", publish:");
        TXAudioEffectManager.AudioMusicParam audioMusicParam2 = this.L;
        sb6.append(audioMusicParam2 != null ? Boolean.valueOf(audioMusicParam2.publish) : null);
        sb6.append(", loopCount:");
        TXAudioEffectManager.AudioMusicParam audioMusicParam3 = this.L;
        sb6.append(audioMusicParam3 != null ? Integer.valueOf(audioMusicParam3.loopCount) : null);
        m2.j("MicroMsg.LiveCore", sb6.toString(), null);
        TXAudioEffectManager.AudioMusicParam audioMusicParam4 = this.L;
        if (audioMusicParam4 != null) {
            R().getAudioEffectManager().stopPlayMusic(audioMusicParam4.f27776id);
            R().getAudioEffectManager().setMusicObserver(audioMusicParam4.f27776id, null);
            this.L = null;
            this.N = false;
        }
        this.M = null;
    }

    public void B(boolean z16) {
        m2.j("MicroMsg.LiveCore", "enableCustomVideoCapture: " + z16 + ' ', null);
        R().enableCustomVideoCapture(z16);
    }

    public final void B0() {
        TXAudioEffectManager.AudioMusicParam audioMusicParam = this.f221510w1;
        if (audioMusicParam != null) {
            m2.j("MicroMsg.LiveCore", "stopLocalBgmAudio, already has playing music [" + audioMusicParam.path + ", " + audioMusicParam.publish + ", " + audioMusicParam.loopCount + "], stop it firstly.", null);
            R().getAudioEffectManager().stopPlayMusic(audioMusicParam.f27776id);
            R().getAudioEffectManager().setMusicObserver(audioMusicParam.f27776id, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void C(sh0.i callback) {
        vh0.g gVar;
        kotlin.jvm.internal.o.g(callback, "callback");
        vh0.p pVar = this.D;
        vh0.l lVar = pVar.f381728b;
        vh0.l lVar2 = vh0.l.f381717f;
        if ((lVar == lVar2) == true) {
            m2.j("MicroMsg.LiveCore", "entering room or already room", null);
            this.f221514y = callback;
            return;
        }
        m2.j("MicroMsg.LiveCore", "start create room", null);
        vh0.i iVar = this.C;
        if (pVar.g((iVar == null || (gVar = iVar.f381704b) == null) ? null : Long.valueOf(gVar.f381682b))) {
            m2.j("MicroMsg.LiveCore", "enter room and already in room", null);
            sh0.i.a(callback, 0, null, 2, null);
            return;
        }
        this.f221514y = callback;
        pVar.getClass();
        pVar.f381728b = lVar2;
        gi0.e eVar = this.f221491m;
        if (eVar != null) {
            gi0.c cVar = gi0.b.f247236a;
            int i16 = cVar.a().f270146g;
            TRTCCloud tRTCCloud = eVar.f247245a;
            tRTCCloud.setAudioQuality(i16);
            eVar.f(cVar.a().f270143d);
            eVar.a(cVar.a().f270145f, false);
            boolean z16 = cVar.d().f270181t;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(ProviderConstants.API_PATH, V2TXLiveProperty.kV2EnableHevcEncode);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("enable", z16 ? 1 : 0);
                jSONObject.put("params", jSONObject2);
                tRTCCloud.callExperimentalAPI(jSONObject.toString());
            } catch (JSONException unused) {
            }
            TRTCCloudDef.TRTCParams tRTCParams = eVar.f247246b;
            if (tRTCParams != null) {
                m2.j("MicroMsg.TRTCCloudManager", "real trtc enterRoom roomId " + tRTCParams.roomId + " sdkAppId: " + tRTCParams.sdkAppId + " userSig: " + tRTCParams.userSig + " userId: " + tRTCParams.userId + " role: " + tRTCParams.role + " strRoomId: " + tRTCParams.strRoomId + " isAudioVolumeEvaluation: " + cVar.a().f270145f + " streamId: " + tRTCParams.streamId + " privateMapKey: " + tRTCParams.privateMapKey + " businessInfo: " + tRTCParams.businessInfo, null);
            } else {
                m2.j("MicroMsg.TRTCCloudManager", "real trtc enterRoom fail mTRTCParams = null", null);
            }
            tRTCCloud.enterRoom(tRTCParams, 1);
        }
    }

    public int C0() {
        try {
            m2.j("MicroMsg.LiveCore", "release", null);
            this.f221499r.t(new p0(this));
        } catch (Exception e16) {
            m2.n("MicroMsg.LiveCoreError", e16, "camera release error:" + e16.getMessage(), new Object[0]);
        }
        Boolean bool = this.f221518z1;
        if (bool != null) {
            long j16 = this.A1;
            if (j16 != 0) {
                long j17 = this.B1;
                if (j17 != 0) {
                    long j18 = j17 - j16;
                    if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
                        this.C1 += j18;
                        m2.j("MicroMsg.LiveCore", "#flushCameraUseTimeRecord backCameraUseSeconds:" + this.C1, null);
                    } else {
                        this.D1 += j18;
                        m2.j("MicroMsg.LiveCore", "#flushCameraUseTimeRecord frontCameraUseSeconds:" + this.D1, null);
                    }
                }
            }
        }
        this.f221518z1 = null;
        this.A1 = 0L;
        this.B1 = 0L;
        return 0;
    }

    public void D(sh0.i callback) {
        TRTCCloud tRTCCloud;
        vh0.g gVar;
        kotlin.jvm.internal.o.g(callback, "callback");
        this.R = false;
        vh0.i iVar = this.C;
        Long lValueOf = (iVar == null || (gVar = iVar.f381704b) == null) ? null : Long.valueOf(gVar.f381682b);
        vh0.p pVar = this.D;
        if (!pVar.g(lValueOf)) {
            m2.j("MicroMsg.LiveCore", "already exit room", null);
            C0();
            sh0.i.a(callback, 0, null, 2, null);
            return;
        }
        C0();
        this.f221517z = callback;
        m2.j("MicroMsg.LiveCore", "start exit room", null);
        if (this.f221484d) {
            if (this.T == 1) {
                ki0.c0 c0VarS = S();
                ki0.q qVar = c0VarS.f289604w;
                if (qVar != null) {
                    qVar.f289650b = false;
                    Runnable runnable = qVar.f289660l;
                    if (runnable != null) {
                        qVar.f289659k.removeCallbacks(runnable);
                        qVar.f289660l = null;
                    }
                    String str = qVar.f289651c;
                    if (!(str == null || str.length() == 0)) {
                        qVar.f289649a.stopPublishMediaStream(qVar.f289651c);
                    }
                }
                TRTCCloudListener tRTCCloudListener = c0VarS.f289603v;
                if (tRTCCloudListener != null) {
                    c0VarS.f289583b.removeListener(tRTCCloudListener);
                    c0VarS.f289603v = null;
                }
            } else {
                m2.s("MicroMsg.LiveCore", "invalid live scene: " + this.T, null);
            }
        }
        gi0.e eVar = this.f221491m;
        if (eVar != null && (tRTCCloud = eVar.f247245a) != null) {
            tRTCCloud.exitRoom();
        }
        pVar.f381728b = vh0.l.f381715d;
        pVar.f381731e = -1L;
    }

    public void D0(Bitmap muteImage) {
        kotlin.jvm.internal.o.g(muteImage, "muteImage");
        vh0.p pVar = this.D;
        pVar.l();
        sh0.h.b(this, muteImage, 0, 2, null);
        Z(false);
        if (pVar.f381735i) {
            a0(false);
        } else {
            a0(true);
            gi0.e eVar = this.f221491m;
            if (eVar != null) {
                eVar.g(pVar.e());
            }
        }
        C0();
        H0(false);
        if (qh0.g.f336979a.f()) {
            A(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int E(uh0.a r29) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ei0.v0.E(uh0.a):int");
    }

    public void E0(int i16, di5.a aVar) {
        wm0.c cVarZ;
        try {
            wm0.o oVar = this.f221507v;
            boolean z16 = true;
            if (oVar != null && ((wm0.b) oVar).G()) {
                wm0.o oVar2 = this.f221507v;
                Boolean boolValueOf = null;
                Boolean boolValueOf2 = oVar2 != null ? Boolean.valueOf(((wm0.b) oVar2).M()) : null;
                if (boolValueOf2 != null) {
                    boolValueOf = Boolean.valueOf(!boolValueOf2.booleanValue());
                }
                z(boolValueOf);
                ri0.j0 j0Var = this.f221499r;
                j0Var.z();
                if (this.f221505u != null) {
                    wm0.o oVar3 = this.f221507v;
                    if (oVar3 == null || !((wm0.b) oVar3).G()) {
                        z16 = false;
                    }
                    if (z16) {
                        ii0.b bVarB = gi0.b.f247236a.b();
                        wm0.o oVar4 = this.f221507v;
                        bVarB.f270147a = oVar4 != null ? oVar4.f() : 0;
                        if (aVar != null) {
                            aVar.invoke();
                        }
                        wm0.o oVar5 = this.f221507v;
                        if (oVar5 == null || (cVarZ = oVar5.z()) == null) {
                            return;
                        }
                        wm0.c.f393525e = i16;
                        this.f221509w = cVarZ;
                        j0Var.p(cVarZ);
                    }
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.LiveCoreError", e16, "switch camera error:" + e16.getMessage(), new Object[0]);
        }
    }

    public void F0(boolean z16, TextureView textureView, Size size, View view) {
        ri0.o0 o0Var;
        ri0.o0 o0Var2;
        m2.j("MicroMsg.LiveCore", "switchScreenShareMode screenShareMode:" + z16 + ", camereViewDrawSize:" + size, null);
        vh0.p pVar = this.D;
        pVar.f381735i = z16;
        H0(false);
        ri0.j0 j0Var = this.f221499r;
        if (!z16) {
            if (textureView != null) {
                textureView.setSurfaceTextureListener(null);
            }
            LivePreviewView livePreviewView = this.f221505u;
            if (livePreviewView != null) {
                livePreviewView.f(new r0(this), new s0(this));
            }
            ri0.j1 j1Var = j0Var.f346182p;
            if (j1Var != null && (o0Var = j1Var.f346191w) != null) {
                o0Var.L = 0;
                o0Var.K = 0;
            }
            O().b();
            if (pVar.e()) {
                gi0.e eVar = this.f221491m;
                if (eVar != null) {
                    eVar.g(true);
                }
                a0(true);
                return;
            }
            return;
        }
        LivePreviewView livePreviewView2 = this.f221505u;
        TextureView cameraView = livePreviewView2 != null ? livePreviewView2.getCameraView() : null;
        if (cameraView != null) {
            cameraView.setSurfaceTextureListener(null);
        }
        if (textureView != null) {
            textureView.setSurfaceTextureListener(new q0(this));
        }
        ri0.j1 j1Var2 = j0Var.f346182p;
        if (j1Var2 != null && (o0Var2 = j1Var2.f346191w) != null) {
            o0Var2.L = 0;
            o0Var2.K = 0;
        }
        gi0.e eVar2 = this.f221491m;
        if (eVar2 != null) {
            eVar2.g(false);
        }
        if (pVar.e()) {
            a0(false);
        }
        i1 i1VarO = O();
        i1VarO.getClass();
        m2.j("LiveTrtcCoreScreenShare", "startScreenShare screenShareView:" + view + "\ndocViewPos:" + i1VarO.f221434j + ",docViewSize:" + i1VarO.f221433i + "\npreviewPos:" + i1VarO.f221437m + ",previewSize:" + i1VarO.f221435k, null);
        i1VarO.f221429e = view;
        e4 e4Var = i1VarO.f221431g;
        e4Var.d();
        e4Var.c(0L, 300L);
        if (size != null) {
            O().c(size.getWidth(), size.getHeight());
        } else if (textureView != null) {
            O().c(textureView.getMeasuredWidth(), textureView.getMeasuredHeight());
        }
    }

    public JSONObject G() {
        return null;
    }

    public void G0() throws Resources.NotFoundException {
        vh0.p pVar = this.D;
        pVar.m();
        Drawable drawable = a3.f181960a.getResources().getDrawable(R.raw.mic_user_leave);
        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
        sh0.h.b(this, ah0.v.o(drawable, TAVExporter.VIDEO_EXPORT_WIDTH, 1280, Bitmap.Config.ARGB_8888), 0, 2, null);
        a0(false);
        Z(false);
        H0(false);
        gi0.e eVar = this.f221491m;
        if (eVar != null) {
            eVar.g(pVar.e());
        }
    }

    public final JSONObject H() {
        return S().f289601t;
    }

    public final void H0(boolean z16) {
        if (qh0.g.f336979a.b()) {
            ki0.q qVar = S().f289604w;
            if (!(qVar != null ? qVar.f289650b : false)) {
                lf0.g gVar = new lf0.g();
                gVar.h(ProviderConstants.API_PATH, "enableChorus");
                lf0.g gVar2 = new lf0.g();
                gVar2.r("enable", true);
                gVar2.o("audioSource", 0);
                gVar.h("params", gVar2);
                y(gVar.toString());
            }
        }
        S().o(z16);
    }

    public JSONObject I() {
        return new lf0.g();
    }

    public void I0(Bitmap bitmap, int i16) {
        R().setVideoMuteImage(bitmap, i16);
        m2.j("MicroMsg.LiveCore", "updateMuteVideoImage fps: " + i16 + " muteImage: " + bitmap, null);
    }

    public final boolean J() {
        return ((Boolean) ((oh5.n) this.I).getValue()).booleanValue();
    }

    public void J0(String privateMapKey) {
        kotlin.jvm.internal.o.g(privateMapKey, "privateMapKey");
        if (x8.K0(privateMapKey)) {
            return;
        }
        lf0.g gVar = new lf0.g();
        gVar.h("privateMapKey", privateMapKey);
        lf0.g gVar2 = new lf0.g();
        gVar2.h(ProviderConstants.API_PATH, "updatePrivateMapKey");
        gVar2.h("params", gVar);
        m2.j("MicroMsg.LiveCore", "updatePrivateMapKey:" + gVar2 + ' ', null);
        R().callExperimentalAPI(gVar2.toString());
    }

    public final boolean K() {
        return this.R;
    }

    public void K0(String str) {
        m2.j("MicroMsg.LiveCore", "updateRemoteOutputSurface userId:" + str, null);
        if (str != null) {
            ki0.c0 c0VarS = S();
            LivePreviewView livePreviewView = this.f221505u;
            c0VarS.j(str, 0, livePreviewView != null ? livePreviewView.c(str, 0) : null);
        }
    }

    public vh0.d L() {
        return this.S;
    }

    public void L0() {
        if (qh0.g.f336979a.f()) {
            gi0.e eVar = this.f221491m;
            if (eVar != null) {
                eVar.d();
                return;
            }
            return;
        }
        gi0.e eVar2 = this.f221491m;
        if (eVar2 != null) {
            vh0.p pVar = this.D;
            eVar2.g(pVar.e() && !pVar.f381735i);
        }
    }

    public abstract qi0.n M();

    public void M0(int i16) {
        u1 u1VarE = S().e(this.D.f381732f);
        if (u1VarE != null) {
            u1VarE.e(i16);
        }
    }

    public vh0.p N() {
        return this.D;
    }

    public final i1 O() {
        return (i1) this.V.getValue();
    }

    public Bitmap P() {
        View view = O().f221429e;
        if (view != null) {
            int measuredWidth = view.getMeasuredWidth() - (view.getMeasuredWidth() % 4);
            int measuredHeight = view.getMeasuredHeight() - (view.getMeasuredHeight() % 4);
            if (measuredWidth > 0 && measuredHeight > 0) {
                if (view instanceof WebView) {
                    Bitmap bitmapG = ((WebView) view).g();
                    Bitmap.Config config = bitmapG.getConfig();
                    kotlin.jvm.internal.o.d(config);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Boolean.FALSE);
                    arrayList.add(config);
                    Collections.reverse(arrayList);
                    ie0.a.d(bitmapG, arrayList.toArray(), "com/tencent/mm/live/core/core/trtc/LiveTrtcCoreScreenShare", "getScreenShareShot", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCopy = bitmapG.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
                    ie0.a.e(bitmapG, bitmapCopy, "com/tencent/mm/live/core/core/trtc/LiveTrtcCoreScreenShare", "getScreenShareShot", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                    return bitmapCopy;
                }
                Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(config2);
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(measuredHeight));
                arrayList2.add(Integer.valueOf(measuredWidth));
                Object obj = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/live/core/core/trtc/LiveTrtcCoreScreenShare", "getScreenShareShot", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/live/core/core/trtc/LiveTrtcCoreScreenShare", "getScreenShareShot", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                if (bitmapCreateBitmap != null) {
                    if (!(bitmapCreateBitmap.isRecycled())) {
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        canvas.drawPaint(new Paint());
                        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                        view.draw(canvas);
                        return bitmapCreateBitmap;
                    }
                }
            }
        }
        return null;
    }

    public final ki0.c0 Q() {
        return S();
    }

    public final TRTCCloud R() {
        return (TRTCCloud) this.f221487g.getValue();
    }

    public final ki0.c0 S() {
        return (ki0.c0) this.f221489i.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x049c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int T(boolean r34) throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 1193
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ei0.v0.T(boolean):int");
    }

    public boolean U() {
        wm0.o oVar = this.f221507v;
        if (oVar != null) {
            return ((wm0.b) oVar).f393505g;
        }
        return true;
    }

    public boolean V() {
        return false;
    }

    public final boolean W() {
        return S().h();
    }

    public void X() {
        ah0.v.V(new h(this));
    }

    public void Y(int i16, int i17) {
        i1 i1VarO = O();
        View view = i1VarO.f221429e;
        ViewParent parent = view != null ? view.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        int width = ((viewGroup != null ? viewGroup.getWidth() : i1VarO.f221433i.getWidth()) - i1VarO.f221435k.getWidth()) - i1VarO.a().x;
        StringBuilder sb6 = new StringBuilder("updatePreviewPos from:");
        Point point = i1VarO.f221437m;
        sb6.append(point);
        sb6.append(" to:$(");
        sb6.append(width);
        sb6.append(',');
        sb6.append(i1VarO.a().y);
        sb6.append(')');
        m2.j("LiveTrtcCoreScreenShare", sb6.toString(), null);
        i1VarO.a().set(i16, i17);
        point.x = width;
        point.y = i1VarO.f221425a.f221485e ? (i1VarO.f221439o - i1VarO.a().y) - i1VarO.f221435k.getHeight() : i1VarO.a().y;
    }

    public void Z(boolean z16) {
        m2.j("MicroMsg.LiveCore", "muteLocalAudio " + z16, null);
        R().muteLocalAudio(z16);
    }

    public void a(int i16) {
        sh0.i iVar;
        String debugText = "[" + i16 + "] onExitRoom, end exit room.(" + pi0.a.f327458a.a(i16) + ')';
        kotlin.jvm.internal.o.g(debugText, "debugText");
        m2.j("MicroMsg.LiveCore", debugText, null);
        sh0.i iVar2 = this.f221517z;
        if (iVar2 != null) {
            sh0.i.a(iVar2, i16, null, 2, null);
        }
        if (i16 != 0 && (iVar = this.A) != null) {
            sh0.i.a(iVar, 6, null, 2, null);
        }
        this.f221517z = null;
        ki0.v.f289678a.b();
        if (qh0.g.f336979a.n()) {
            ki0.c0 c0VarS = S();
            c0VarS.getClass();
            m2.j("TRTCRemoteUserManager", "releaseRenderSurface", null);
            HashMap map = c0VarS.f289591j;
            if (map != null) {
                for (u1 u1Var : map.values()) {
                    if (u1Var != null) {
                        u1Var.c(new ri0.o1(u1Var));
                    }
                }
                map.clear();
            }
        }
        w0 w0Var = this.f221515y0;
        if (w0Var != null) {
            w0Var.a(i16);
        }
    }

    public void a0(boolean z16) {
        m2.j("MicroMsg.LiveCore", "muteLocalVideo " + z16, null);
        R().muteLocalVideo(z16);
    }

    public void b0(boolean z16) {
        m2.j("MicroMsg.LiveCore", "muteMicVolume: " + z16, null);
        if (z16) {
            r0(0);
        } else {
            r0(this.U);
        }
    }

    public void c0(boolean z16) {
        m2.j("MicroMsg.LiveCore", "muteMusicVolume mute:" + z16 + " musicVolumeLevel:" + this.f221495p0, null);
        if (z16) {
            R().getAudioEffectManager().setAllMusicVolume(0);
        } else if (this.f221512x0) {
            R().getAudioEffectManager().setAllMusicVolume(this.f221495p0);
        }
    }

    public void d0(ArrayList userList) {
        kotlin.jvm.internal.o.g(userList, "userList");
        Iterator it = userList.iterator();
        while (it.hasNext()) {
            oh5.l lVar = (oh5.l) it.next();
            TRTCCloud tRTCCloudR = R();
            if (tRTCCloudR != null) {
                tRTCCloudR.muteRemoteAudio((String) lVar.f319907d, ((Boolean) lVar.f319908e).booleanValue());
            }
        }
    }

    public void e(long j16) {
        vh0.g gVar;
        StringBuilder sb6 = new StringBuilder("create room ret:");
        sb6.append(j16);
        sb6.append('(');
        int i16 = (int) j16;
        sb6.append(pi0.a.f327458a.a(i16));
        sb6.append(')');
        String debugText = sb6.toString();
        kotlin.jvm.internal.o.g(debugText, "debugText");
        m2.j("MicroMsg.LiveCore", debugText, null);
        sh0.i iVar = this.f221514y;
        if (iVar != null) {
            sh0.i.a(iVar, i16, null, 2, null);
        }
        this.f221514y = null;
        vh0.i iVar2 = this.C;
        long j17 = (iVar2 == null || (gVar = iVar2.f381704b) == null) ? -1L : gVar.f381682b;
        vh0.p pVar = this.D;
        pVar.getClass();
        pVar.f381728b = vh0.l.f381716e;
        pVar.f381731e = j17;
        if (j16 >= 0 && this.f221484d) {
            gi0.c cVar = gi0.b.f247236a;
            boolean z16 = cVar.d().f270181t;
            boolean z17 = cVar.d().f270182u;
            m2.j("MicroMsg.LiveCore", "onEnterRoom hevcenable:" + z16 + ", force265Mixing:" + z17, null);
            if (z16 && z17) {
                S().n();
            }
        }
        w0 w0Var = this.f221515y0;
        if (w0Var != null) {
            w0Var.e(j16);
        }
    }

    public abstract void e0();

    @Override // gi0.f
    public void f(String str, int i16, int i17, int i18) {
        String debugText = "[sdk]onFirstVideoFrame uid:" + str + " ,streamType:" + i16 + " width:" + i17 + " height:" + i18;
        kotlin.jvm.internal.o.g(debugText, "debugText");
        m2.j("MicroMsg.LiveCore", debugText, null);
        Bundle bundle = new Bundle();
        bundle.putString("live_user_id", str);
        bundle.putInt("live_stream_type", i16);
        bundle.putInt("live_stream_type", i16);
        bundle.putInt("live_first_frame_width", i17);
        bundle.putInt("live_first_frame_height", i18);
        sh0.i iVar = this.A;
        if (iVar != null) {
            iVar.callback(7, bundle);
        }
    }

    public final void f0(int i16, String forceUserId) {
        ki0.c0 c0VarS = S();
        c0VarS.getClass();
        m2.j("TRTCRemoteUserManager", "onMicForceSelectUserId micMode: %d forceUserId:%s", Integer.valueOf(i16), forceUserId);
        c0VarS.f289598q = forceUserId;
        c0VarS.f289599r = i16;
        ki0.i iVar = c0VarS.f289595n;
        iVar.getClass();
        kotlin.jvm.internal.o.g(forceUserId, "forceUserId");
        iVar.f289625c = forceUserId;
        c0VarS.o(false);
    }

    public final void g0(String userId, sm0.a aVar) {
        u1 u1Var;
        kotlin.jvm.internal.o.g(userId, "userId");
        ki0.c0 c0VarS = S();
        c0VarS.getClass();
        if (userId.isEmpty() || (u1Var = (u1) c0VarS.f289591j.get(userId)) == null) {
            return;
        }
        if (aVar != null) {
            ((a2) aVar).e(u1Var.f346239h);
        }
        w1 w1Var = u1Var.f346243o;
        if (w1Var != null) {
            if (w1Var.f346256a == 1) {
                rm0.d dVar = w1Var.f346258c;
                if (dVar != null) {
                    dVar.R = aVar;
                    return;
                }
                return;
            }
            ri0.e eVar = w1Var.f346257b;
            if (eVar != null) {
                eVar.I = aVar;
            }
        }
    }

    @Override // qi0.a
    public qi0.b h() {
        return null;
    }

    public void h0() throws Resources.NotFoundException {
        StringBuilder sb6 = new StringBuilder("pauseLive,liveMode:");
        vh0.p pVar = this.D;
        sb6.append(pVar.f381733g);
        m2.j("MicroMsg.LiveStatus", sb6.toString(), null);
        pVar.f381734h = true;
        Drawable drawable = a3.f181960a.getResources().getDrawable(R.raw.mic_user_leave);
        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
        sh0.h.b(this, ah0.v.o(drawable, TAVExporter.VIDEO_EXPORT_WIDTH, 1280, Bitmap.Config.ARGB_8888), 0, 2, null);
        Z(true);
        a0(true);
        C0();
    }

    public void i0(int i16, String path, TXAudioEffectManager.TXMusicPlayObserver tXMusicPlayObserver) {
        kotlin.jvm.internal.o.g(path, "path");
        m2.j("MicroMsg.LiveCore", "playLocalSoundEffect path:".concat(path), null);
        TXAudioEffectManager.AudioMusicParam audioMusicParamF = F(this, i16, path, false, 0, 12, null);
        audioMusicParamF.publish = false;
        R().getAudioEffectManager().setMusicObserver(audioMusicParamF.f27776id, new k(tXMusicPlayObserver));
        R().getAudioEffectManager().startPlayMusic(audioMusicParamF);
    }

    public void j0() throws JSONException {
        String str;
        String str2;
        di5.l lVar;
        vh0.g gVar;
        vh0.g gVar2;
        vh0.g gVar3;
        m2.j("MicroMsg.LiveCore", "#reportCameraUseTime backCameraUseMs:" + this.C1 + " frontCameraUseMs:" + this.D1, null);
        if (this.C1 > 0.0f) {
            iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
            iw1.d0 d0Var = iw1.d0.clicfg_gallery_image_edit_icon_hide;
            oy1.e eVar = (oy1.e) e0Var;
            eVar.getClass();
            eVar.Ka("clicfg_finder_live_camera_2_enable", "", true);
        }
        int iOb = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ob(iw1.d0.clicfg_finder_live_camera_2_enable, 0);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("backCameraUseMs", Float.valueOf(this.C1));
        jSONObject.put("frontCameraUseMs", Float.valueOf(this.D1));
        vh0.i iVar = this.C;
        jSONObject.put("liveId", (iVar == null || (gVar3 = iVar.f381704b) == null) ? "" : Long.valueOf(gVar3.f381682b));
        vh0.i iVar2 = this.C;
        if (iVar2 == null || (gVar2 = iVar2.f381704b) == null || (str = gVar2.f381681a) == null) {
            str = "";
        }
        jSONObject.put("liveName", str);
        vh0.i iVar3 = this.C;
        if (iVar3 == null || (gVar = iVar3.f381704b) == null || (str2 = gVar.f381696p) == null) {
            str2 = "";
        }
        jSONObject.put("nickName", str2);
        jSONObject.put("exptValue", iOb);
        ah0.z.a(np2.b.f313277b, "CameraUseTimeInfo", false, null, null, false, false, new m(jSONObject), 60, null);
        sh0.t tVar = (sh0.t) this.f221503t;
        kotlinx.coroutines.y0.e(tVar.f356123h, null, 1, null);
        tVar.f356117b.t(new sh0.l(tVar));
        ((wm4.d1) this.H).a(null);
        TXAudioEffectManager.AudioMusicParam audioMusicParam = this.L;
        if (audioMusicParam != null) {
            if (this.f221488h) {
                R().getAudioEffectManager().stopPlayMusic(audioMusicParam.f27776id);
                R().getAudioEffectManager().setMusicObserver(audioMusicParam.f27776id, null);
            }
            this.L = null;
            this.N = false;
        }
        this.M = null;
        this.f221499r.release();
        this.f221501s.release();
        this.f221494p.g();
        O().f221426b = null;
        O().b();
        if (this.f221488h) {
            R().setListener(null);
            TRTCCloud.destroySharedInstance();
        }
        ITPPlayer iTPPlayer = this.W;
        if (iTPPlayer != null) {
            iTPPlayer.stop();
        }
        ITPPlayer iTPPlayer2 = this.W;
        if (iTPPlayer2 != null) {
            iTPPlayer2.release();
        }
        this.W = null;
        Intent intent = new Intent();
        intent.setClass(a3.f181960a, LiveScreenCastForegroundService.class);
        a3.f181960a.stopService(intent);
        this.f221508v1 = null;
        fi0.h hVar = fi0.s.f229505b;
        if (hVar != null && (lVar = hVar.f229455n) != null) {
            lVar.invoke("AbsLiveTRTCCore-closeScreenRecordWorker");
        }
        gi0.c cVar = gi0.b.f247236a;
        if (cVar.f247242f == null) {
            cVar.f247242f = new hi0.a();
        }
        cVar.f247242f.getClass();
        ii0.l lVarD = cVar.d();
        lVarD.f270168d = 108;
        lVarD.f270169e = 15;
        lVarD.f270170f = 600;
        lVarD.f270171g = 600;
        lVarD.f270172h = 110;
        lVarD.f270173i = 15;
        lVarD.f270174m = 1500;
        lVarD.f270175n = 600;
        lVarD.f270176o = 1;
        lVarD.f270177p = 2;
        lVarD.f270178q = true;
        lVarD.f270179r = true;
        lVarD.f270180s = true;
        lVarD.f270181t = false;
        lVarD.f270182u = false;
        lVarD.f270183v = 5;
        lVarD.f270184w = 10;
        lVarD.f270185x = 5;
        lVarD.f270186y = 0;
        lVarD.f270187z = 0;
        ii0.a aVarA = cVar.a();
        aVarA.f270143d = 0;
        aVarA.f270144e = true;
        aVarA.f270145f = true;
        aVarA.f270146g = 2;
        if (cVar.f247240d == null) {
            cVar.f247240d = new ii0.k();
        }
        cVar.f247240d.f270167d = "";
        if (cVar.f247241e == null) {
            cVar.f247241e = new ii0.j();
        }
        cVar.f247241e.getClass();
        cVar.b().f270147a = -1;
        ((ArrayList) this.f221500r1).clear();
        ((ArrayList) this.f221502s1).clear();
        ((ArrayList) this.f221504t1).clear();
        this.F.f393978a.clear();
        if (qh0.g.f336979a.l()) {
            this.f221505u = null;
        }
    }

    @Override // gi0.f
    public void k(String str, int i16) throws JSONException {
        Object next;
        if (qh0.g.f336980b != null && k4.f304092a.B1()) {
            qa2.s sVar = qa2.s.f334078a;
            String str2 = str == null ? "" : str;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 2);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            sVar.e(6, str2, wk5.i0.r(string, ",", ";", false));
            p2 p2Var = (p2) nc.f334681a.i(p2.class);
            if (p2Var != null) {
                ArrayList arrayList = new ArrayList();
                List list = p2Var.f443992v;
                arrayList.addAll(list);
                List list2 = p2Var.f443993w;
                arrayList.addAll(list2);
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (kotlin.jvm.internal.o.b(((xd2.p) next).f422719a, str)) {
                            break;
                        }
                    }
                }
                xd2.p pVar = (xd2.p) next;
                if (pVar != null) {
                    String str3 = str != null ? str : "";
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_REASON, i16);
                    jSONObject2.put("role", pVar.f422726h ? 1 : kotlin.jvm.internal.o.b(pVar.f422738t, Boolean.TRUE) ? 3 : 2);
                    String string2 = jSONObject2.toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    sVar.e(5, str3, wk5.i0.r(string2, ",", ";", false));
                    if (list != null) {
                        list.remove(pVar);
                    }
                    if (list2 != null) {
                        list2.remove(pVar);
                    }
                }
            }
        }
        String debugText = "[sdk]onRemoteUserLeaveRoom:" + str + " reason:" + i16;
        kotlin.jvm.internal.o.g(debugText, "debugText");
        m2.j("MicroMsg.LiveCore", debugText, null);
        Bundle bundle = new Bundle();
        bundle.putString("live_user_id", str);
        bundle.putInt("live_user_exit_reason", i16);
        sh0.i iVar = this.A;
        if (iVar != null) {
            iVar.callback(1, bundle);
        }
        S().k(str);
        S().l(str, 0);
        if (this.f221484d) {
            if (this.T == 1) {
                H0(false);
                return;
            }
            m2.s("MicroMsg.LiveCore", "invalid live scene: " + this.T, null);
        }
    }

    public void k0(int i16) {
        qi0.n nVar = this.f221494p;
        nVar.getClass();
        ah0.v.V(new qi0.l(nVar, i16));
        ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null) {
            d72.y.f208552a.i(liveRoomControllerStore, new h72.d0(liveRoomControllerStore, i16));
        }
    }

    public final void l0() {
        m2.j("MicroMsg.LiveCore", "removeGiftMakeUpSuitEffectRes", null);
        this.f221499r.t(new l(this));
    }

    @Override // ki0.a0
    public void m(JSONArray jSONArray, JSONObject jSONObject) {
    }

    public void m0() {
        this.D.a();
        X();
    }

    public final void n0(int i16, String str) {
        String str2;
        vh0.g gVar;
        TRTCCloudDef.TRTCParams tRTCParams;
        vh0.g gVar2;
        vh0.g gVar3;
        vh0.g gVar4;
        rz3 rz3Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f221483J > this.K * 1000) {
            try {
                long jA = kc.a();
                lf0.g gVar5 = new lf0.g();
                lf0.d dVar = new lf0.d(str);
                sh0.v vVar = sh0.v.f356151e;
                long jOptLong = i16 == 16 ? dVar.f298018a.optLong("st", 0L) : 0L;
                gVar5.s("SVRT", Long.valueOf(jA));
                vh0.i iVar = this.C;
                String str3 = (iVar == null || (gVar4 = iVar.f381704b) == null || (rz3Var = gVar4.f381695o) == null) ? null : rz3Var.f409454y;
                if (str3 == null) {
                    str3 = "";
                }
                gVar5.s("GAMEID", str3);
                gVar5.s("SEI", dVar);
                m2.j("MicroMsg.LiveCore", "handleSeiMessage SEIMode_GAMEREPORT jsonData:" + gVar5 + ", anchorTs:" + jOptLong + ", audienceTs:" + jA + " seiMessage: " + str, null);
                LiveVisitorExceptionClientStruct liveVisitorExceptionClientStruct = new LiveVisitorExceptionClientStruct();
                liveVisitorExceptionClientStruct.f55852d = liveVisitorExceptionClientStruct.b("moduleName", String.valueOf(i16), true);
                liveVisitorExceptionClientStruct.f55853e = 2012L;
                vh0.i iVar2 = this.C;
                liveVisitorExceptionClientStruct.f55855g = (iVar2 == null || (gVar3 = iVar2.f381704b) == null) ? 0L : gVar3.f381682b;
                liveVisitorExceptionClientStruct.f55856h = this.T;
                liveVisitorExceptionClientStruct.f55857i = (iVar2 == null || (gVar2 = iVar2.f381704b) == null) ? 0L : gVar2.f381683c;
                liveVisitorExceptionClientStruct.f55854f = liveVisitorExceptionClientStruct.b("eventMsg", eo.r0.b(gVar5.toString(), rv.f32703b), true);
                liveVisitorExceptionClientStruct.f55858j = jOptLong;
                liveVisitorExceptionClientStruct.f55859k = jA;
                vh0.i iVar3 = this.C;
                liveVisitorExceptionClientStruct.f55860l = (iVar3 == null || (tRTCParams = iVar3.f381703a) == null) ? 0 : tRTCParams.roomId;
                if (iVar3 == null || (gVar = iVar3.f381704b) == null || (str2 = gVar.f381681a) == null) {
                    str2 = "";
                }
                liveVisitorExceptionClientStruct.f55861m = liveVisitorExceptionClientStruct.b("finderName", str2, true);
                liveVisitorExceptionClientStruct.k();
                this.f221483J = jCurrentTimeMillis;
            } catch (Exception e16) {
                m2.j("MicroMsg.LiveCore", e16.toString(), null);
            }
        }
    }

    @Override // gi0.f
    public void o(int i16, String str, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt("live_err_code", i16);
        sh0.i iVar = this.A;
        if (iVar != null) {
            iVar.callback(4, bundle2);
        }
        m2.e("MicroMsg.LiveCore", "onError errCode:" + i16 + ",errMsg:" + str, null);
        String debugText = "[" + i16 + "]msg:" + str + '(' + pi0.a.f327458a.a(i16) + ')';
        kotlin.jvm.internal.o.g(debugText, "debugText");
        m2.j("MicroMsg.LiveCore", debugText, null);
    }

    public void o0() throws Resources.NotFoundException {
        StringBuilder sb6 = new StringBuilder("resumeLive,liveMode:");
        vh0.p pVar = this.D;
        sb6.append(pVar.f381733g);
        m2.j("MicroMsg.LiveStatus", sb6.toString(), null);
        pVar.f381734h = false;
        if (pVar.f381733g == vh0.k.f381712d) {
            G0();
        } else {
            if (!pVar.e()) {
                m2.j("MicroMsg.LiveCore", "resumeLive error", null);
                return;
            }
            Drawable drawable = a3.f181960a.getResources().getDrawable(R.drawable.ajc);
            kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
            D0(ah0.v.n(drawable));
        }
    }

    @Override // gi0.f
    public void p(ArrayList arrayList, int i16) {
        StringBuilder sb6 = new StringBuilder("userVolumeSize:");
        sb6.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        sb6.append(",totalVolume:");
        sb6.append(i16);
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TRTCCloudDef.TRTCVolumeInfo tRTCVolumeInfo = (TRTCCloudDef.TRTCVolumeInfo) it.next();
                sb6.append(" [" + tRTCVolumeInfo.userId + ", " + tRTCVolumeInfo.volume + ", vad: " + tRTCVolumeInfo.vad + ']');
            }
        }
        m2.j("MicroMsg.LiveCore", "dumpUserVoiceVolume = " + ((Object) sb6), null);
    }

    public void p0(EGLContext eglContext, int i16, int i17, int i18, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(eglContext, "eglContext");
        TRTCCloudDef.TRTCTexture tRTCTexture = this.f221493o;
        tRTCTexture.eglContext14 = eglContext;
        tRTCTexture.textureId = i16;
        TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame = this.f221492n;
        tRTCVideoFrame.texture = tRTCTexture;
        tRTCVideoFrame.width = i17;
        tRTCVideoFrame.height = i18;
        tRTCVideoFrame.pixelFormat = 2;
        tRTCVideoFrame.bufferType = 3;
        if (!kotlin.jvm.internal.o.b(this.f221506u1, Boolean.valueOf(z16))) {
            R().setVideoEncoderMirror(z16);
            this.f221506u1 = Boolean.valueOf(z16);
        }
        tRTCVideoFrame.rotation = z16 ? 2 : 0;
        R().sendCustomVideoData(tRTCVideoFrame);
    }

    public final void q0(byte[] bArr, boolean z16) {
        sh0.i iVar;
        try {
            mz3 mz3Var = new mz3();
            if (bArr != null) {
                try {
                    mz3Var.parseFrom(bArr);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            m2.j("MicroMsg.LiveCore", "handleSeiMessage seiData wxt:" + mz3Var.f405273d, null);
            int i16 = (int) mz3Var.f405273d;
            sh0.v vVar = sh0.v.f356151e;
            if (!ah0.v.y(i16, 128) || !z16) {
                int i17 = (int) mz3Var.f405273d;
                sh0.v vVar2 = sh0.v.f356151e;
                if (!ah0.v.y(i17, 256) || (iVar = this.A) == null) {
                    return;
                }
                iVar.b(35, mz3Var);
                return;
            }
            Bundle bundle = new Bundle();
            com.tencent.mm.protobuf.g gVar = mz3Var.f405274e;
            bundle.putByteArray("live_cdn_sei_msg", gVar != null ? gVar.g() : null);
            sh0.i iVar2 = this.A;
            if (iVar2 != null) {
                iVar2.callback(33, bundle);
            }
        } catch (Exception e17) {
            m2.s("MicroMsg.LiveCore", "handleSeiMessage seiData Exception:" + e17.getMessage(), null);
        }
    }

    public void r0(int i16) {
        m2.j("MicroMsg.LiveCore", "setAudioCaptureVolume " + i16, null);
        R().setAudioCaptureVolume(i16);
    }

    public final void s0(int i16) {
        m2.j("MicroMsg.LiveCore", "set backupCaptureVolume: " + i16, null);
        this.U = i16;
    }

    public void t0(int i16) {
        qi0.n nVar = this.f221494p;
        nVar.getClass();
        ah0.v.V(new qi0.m(nVar, i16));
        ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null) {
            d72.y.f208552a.i(liveRoomControllerStore, new h72.e0(liveRoomControllerStore, i16));
        }
    }

    public void u0(sh0.i iVar) {
        this.A = iVar;
    }

    public void v0(int i16) {
        m2.j("MicroMsg.LiveCore", "setPreviewOrientation: " + i16, null);
        wm0.o oVar = this.f221507v;
        if (oVar != null) {
            int iF = oVar.f();
            wm0.o oVar2 = this.f221507v;
            if (oVar2 != null) {
                oVar2.x(iF, i16);
            }
        }
        gi0.b.f247236a.d().f270178q = i16 != 1;
    }

    public void w(int i16) {
        qi0.n nVar = this.f221494p;
        nVar.getClass();
        ah0.v.V(new qi0.h(nVar, i16));
        ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null) {
            d72.y.f208552a.i(liveRoomControllerStore, new h72.c0(liveRoomControllerStore, i16));
        }
    }

    public void w0(int i16) {
        m2.j("MicroMsg.LiveCore", "setScene:" + i16, null);
        this.T = i16;
    }

    public Point x(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        return (this.f221484d && z16) ? new Point(lk.e(a3.f181960a, R.dimen.yo), lk.e(a3.f181960a, R.dimen.yp)) : new Point(lk.e(a3.f181960a, R.dimen.yp), lk.e(a3.f181960a, R.dimen.yo));
    }

    public void x0(boolean z16) {
        m2.j("MicroMsg.LiveCore", "startLocalAudio: " + z16, null);
        if (z16) {
            ie0.a.j(R(), "com/tencent/mm/live/core/core/trtc/AbsLiveTRTCCore", "startLocalAudio", "(Z)V", "com/tencent/trtc/TRTCCloud", "startLocalAudio", "()V");
        } else {
            R().stopLocalAudio();
        }
    }

    public void y(String str) {
        m2.j("MicroMsg.LiveCore", "callLiveExperimentalAPI: " + str + " result: " + R().callExperimentalAPI(str), null);
    }

    public int y0(LivePreviewView livePreviewView, ri0.b bVar, int i16) throws CameraAccessException {
        boolean z16;
        wm0.o oVar;
        vh0.f fVar;
        vh0.f fVar2;
        Iterator it = ((ArrayList) this.f221504t1).iterator();
        while (it.hasNext()) {
            if (((Boolean) ((di5.a) it.next()).invoke()).booleanValue()) {
                Throwable th6 = new Throwable();
                boolean z17 = x8.f182599a;
                String strC = c4.c(th6);
                ah0.z.a(np2.b.f313277b, "startPreviewCameraPreviewBlocker", false, null, null, false, false, new s(strC), 60, null);
                m2.j("MicroMsg.LiveCore", "startPreview block for blocker: " + strC, null);
                return -3;
            }
        }
        if (fi0.s.f229505b != null) {
            Throwable th7 = new Throwable();
            boolean z18 = x8.f182599a;
            String strC2 = c4.c(th7);
            ah0.z.a(np2.b.f313277b, "startPreviewCameraPreviewScreenCastRunningCheck", false, null, null, false, false, new t(strC2), 60, null);
            m2.j("MicroMsg.LiveCore", "startPreview block for running check: " + strC2, null);
            return -3;
        }
        if (livePreviewView == null) {
            m2.e("MicroMsg.LiveCore", "startPreview preiewView is null", null);
            return -3;
        }
        String debugText = "startPreview " + livePreviewView;
        kotlin.jvm.internal.o.g(debugText, "debugText");
        m2.j("MicroMsg.LiveCore", debugText, null);
        this.f221505u = livePreviewView;
        vh0.i iVar = this.C;
        if (iVar == null || (fVar2 = iVar.f381706d) == null) {
            z16 = !(this.f221509w != null && !wm0.c.f393528h);
        } else {
            z16 = fVar2.f381677b;
        }
        T(z16);
        vh0.i iVar2 = this.C;
        boolean z19 = (iVar2 == null || (fVar = iVar2.f381706d) == null || !fVar.f381678c) ? false : true;
        ri0.j0 j0Var = this.f221499r;
        if (z19 && (oVar = this.f221507v) != null) {
            oVar.i(j0Var.getFrameDataCallback());
        }
        gi0.c cVar = gi0.b.f247236a;
        cVar.a().getClass();
        cVar.d().getClass();
        ii0.b bVarB = cVar.b();
        wm0.o oVar2 = this.f221507v;
        bVarB.f270147a = oVar2 != null ? oVar2.f() : 0;
        livePreviewView.f(new u(this), new v(this));
        livePreviewView.b(this.f221490l1, false);
        j0Var.getClass();
        j0Var.t(new ri0.t(j0Var));
        j0Var.m(bVar);
        j0Var.l(new y(this, i16));
        return 0;
    }

    public void z(Boolean bool) {
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object z0(boolean r18, android.app.Activity r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 707
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ei0.v0.z0(boolean, android.app.Activity, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
