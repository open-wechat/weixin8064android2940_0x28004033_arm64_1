package th0;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.TextureView;
import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.R;
import com.tencent.mm.live.core.core.model.UserVolumeInfo;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.trtc.TRTCCloudDef;
import di5.s;
import ei0.v0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import ki0.c0;
import ki0.t;
import lc0.a0;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.nc;
import ri0.d0;
import ri0.j1;
import ri0.u1;
import sh0.v;
import wm4.i0;
import wm4.j0;
import wm4.l0;
import wm4.o0;
import wm4.p0;
import wm4.q0;
import wm4.z0;
import wq4.lg1;
import wq4.sq1;
import wq4.uq1;
import wq4.vq1;

/* loaded from: classes3.dex */
public final class q extends v0 {
    public static q Q1;
    public int E1;
    public int F1;
    public final c G1;
    public int H1;
    public lf0.g I1;
    public final e4 J1;
    public final p0 K1;
    public final q0 L1;
    public final o0 M1;
    public s N1;
    public ri0.b O1;
    public int P1;

    public q(boolean z16) {
        super(true, z16);
        this.E1 = 1;
        this.G1 = new c(this);
        this.J1 = new e4("anchor_sei_sender", (d4) new b(this), true);
        ((kc0.k) ((a0) n0.c(a0.class))).getClass();
        this.K1 = new j0();
        ((kc0.k) ((a0) n0.c(a0.class))).getClass();
        this.L1 = new l0();
        a0 a0Var = (a0) n0.c(a0.class);
        z0 weVisionJsonCallbackBucket = this.F;
        ((kc0.k) a0Var).getClass();
        kotlin.jvm.internal.o.g(weVisionJsonCallbackBucket, "weVisionJsonCallbackBucket");
        this.M1 = new i0(weVisionJsonCallbackBucket);
        p pVar = new p(this);
        z0 z0Var = this.F;
        z0Var.getClass();
        z0Var.f393978a.add(pVar);
        this.P1 = -1;
    }

