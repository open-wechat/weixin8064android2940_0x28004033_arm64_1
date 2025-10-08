package hu0;

import android.text.TextUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.events.OnlineVideoEvent;
import dl.jn;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.cv5;
import wq4.iy5;
import wq4.pz5;

/* loaded from: classes4.dex */
public class t2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f265098d;

    public t2(u2 u2Var) {
        this.f265098d = u2Var;
    }

    @Override // java.lang.Runnable
    public void run() throws NumberFormatException {
        u2 u2Var = this.f265098d;
        dm.n nVar = (dm.n) ((HashMap) u2Var.f265105h.f265163f).get(u2Var.f265101d);
        StringBuilder sb6 = new StringBuilder("info=");
        sb6.append(nVar);
        sb6.append(" mediaId=");
        sb6.append(u2Var.f265101d);
        sb6.append(" info.videoCallback=");
        sb6.append(nVar != null && nVar.T1 == null);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OnlineVideoService", sb6.toString(), null);
        if (nVar == null) {
            if (u2Var.f265101d.contains("AdLandingGeneralVideo_")) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1579, 12);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OnlineVideoService", "download adLandingGeneralVideo task onMoovReady but task is null, %s, %s", u2Var.f265101d, Integer.valueOf(u2Var.f265105h.hashCode()));
                return;
            }
            return;
        }
        int i16 = u2Var.f265103f;
        nVar.N1 = i16;
        dm.m mVar = nVar.T1;
        if (mVar != null) {
            mVar.onMoovReady(u2Var.f265101d, i16, u2Var.f265104g, u2Var.f265102e);
            return;
        }
        if (aw0.s2.c(nVar.field_fullpath)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OnlineVideoService", "it is qt video, need finish all file. isPlayMode" + nVar.f214980y1, null);
            if (nVar.f214980y1 == 1) {
                u2Var.f265105h.n(nVar.field_mediaId, 0, (int) nVar.field_totalLen, 0);
                u2Var.f265105h.getClass();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 19L, 1L, false);
                return;
            }
            return;
        }
        OnlineVideoEvent onlineVideoEvent = new OnlineVideoEvent();
        jn jnVar = onlineVideoEvent.f51936g;
        jnVar.f213290a = 1;
        jnVar.f213291b = 0;
        jnVar.f213292c = u2Var.f265101d;
        jnVar.f213293d = u2Var.f265103f;
        jnVar.f213294e = u2Var.f265104g;
        jnVar.f213295f = nVar.f214976u1;
        jnVar.f213296g = nVar.f214969v > 0;
        CdnLogic.VideoInfo videoInfo = u2Var.f265102e;
        jnVar.f213297h = videoInfo.svrFlag;
        jnVar.f213299j = videoInfo.oriVideoFormat;
        jnVar.f213298i = videoInfo.videoFormat;
        jnVar.f213300k = videoInfo.requestFlag;
        jnVar.f213301l = videoInfo.videoPath;
        onlineVideoEvent.e();
        aw0.t2 t2VarH = aw0.b3.h(nVar.f214977v1, nVar.S1, nVar.O1);
        if (t2VarH != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "on moov ready info: " + t2VarH.d() + " status : " + t2VarH.f9972i + " reqFlag:" + u2Var.f265102e.requestFlag + " svrFlag:" + u2Var.f265102e.svrFlag + " path:" + u2Var.f265102e.videoPath + ", mediaId=" + t2VarH.O, null);
            w2 w2Var = u2Var.f265105h;
            String strL = u2Var.f265102e.svrFlag;
            byte[] bArr = nVar.P;
            w2Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "getSvrFlagMappingMultiSpec >> svrFlag: %s", strL);
            if (!TextUtils.isEmpty(strL)) {
                if (bArr == null || bArr.length == 0) {
                    strL = w2Var.l(strL);
                } else {
                    try {
                        cv5 cv5Var = (cv5) new cv5().parseFrom(bArr);
                        if (!TextUtils.isEmpty(cv5Var.f396828d)) {
                            int i17 = 2;
                            LinkedList linkedList = ((iy5) new iy5().parseFrom(oy0.d.a(cv5Var.f396828d, 2))).f401977e;
                            if (linkedList != null) {
                                Iterator it = linkedList.iterator();
                                while (it.hasNext()) {
                                    pz5 pz5Var = (pz5) it.next();
                                    Object[] objArr = new Object[i17];
                                    objArr[0] = pz5Var.f407837d;
                                    objArr[1] = pz5Var.f407838e;
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "getSvrFlagMappingMultiSpec >> spec origin: %s target: %s", objArr);
                                    if (("x" + pz5Var.f407838e).equals(strL)) {
                                        String str = "x" + pz5Var.f407837d;
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "getSvrFlagMappingMultiSpec to mapping >> svrFlag: %s result: %s", strL, str);
                                        strL = str;
                                        break;
                                    }
                                    i17 = 2;
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "getSvrFlagMappingMultiSpec >> svrFlag: %s no had mapping", strL);
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "getSvrFlagMappingMultiSpec >> svrFlag: %s no had mapping", strL);
                            }
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OnlineVideoService", "getSvrFlagMappingMultiSpec >> error %s", e16.getMessage());
                        strL = w2Var.l(strL);
                    }
                }
            }
            t2VarH.B = strL;
            t2VarH.C = u2Var.f265102e.videoPath;
            t2VarH.D = nVar.field_mediaId;
            aw0.b3.R(t2VarH);
            int i18 = t2VarH.f9972i;
            if (i18 == 130 || i18 == 122) {
                return;
            }
            aw0.t2 t2VarG = aw0.b3.g(nVar.f214977v1);
            if (t2VarG != null) {
                t2VarG.p(121);
                t2VarG.U = 256;
                aw0.m2.ya().A(t2VarG);
            }
            if (nVar.f214980y1 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "stop download video", null);
                aw0.m2.Ca().o();
                aw0.m2.Ca().p();
            }
        }
    }
}
