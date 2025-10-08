package com.tencent.mm.modelbase;

import android.os.Looper;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.repairer.config.cgi.RepairerConfigFakeCgiResult;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONObject;
import wq4.hu;

/* loaded from: classes10.dex */
public class t2 extends com.tencent.mm.network.n0 {

    /* renamed from: d */
    public final com.tencent.mm.network.v0 f66703d;

    /* renamed from: e */
    public final com.tencent.mm.network.l0 f66704e;

    /* renamed from: f */
    public final com.tencent.mm.sdk.platformtools.q3 f66705f;

    /* renamed from: h */
    public final n1 f66707h;

    /* renamed from: i */
    public final u0 f66708i;

    /* renamed from: m */
    public final com.tencent.mm.network.s f66709m;

    /* renamed from: g */
    public boolean f66706g = false;

    /* renamed from: n */
    public boolean f66710n = false;

    /* renamed from: o */
    public final Runnable f66711o = new r2(this);

    public t2(com.tencent.mm.network.v0 v0Var, com.tencent.mm.network.l0 onGYNetEnd, n1 n1Var, u0 u0Var, com.tencent.mm.network.s sVar) {
        this.f66703d = v0Var;
        synchronized (n1Var) {
            if (u0Var instanceof au0.q) {
                au0.q qVar = (au0.q) u0Var;
                qVar.getClass();
                kotlin.jvm.internal.o.g(onGYNetEnd, "onGYNetEnd");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueueTracker", "#wrapOnGYNetEnd: " + qVar.e(), null);
                qVar.f9237g = onGYNetEnd;
                onGYNetEnd = qVar;
            }
        }
        this.f66704e = onGYNetEnd;
        this.f66707h = n1Var;
        this.f66708i = u0Var;
        this.f66705f = Looper.myLooper() == null ? new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()) : new com.tencent.mm.sdk.platformtools.q3();
        this.f66709m = sVar;
    }

    public static boolean c(t2 t2Var, byte[] bArr) {
        t2Var.getClass();
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        if ((i16 == 788529167 || i16 == 788529166) || vs4.c.a()) {
            String strK = v55.c1.f378898a.k(new RepairerConfigFakeCgiResult());
            if (!x8.K0(strK)) {
                try {
                    JSONObject jSONObject = new JSONObject(strK);
                    int iOptInt = jSONObject.optInt("cgiType", 0);
                    int iOptInt2 = jSONObject.optInt("netId", 0);
                    int iOptInt3 = jSONObject.optInt("errType", 0);
                    int iOptInt4 = jSONObject.optInt("errCode", 0);
                    String strOptString = jSONObject.optString("errMsg", "");
                    if (iOptInt == t2Var.f66707h.getType()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemoteOnGYNetEnd", "check use fake cgi resp", null);
                        t2Var.f66704e.onGYNetEnd(iOptInt2, iOptInt3, iOptInt4, strOptString, t2Var.f66703d, bArr);
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.network.o0
    public void F3(int i16, int i17, int i18, String str, com.tencent.mm.network.z0 z0Var, byte[] bArr, int i19, int i26) {
        int iNextIndex;
        int type = this.f66707h.getType();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemoteOnGYNetEnd", "onGYNetEnd netId:%d, type:%s, errType:%d, errCode:%d, isCancel:%b, hash[%d,%d]", Integer.valueOf(i16), Integer.valueOf(type), Integer.valueOf(i17), Integer.valueOf(i18), Boolean.valueOf(this.f66706g), Integer.valueOf(this.f66707h.hashCode()), Integer.valueOf(this.f66703d.hashCode()));
        au0.h0 h0VarTrackState = this.f66707h.trackState();
        hu profile = h0VarTrackState.f9209a.getReqResp().getRespObj().getProfile();
        if (profile != null && h0VarTrackState.c()) {
            synchronized (h0VarTrackState.e()) {
                if (!h0VarTrackState.f9212d) {
                    List listE = h0VarTrackState.e();
                    ListIterator listIterator = listE.listIterator(listE.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            iNextIndex = -1;
                            break;
                        } else {
                            if (((au0.a0) listIterator.previous()).f9183a < 250) {
                                iNextIndex = listIterator.nextIndex();
                                break;
                            }
                        }
                    }
                    int i27 = iNextIndex + 1;
                    List listE2 = h0VarTrackState.e();
                    h0VarTrackState.a(listE2, i27, 260, profile.f401055x, profile);
                    h0VarTrackState.a(listE2, i27, 259, profile.f401047p, profile);
                    h0VarTrackState.a(listE2, i27, CdnLogic.kAppTypeFestivalVideo, profile.f401046o, profile);
                    h0VarTrackState.a(listE2, i27, CdnLogic.kAppTypeFestivalImage, profile.f401045n, profile);
                    h0VarTrackState.a(listE2, i27, 256, profile.f401044m, profile);
                    h0VarTrackState.a(listE2, i27, 255, profile.f401043i, profile);
                    h0VarTrackState.a(listE2, i27, 254, profile.f401042h, profile);
                    h0VarTrackState.a(listE2, i27, ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR, profile.f401041g, profile);
                    h0VarTrackState.a(listE2, i27, 252, profile.f401040f, profile);
                    h0VarTrackState.a(listE2, i27, 251, profile.f401039e, profile);
                    h0VarTrackState.a(listE2, i27, 250, profile.f401038d, profile);
                    h0VarTrackState.f9212d = true;
                }
            }
        }
        au0.t0.f9252a.d(this.f66707h);
        this.f66707h.updateDispatchIdNew(-1);
        if (this.f66706g || this.f66710n) {
            return;
        }
        this.f66710n = true;
        this.f66705f.removeCallbacks(this.f66711o);
        this.f66705f.post(new s2(this, i16, i17, i18, type, bArr, str));
    }
}