    public static final String N0(q qVar, String sdkUserId, float f16, String gestureId, String randomId, float f17, float f18, float f19, float f26, String giftComboId, int i16) throws JSONException {
        qVar.getClass();
        kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
        kotlin.jvm.internal.o.g(gestureId, "gestureId");
        kotlin.jvm.internal.o.g(randomId, "randomId");
        kotlin.jvm.internal.o.g(giftComboId, "giftComboId");
        lf0.g gVar = new lf0.g();
        v vVar = v.f356151e;
        gVar.o("wxT", 32);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("u", sdkUserId);
        if (i16 == 0) {
            jSONObject.put("a", Float.valueOf(f16));
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(gl.d4.COL_ID, gestureId);
            jSONObject2.put("i", randomId);
            jSONObject2.put("x", Float.valueOf(f17));
            jSONObject2.put("y", Float.valueOf(f18));
            jSONObject2.put("r", Float.valueOf(f19));
            jSONObject2.put("s", Float.valueOf(f26));
            jSONObject2.put("g", giftComboId);
            jSONArray.put(jSONObject2);
            jSONObject.put("ga", jSONArray);
        } else if (i16 == 1) {
            jSONObject.put("gs", gestureId);
        }
        gVar.h("d", jSONObject.toString());
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static void Z0(q qVar, Bitmap bitmap, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        ri0.j0 j0Var = qVar.f221499r;
        j0Var.getClass();
        j0Var.t(new d0(j0Var, bitmap, z16));
    }

    @Override // ei0.v0
    public void C(sh0.i callback) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.C(callback);
        Iterator it = ((ArrayList) this.f221504t1).iterator();
        boolean zBooleanValue = false;
        while (it.hasNext() && !(zBooleanValue = ((Boolean) ((di5.a) it.next()).invoke()).booleanValue())) {
        }
        m2.j("MicroMsg.LiveCoreAnchor", "#enterRoom isSetMuteImageBlock=" + zBooleanValue, null);
        if (!zBooleanValue) {
            Drawable drawable = a3.f181960a.getResources().getDrawable(R.raw.mic_user_leave);
            kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
            I0(ah0.v.o(drawable, TAVExporter.VIDEO_EXPORT_WIDTH, 1280, Bitmap.Config.ARGB_8888), 5);
        }
        gi0.c cVar = gi0.b.f247236a;
        ii0.l lVarD = cVar.d();
        ii0.a aVarA = cVar.a();
        lVarD.getClass();
        aVarA.getClass();
        gi0.e eVar = this.f221491m;
        if (eVar != null) {
            eVar.h();
        }
        gi0.e eVar2 = this.f221491m;
        if (eVar2 != null) {
            eVar2.f247245a.enableAudioEarMonitoring(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x00f9  */
    @Override // ei0.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int E(uh0.a r13) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: th0.q.E(uh0.a):int");
    }

    @Override // ei0.v0
    public JSONObject G() {
        return this.I1;
    }

    @Override // ei0.v0
    public JSONObject I() {
        return S0();
    }

    @Override // ei0.v0
    public qi0.n M() {
        m2.s("MicroMsg.LiveCoreAnchor", "getLiveMiniManager not support.", null);
        return this.f221494p;
    }

    public final void O0(lf0.g gVar) throws JSONException {
        String strOptString;
        int i16;
        t tVarD;
        JSONObject jSONObject = S().f289601t;
        if (jSONObject != null) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
            int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
            for (int i17 = 0; i17 < length; i17++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(i17) : null;
                int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("us", 0) : 0;
                if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString(DownloadInfo.UID)) == null) {
                    strOptString = "";
                } else {
                    t tVarD2 = ki0.v.f289678a.d(strOptString);
                    if (tVarD2 != null) {
                        if (tVarD2.f289674h <= this.S.f381649a) {
                            Pattern pattern = ah0.v.f3296a;
                            iOptInt |= 1;
                        } else {
                            Pattern pattern2 = ah0.v.f3296a;
                            iOptInt &= -2;
                        }
                    }
                }
                c0 c0VarS = S();
                TRTCCloudDef.TRTCMixUser tRTCMixUser = (TRTCCloudDef.TRTCMixUser) c0VarS.f289600s.get(strOptString);
                if (tRTCMixUser != null && (tVarD = ki0.v.f289678a.d(strOptString)) != null) {
                    iOptInt = c0VarS.a(tVarD.f289676m, tRTCMixUser, iOptInt);
                }
                S().getClass();
                if (qh0.g.f336979a.o(strOptString)) {
                    Pattern pattern3 = ah0.v.f3296a;
                    i16 = iOptInt | 16;
                } else {
                    Pattern pattern4 = ah0.v.f3296a;
                    i16 = iOptInt & (-17);
                }
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.putOpt("us", Integer.valueOf(i16));
                }
            }
            if (S().h()) {
                gVar.s("am", jSONObject.toString());
            } else {
                gVar.s("m", jSONObject.toString());
            }
        }
    }

    public final void P0(lf0.g gVar) throws JSONException {
        String strOptString;
        int i16;
        JSONArray jSONArray = S().f289602u;
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i17);
                int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("us", 0) : 0;
                if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString(DownloadInfo.UID)) == null) {
                    strOptString = "";
                } else {
                    t tVarD = ki0.v.f289678a.d(strOptString);
                    if (tVarD != null) {
                        if (tVarD.f289674h <= this.S.f381649a) {
                            Pattern pattern = ah0.v.f3296a;
                            iOptInt |= 1;
                        } else {
                            Pattern pattern2 = ah0.v.f3296a;
                            iOptInt &= -2;
                        }
                    }
                }
                if (qh0.g.f336979a.d(strOptString)) {
                    Pattern pattern3 = ah0.v.f3296a;
                    i16 = iOptInt | 2;
                } else {
                    Pattern pattern4 = ah0.v.f3296a;
                    i16 = iOptInt & (-3);
                }
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.putOpt("us", Integer.valueOf(i16));
                }
            }
            gVar.s("mt", jSONArray.toString());
        }
    }

    public final void Q0(lf0.g gVar) {
        if (this.P1 != -1) {
            lf0.g gVar2 = new lf0.g();
            gVar2.o("recordScreenScene", this.P1);
            gVar.h("rs", gVar2.toString());
        }
    }

    public final JSONObject R0() throws JSONException {
        uq1 uq1Var;
        uq1 uq1Var2;
        ae2.g gVar;
        ae2.g gVar2;
        JSONObject jSONObject = new JSONObject();
        qh0.g gVar3 = qh0.g.f336979a;
        sh0.g gVar4 = qh0.g.f336980b;
        jSONObject.putOpt(ProviderConstants.API_COLNAME_FEATURE_VERSION, Integer.valueOf((gVar4 == null || (gVar2 = (ae2.g) nc.f334681a.i(ae2.g.class)) == null) ? 0 : gVar2.f2620u));
        String str = null;
        sq1 sq1VarD3 = (gVar4 == null || (gVar = (ae2.g) nc.f334681a.i(ae2.g.class)) == null) ? null : gVar.D3();
        JSONObject jSONObject2 = new JSONObject();
        if (sq1VarD3 != null) {
            String str2 = sq1VarD3.f410103r;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject2.putOpt(DownloadInfo.UID, str2);
            String str3 = sq1VarD3.f410093e;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject2.putOpt("uiqId", str3);
            vq1 vq1Var = sq1VarD3.f410100o;
            jSONObject2.putOpt("sName", (vq1Var == null || (uq1Var2 = vq1Var.f412736d) == null) ? null : uq1Var2.f411871e);
            vq1 vq1Var2 = sq1VarD3.f410100o;
            if (vq1Var2 != null && (uq1Var = vq1Var2.f412736d) != null) {
                str = uq1Var.f411870d;
            }
            jSONObject2.putOpt("sId", str != null ? str : "");
        }
        jSONObject.putOpt("cs", jSONObject2);
        return jSONObject;
    }

    public final JSONObject S0() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb6 = new StringBuilder("anchorVolume: ");
        sb6.append(this.H1);
        sb6.append(" micWaveThresHolder: ");
        vh0.d dVar = this.S;
        sb6.append(dVar.f381649a);
        m2.j("MicroMsg.LiveCoreAnchor", sb6.toString(), null);
        if (this.H1 <= dVar.f381649a) {
            int i16 = this.F1;
            Pattern pattern = ah0.v.f3296a;
            this.F1 = i16 | 1;
        } else {
            int i17 = this.F1;
            Pattern pattern2 = ah0.v.f3296a;
            this.F1 = i17 & (-2);
        }
        vh0.p pVar = this.D;
        if (pVar.e() || W()) {
            this.F1 |= 2;
        } else {
            this.F1 &= -3;
        }
        if (pVar.f381735i) {
            this.F1 |= 4;
        } else {
            this.F1 &= -5;
        }
        jSONObject.putOpt("userId", pVar.f381732f);
        jSONObject.putOpt("userStatus", Integer.valueOf(this.F1));
        lg1 lg1Var = this.M;
        jSONObject.putOpt("songId", Integer.valueOf(lg1Var != null ? lg1Var.getInteger(0) : 0));
        lg1 lg1Var2 = this.M;
        jSONObject.putOpt("songType", Integer.valueOf(lg1Var2 != null ? lg1Var2.getInteger(2) : 0));
        lg1 lg1Var3 = this.M;
        Object string = lg1Var3 != null ? lg1Var3.getString(1) : null;
        if (string == null) {
            string = "";
        }
        jSONObject.putOpt("listenId", string);
        jSONObject.putOpt("playStatus", Integer.valueOf(this.N ? 1 : 0));
        jSONObject.putOpt("st", Long.valueOf(kc.c()));
        jSONObject.putOpt(TPReportKeys.Common.COMMON_SEQ, Integer.valueOf(this.E1));
        jSONObject.putOpt("as", Integer.valueOf(S().f289607z));
        return jSONObject;
    }

    public final lf0.g T0() throws JSONException {
        JSONObject jSONObjectS0 = S0();
        lf0.g gVar = new lf0.g();
        try {
            v vVar = v.f356151e;
            gVar.s("wxT", 16);
            gVar.s("d", jSONObjectS0.toString());
            qh0.g gVar2 = qh0.g.f336979a;
            if (gVar2.f()) {
                gVar.s("ks", R0().toString());
            }
            lf0.g gVar3 = new lf0.g();
            gVar3.s("lm", Integer.valueOf(S().f289605x));
            gVar3.s("lsm", Integer.valueOf(S().f289606y));
            m2.j("MicroMsg.LiveCoreAnchor", "prepareAnchorSeiInfo liveMode: " + S().f289605x + " subMode: " + S().f289606y, null);
            gVar.s("lm", gVar3.toString());
            if (gVar2.h()) {
                P0(gVar);
            } else {
                O0(gVar);
            }
            Q0(gVar);
        } catch (IOException | lf0.f unused) {
        }
        this.E1++;
        this.I1 = gVar;
        m2.j("MicroMsg.LiveCoreAnchor", "genAnchorSeiInfo json:" + gVar + " localSeq: " + this.E1 + " anchorInfoLinkMicJson: " + S().f289601t, null);
        return gVar;
    }

    public final void U0(JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2) {
        Bundle bundle = new Bundle();
        if (jSONArray != null) {
            bundle.putString("live_link_mic_info_in_anchor_sei_msg_mt", jSONArray.toString());
        }
        if (jSONObject2 != null) {
            bundle.putString("live_cdn_sei_msg", S0().toString());
            if (S().h()) {
                bundle.putString("live_link_mic_info_in_anchor_sei_msg_am", jSONObject2.toString());
            } else {
                bundle.putString("live_link_mic_info_in_anchor_sei_msg", jSONObject2.toString());
            }
        }
        if (jSONObject != null) {
            bundle.putString("LIVE_LINK_MIC_INFO_FULL_SEI_MSG", jSONObject.toString());
        }
        bundle.putString("live_cdn_sei_msg", S0().toString());
        if (qh0.g.f336979a.h()) {
            sh0.i iVar = this.A;
            if (iVar != null) {
                iVar.callback(28, bundle);
                return;
            }
            return;
        }
        sh0.i iVar2 = this.A;
        if (iVar2 != null) {
            iVar2.callback(24, bundle);
        }
    }

    public void V0(String str) {
        u1 u1VarE;
        m2.j("MicroMsg.LiveCoreAnchor", "refreshMicUserView, userId:" + str, null);
        if (str == null || (u1VarE = S().e(str)) == null) {
            return;
        }
        m2.j("MicroMsg.LiveCoreAnchor", "refreshMicUserView, find renderSurface for userId:" + this.D.f381732f, null);
        LivePreviewView livePreviewView = this.f221505u;
        TXCloudVideoView tXCloudVideoViewC = livePreviewView != null ? livePreviewView.c(u1VarE.f346235d, u1VarE.f346236e) : null;
        if (tXCloudVideoViewC != null) {
            TextureView textureView = new TextureView(a3.f181960a);
            tXCloudVideoViewC.addVideoView(textureView);
            textureView.setSurfaceTextureListener(new g(u1VarE));
        }
    }

    public final void W0(List luaRes) {
        kotlin.jvm.internal.o.g(luaRes, "luaRes");
        ri0.j0 j0Var = this.f221499r;
        p0 effect = this.K1;
        j0Var.getClass();
        kotlin.jvm.internal.o.g(effect, "effect");
        j0Var.t(new ri0.i(j0Var, effect));
        j0Var.t(new k(this, luaRes));
    }

    public final void X0(oh5.l lVar, di5.a aVar, di5.a aVar2) {
        ri0.j0 j0Var = this.f221499r;
        q0 effect = this.L1;
        j0Var.getClass();
        kotlin.jvm.internal.o.g(effect, "effect");
        j0Var.t(new ri0.j(j0Var, effect));
        j0Var.t(new l(this, lVar, aVar, aVar2));
    }

    public void Y0(ri0.a aVar, ri0.b bVar) {
        if (bVar == null) {
            bVar = this.O1;
        } else {
            this.O1 = bVar;
        }
        sh0.h.d(this, this.f221505u, bVar, 0, 4, null);
    }

    @Override // ei0.v0, gi0.f
    public void a(int i16) {
        super.a(i16);
        this.J1.d();
    }

    @Override // ei0.v0, gi0.f
    public void e(long j16) {
        super.e(j16);
        if (j16 > 0) {
            this.J1.c(1000L, 1000L);
        }
        this.f221486f.post(this.G1);
    }

    @Override // ei0.v0
    public void e0() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        vh0.p pVar = this.D;
        pVar.a();
        if (!pVar.f381735i) {
            O().f221426b = null;
        }
        LivePreviewView livePreviewView = this.f221505u;
        if (livePreviewView != null) {
            livePreviewView.f(new e(this, jElapsedRealtime), new f(this));
        }
    }

    @Override // ei0.v0
    public void j0() {
        super.j0();
        ri0.j0 j0Var = this.f221499r;
        j0Var.getClass();
        j0Var.t(new ri0.a0(j0Var, null));
        ((j0) this.K1).a(null);
        ((l0) this.L1).a(null);
        ((i0) this.M1).a(null);
        this.f221486f.removeCallbacks(this.G1);
        this.f221514y = null;
        this.f221517z = null;
        this.O1 = null;
    }

    @Override // sh0.h
    public int l() {
        B(true);
        gi0.e eVar = this.f221491m;
        if (eVar != null) {
            eVar.h();
        }
        this.E = true;
        m mVar = m.f364395d;
        ri0.j0 j0Var = this.f221499r;
        j0Var.i(mVar);
        n nVar = n.f364396d;
        j0Var.getClass();
        j1 j1Var = j0Var.f346182p;
        if (j1Var == null) {
            return 0;
        }
        j1Var.O = nVar;
        return 0;
    }

    @Override // ei0.v0, ki0.a0
    public void m(JSONArray jSONArray, JSONObject jSONObject) {
        U0(T0(), jSONArray, jSONObject);
    }

    @Override // ei0.v0, gi0.f
    public void o(int i16, String str, Bundle bundle) {
        String debugText = "[-3301]create room fail," + str;
        kotlin.jvm.internal.o.g(debugText, "debugText");
        m2.j("MicroMsg.LiveCoreError", debugText, null);
        super.o(i16, str, bundle);
    }

    @Override // ei0.v0, gi0.f
    public void p(ArrayList arrayList, int i16) {
        super.p(arrayList, i16);
        ArrayList arrayList2 = ki0.v.f289678a.f289679a;
        kotlin.jvm.internal.o.f(arrayList2, "getRemoteUserConfigList(...)");
        synchronized (arrayList2) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((t) it.next()).f289674h = 0;
            }
        }
        this.H1 = 0;
        if (arrayList != null) {
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                TRTCCloudDef.TRTCVolumeInfo tRTCVolumeInfo = (TRTCCloudDef.TRTCVolumeInfo) it5.next();
                if (x8.D0(this.D.f381732f, tRTCVolumeInfo.userId)) {
                    this.H1 = tRTCVolumeInfo.volume;
                } else {
                    t tVarD = ki0.v.f289678a.d(tRTCVolumeInfo.userId);
                    if (tVarD != null) {
                        tVarD.f289674h = tRTCVolumeInfo.volume;
                    }
                }
            }
        }
        ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
        if (arrayList != null) {
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                TRTCCloudDef.TRTCVolumeInfo tRTCVolumeInfo2 = (TRTCCloudDef.TRTCVolumeInfo) it6.next();
                String userId = tRTCVolumeInfo2.userId;
                kotlin.jvm.internal.o.f(userId, "userId");
                arrayList3.add(new UserVolumeInfo(userId, tRTCVolumeInfo2.volume, tRTCVolumeInfo2.vad));
            }
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("live_user_volume_info", arrayList3);
        sh0.i iVar = this.A;
        if (iVar != null) {
            iVar.callback(19, bundle);
        }
    }
}
