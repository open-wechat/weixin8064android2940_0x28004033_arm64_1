package hu0;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sight.base.ABAPrams;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.z7;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import q90.t4;
import r53.i3;
import r90.p4;
import wq4.q84;

/* loaded from: classes14.dex */
public class w2 implements xv.v, com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final Queue f265161d = new LinkedList();

    /* renamed from: e */
    public final Map f265162e = new HashMap();

    /* renamed from: f */
    public final Map f265163f = new HashMap();

    /* renamed from: g */
    public final Map f265164g = new HashMap();

    /* renamed from: h */
    public final Map f265165h = new HashMap();

    /* renamed from: i */
    public final q3 f265166i = new q3(Looper.getMainLooper());

    /* renamed from: m */
    public final q3 f265167m = new q3(Looper.getMainLooper());

    public w2() {
        rg0.j1.d().a(379, this);
    }

    public static String k(int i16, q84 q84Var) {
        ArrayList arrayListN;
        String strB = x1.b("snsvideo", i16, "sns", q84Var.f408099d);
        String str = null;
        if (x8.K0(strB)) {
            return null;
        }
        if (!x8.N0(q84Var.f408099d, strB) && q84Var.f408099d.contains("SlideFullCardAd_")) {
            strB = strB + "_" + q84Var.f408099d;
        }
        if (TextUtils.isEmpty(q84Var.U)) {
            return strB;
        }
        if (!TextUtils.isEmpty(q84Var.U) && (arrayListN = aw0.b3.n(q84Var.f408099d)) != null && arrayListN.size() != 0) {
            Iterator it = arrayListN.iterator();
            while (it.hasNext()) {
                aw0.t2 t2Var = (aw0.t2) it.next();
                if (TextUtils.isEmpty(t2Var.B) || t2Var.B.contains(q84Var.U)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "getCurrentDownloadVideoInfoFlag for play mediaid:%s flag:%s path:%s", q84Var.f408099d, t2Var.B, t2Var.C);
                    str = t2Var.D;
                    break;
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return strB + "_" + q84Var.U;
    }

    @Override // xv.v
    public int a(String str, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "onDownloadToEnd. offset %d, length %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (x8.K0(str)) {
            return 0;
        }
        bo.e.b("OnlineVideoService", new k2(this, str, i16, i17));
        return ((HashMap) this.f265163f).containsKey(str) ? 1 : 0;
    }

    @Override // xv.v
    public int b(String str, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "onDataAvailable. offset %d, length %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (x8.K0(str)) {
            return 0;
        }
        bo.e.b("OnlineVideoService", new v2(this, str, i16, i17));
        return ((HashMap) this.f265163f).containsKey(str) ? 1 : 0;
    }

    @Override // xv.v
    public int c(String str, int i16, int i17, CdnLogic.VideoInfo videoInfo) {
        this.f265166i.post(new u2(this, str, videoInfo, i16, i17));
        return ((HashMap) this.f265163f).containsKey(str) ? 1 : 0;
    }

    public boolean d(dm.n nVar, boolean z16) {
        if (nVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OnlineVideoService", "add download task, but task is null.", null);
            return false;
        }
        if (x8.K0(nVar.field_mediaId)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OnlineVideoService", "add download task, but task mediaId is null.", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "add download task : " + nVar.field_mediaId + " delay : " + z16 + " task play mode : " + nVar.f214980y1, null);
        if (nVar.field_fileId == null) {
            nVar.field_fileId = "";
        }
        if (nVar.field_aesKey == null) {
            nVar.field_aesKey = "";
        }
        nVar.f214948e = false;
        if (f(nVar.field_mediaId, null) || z16) {
            bo.e.b("OnlineVideoService", new n2(this, nVar));
            return true;
        }
        bo.e.b("OnlineVideoService", new o2(this, nVar));
        return true;
    }

    public boolean e(dm.n nVar) throws Throwable {
        if (nVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OnlineVideoService", "add download task, but task is null.", null);
            return false;
        }
        if (x8.K0(nVar.field_mediaId)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OnlineVideoService", "add download task, but task mediaId is null.", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "add download task : " + nVar.field_mediaId, null);
        if (nVar.field_fileId == null) {
            nVar.field_fileId = "";
        }
        if (nVar.field_aesKey == null) {
            nVar.field_aesKey = "";
        }
        nVar.f214948e = false;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            x3.h(new p2(this, nVar));
            return true;
        }
        this.f265167m.removeCallbacksAndMessages(nVar.field_mediaId);
        ((LinkedList) this.f265161d).add(nVar.field_mediaId);
        ((HashMap) this.f265162e).put(nVar.field_mediaId, nVar);
        q(false);
        return true;
    }

    public boolean f(String str, Object[] objArr) {
        boolean z16 = false;
        if (!x8.K0(str)) {
            if (((HashMap) this.f265163f).containsKey(str)) {
                z16 = true;
            } else {
                ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(str);
            }
            bo.e.b("OnlineVideoService", new r2(this, str, objArr));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "cancelDownloadTask mediaId : " + str + " remove : " + z16, null);
        return z16;
    }

    public boolean g(String str, Object[] objArr) {
        boolean z16;
        boolean z17 = false;
        if (!x8.K0(str)) {
            Map map = this.f265163f;
            if (((HashMap) map).containsKey(str)) {
                z16 = true;
            } else {
                ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(str);
                z16 = false;
            }
            q3 q3Var = this.f265167m;
            if (!z16 || Looper.myLooper() == Looper.getMainLooper()) {
                q3Var.removeCallbacksAndMessages(str);
                dm.n nVar = (dm.n) ((HashMap) map).remove(str);
                if (nVar != null) {
                    dm.g gVar = new dm.g();
                    int iBa = ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).Ba(nVar.field_mediaId, gVar);
                    if (iBa == 0) {
                        p(objArr, gVar, nVar, false);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OnlineVideoService", "stop video stream download error. ret %d, mediaId %s", Integer.valueOf(iBa), nVar.field_mediaId);
                    }
                } else {
                    dm.n nVar2 = (dm.n) ((HashMap) this.f265164g).remove(str);
                    dm.g gVar2 = (dm.g) ((HashMap) this.f265165h).remove(str);
                    if (nVar2 != null && gVar2 != null) {
                        p(objArr, gVar2, nVar2, true);
                    }
                }
                ((HashMap) this.f265162e).remove(str);
            } else {
                q3Var.postAtTime(new q2(this, str, objArr), str, SystemClock.uptimeMillis());
            }
            z17 = z16;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "cancelDownloadTaskInMainThread mediaId : " + str + " remove : " + z17, null);
        return z17;
    }

    public boolean h(String str, Object[] objArr, hb0.j0 j0Var) {
        boolean z16 = false;
        if (!x8.K0(str)) {
            if (((HashMap) this.f265163f).containsKey(str)) {
                z16 = true;
            } else {
                ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(str);
            }
            bo.e.b("OnlineVideoService", new s2(this, str, objArr, j0Var));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "cancelDownloadTaskWithCallback mediaId : " + str + " remove : " + z16, null);
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x02c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0238 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public dm.n i(com.tencent.mm.storage.w6 r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, int r24, boolean r25, java.lang.String r26, int r27, long r28, java.lang.String r30, wq4.q84 r31) {
        /*
            Method dump skipped, instructions count: 813
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hu0.w2.i(com.tencent.mm.storage.w6, java.lang.String, java.lang.String, java.lang.String, int, boolean, java.lang.String, int, long, java.lang.String, wq4.q84):dm.n");
    }

    public final void j(aw0.t2 t2Var, int i16, String str, dm.n nVar) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "download finish. totalLen %d ", Integer.valueOf(i16));
        if (t2Var != null) {
            aw0.b3.O(t2Var.d(), i16);
            String strD = t2Var.d();
            if (!x8.K0(str)) {
                String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, strD, false);
                if (x8.K0(str) || i16 <= 0 || x8.K0(strCb)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OnlineVideoService", "insert media duplication but args is error.[%d, %s, %s]", Integer.valueOf(i16), str, strCb);
                } else {
                    ((z7) ((u40.o0) ((v40.b0) bv4.n0.c(v40.b0.class))).aa()).i(str, i16, strCb);
                }
            }
        }
        if (nVar == null) {
            return;
        }
        if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_c2c_video_retransmit_use_link_enable, v55.y.RepairerConfig_Media_C2CVideoReTransmitUseLink_Int, 0) == 1) && nVar.h() && t2Var != null) {
            if (x8.K0(t2Var.h())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "downloadFinish, user is null, just return", null);
                return;
            }
            i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().H2(t2Var.h(), t2Var.f9965c);
            String strCb2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8VarH2, v55.w.f378991s, t2Var.d(), false);
            String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8VarH2, t2Var.d(), false);
            if (w6.k(strCb2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "check c2c video recv dup, ret = " + ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strCb2, i8VarH2.getType(), nVar.field_filemd5, null).f301238a, null);
            }
            if (w6.k(strLb)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "check c2c video thumb recv dup, ret = " + ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strLb, i8VarH2.getType(), w6.q(strLb), null).f301238a, null);
            }
        }
    }

    public final String l(String svrFlag) throws NumberFormatException {
        ((t4) ((p4) bv4.n0.c(p4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsMultiVideoSpecMapping", "com.tencent.mm.feature.sns.SnsFeatureService");
        kotlin.jvm.internal.o.g(svrFlag, "svrFlag");
        SnsMethodCalculate.markStartTimeMs("getDefaultSpecFlagMapping", "com.tencent.mm.plugin.sns.ui.improve.func.SnsMultiSpecVideoHelper");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMultiSpecVideoHelper", "getDefaultSpecFLagMapping >> svrFlag: ".concat(svrFlag), null);
        if ((svrFlag.length() > 0) && wk5.n0.y(svrFlag, "xWT", false)) {
            try {
                int i16 = Integer.parseInt(wk5.i0.r(svrFlag, "xWT", "", false));
                String str = i16 == 0 ? "V0" : i16 < 10000 ? "V4" : "V2";
                SnsMethodCalculate.markEndTimeMs("getDefaultSpecFlagMapping", "com.tencent.mm.plugin.sns.ui.improve.func.SnsMultiSpecVideoHelper");
                svrFlag = str;
            } catch (NumberFormatException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsMultiSpecVideoHelper", "getDefaultSpecFlagMapping error >> " + e16.getMessage(), null);
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("getDefaultSpecFlagMapping", "com.tencent.mm.plugin.sns.ui.improve.func.SnsMultiSpecVideoHelper");
        }
        SnsMethodCalculate.markEndTimeMs("getSnsMultiVideoSpecMapping", "com.tencent.mm.feature.sns.SnsFeatureService");
        return svrFlag;
    }

    public boolean m(String str, int i16, int i17) {
        if (((dm.n) ((HashMap) this.f265163f).get(str)) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "this media[%s] don't download now.", str);
            return false;
        }
        ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).getClass();
        c3.Ka().getClass();
        boolean zIsVideoDataAvailable = CdnLogic.isVideoDataAvailable(str, i16, i17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "is video[%s] data[%d, %d] available[%b]", str, Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(zIsVideoDataAvailable));
        return zIsVideoDataAvailable;
    }

    public int n(String str, int i16, int i17, int i18) {
        ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).getClass();
        c3.Ka().getClass();
        int iRequestVideoData = CdnLogic.requestVideoData(str, i16, i17, i18);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "request video video[%s], offset[%d], length[%d] duration[%d] ret[%d]", str, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(iRequestVideoData));
        return iRequestVideoData;
    }

    public void o(ABAPrams aBAPrams) {
        if (aBAPrams == null) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17891, Integer.valueOf(aBAPrams.sceneCase), Integer.valueOf(aBAPrams.inputWidth), Integer.valueOf(aBAPrams.inputHeight), Integer.valueOf(aBAPrams.inputKbps), Integer.valueOf(aBAPrams.inputFps), Integer.valueOf(aBAPrams.averageQP), Integer.valueOf(aBAPrams.averageMV), Integer.valueOf(aBAPrams.skipMode), Integer.valueOf(aBAPrams.intraMode), Integer.valueOf(aBAPrams.interMode), Integer.valueOf(aBAPrams.outputKbps), Integer.valueOf(aBAPrams.outputWidth), Integer.valueOf(aBAPrams.outputHeight), Integer.valueOf(aBAPrams.bitrateAdaptiveUP), Integer.valueOf(aBAPrams.bitrateAdaptiveDown), Integer.valueOf(aBAPrams.resolutionAdjust), Integer.valueOf(aBAPrams.SkipReadQP), Integer.valueOf(aBAPrams.consumingtime), Integer.valueOf(aBAPrams.codecID), Integer.valueOf(aBAPrams.transcosingKbps), Integer.valueOf(aBAPrams.isEnableHEVC), Integer.valueOf(aBAPrams.enableABA), Integer.valueOf(aBAPrams.abaPreset), Integer.valueOf(aBAPrams.startTime), Integer.valueOf(aBAPrams.duration), Integer.valueOf(aBAPrams.ratiosBitrateQP), Integer.valueOf(aBAPrams.textureComplexity), Integer.valueOf(aBAPrams.qualityLevel), Integer.valueOf(aBAPrams.platform), Integer.valueOf(aBAPrams.oriAudioBitrate), Integer.valueOf(aBAPrams.oriAudioChannel), Integer.valueOf(aBAPrams.compAudioBitrate), Integer.valueOf(aBAPrams.compAudioChannel), Integer.valueOf(aBAPrams.addStickers), Integer.valueOf(aBAPrams.enableSWHEVCTrans), Integer.valueOf(aBAPrams.skipVideoCompress), Integer.valueOf(aBAPrams.vcodec2Preset), Long.valueOf(aBAPrams.crf * 10), Integer.valueOf(aBAPrams.vbvBufferSize));
    }

    @Override // xv.v
    public int onM3U8Ready(String str, String str2) {
        return 0;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var.getType() != 379) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlineVideoService", "it get cdn dns success[%d, %d], try to start.", Integer.valueOf(i16), Integer.valueOf(i17));
        if (rg0.j1.b().m()) {
            bo.e.b("OnlineVideoService", new m2(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x06a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(java.lang.Object[] r44, dm.g r45, dm.n r46, boolean r47) {
        /*
            Method dump skipped, instructions count: 2126
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hu0.w2.p(java.lang.Object[], dm.g, dm.n, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x00e2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(boolean r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 976
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hu0.w2.q(boolean):void");
    }

    @Override // xv.v
    public int x(String str, dm.f fVar, dm.g gVar) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OnlineVideoService", "cdn callback mediaid is null.", null);
            return -1;
        }
        if (fVar == null && gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OnlineVideoService", "cdn callback info all null.", null);
            return -2;
        }
        bo.e.b("OnlineVideoService", new l2(this, str, fVar, gVar));
        return ((HashMap) this.f265163f).get(str) != null ? 1 : 0;
    }
}
