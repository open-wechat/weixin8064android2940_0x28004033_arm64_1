package io1;

import android.os.Build;
import android.os.CancellationSignal;
import aw0.m2;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.plugin.clean.logic.CompressOriginalMediaService$CompressOriginalMediaAdpfCallback;
import com.tencent.mm.plugin.sight.base.ABAPrams;
import com.tencent.mm.plugin.sight.base.AdaptiveAdjustBitrate;
import com.tencent.mm.pluginsdk.model.n2;
import com.tencent.mm.pluginsdk.model.t2;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.tavkit.component.TAVExporter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import nt0.p7;

/* loaded from: classes10.dex */
public final class l0 {

    /* renamed from: b */
    public static int f271565b = 2;

    /* renamed from: c */
    public static boolean f271566c;

    /* renamed from: d */
    public static volatile boolean f271567d;

    /* renamed from: e */
    public static volatile boolean f271568e;

    /* renamed from: g */
    public static volatile boolean f271570g;

    /* renamed from: h */
    public static volatile boolean f271571h;

    /* renamed from: j */
    public static CancellationSignal f271573j;

    /* renamed from: k */
    public static final int f271574k;

    /* renamed from: l */
    public static final r4 f271575l;

    /* renamed from: m */
    public static final r4 f271576m;

    /* renamed from: n */
    public static final r4 f271577n;

    /* renamed from: o */
    public static final r4 f271578o;

    /* renamed from: p */
    public static final d30.e0 f271579p;

    /* renamed from: q */
    public static long f271580q;

    /* renamed from: r */
    public static final oh5.g f271581r;

    /* renamed from: s */
    public static final hb0.u0 f271582s;

    /* renamed from: t */
    public static AtomicInteger f271583t;

    /* renamed from: u */
    public static mu0.d f271584u;

    /* renamed from: a */
    public static final l0 f271564a = new l0();

    /* renamed from: f */
    public static volatile Object f271569f = new Object();

    /* renamed from: i */
    public static final ConcurrentLinkedDeque f271572i = new ConcurrentLinkedDeque();

    static {
        int iH = rg0.j1.b().h();
        f271574k = iH;
        f271575l = r4.E("mmkv_compress_original_media_unfinished", iH, 1);
        f271576m = r4.E("mmkv_compress_original_media_record", iH, 1);
        f271577n = r4.E("mmkv_compress_original_media_link", iH, 1);
        f271578o = r4.E("mmkv_compress_original_media_report", iH, 1);
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        f271579p = c2.ya();
        f271581r = oh5.h.a(k0.f271562d);
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        f271582s = m2.ya();
        f271583t = new AtomicInteger(0);
    }

    public final void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "cleanTempDir", null);
        r7 r7Var = q7.f199827a;
        r6 r6Var = new r6(vj0.b.i0("compress_temp").n(), "image_compress_temp");
        if (!r6Var.m()) {
            r6Var.H();
        }
        w6.f(r6Var.o());
        r6 r6Var2 = new r6(vj0.b.i0("compress_temp").n(), "video_compress_temp");
        if (!r6Var2.m()) {
            r6Var2.H();
        }
        w6.f(r6Var2.o());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00bd A[Catch: all -> 0x033e, TryCatch #5 {all -> 0x033e, blocks: (B:153:0x0091, B:158:0x00b3, B:162:0x00c2, B:164:0x00e8, B:165:0x00eb, B:168:0x00f7, B:170:0x010b, B:171:0x010f, B:173:0x0115, B:175:0x0121, B:176:0x0129, B:161:0x00bd), top: B:258:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00e8 A[Catch: all -> 0x033e, TryCatch #5 {all -> 0x033e, blocks: (B:153:0x0091, B:158:0x00b3, B:162:0x00c2, B:164:0x00e8, B:165:0x00eb, B:168:0x00f7, B:170:0x010b, B:171:0x010f, B:173:0x0115, B:175:0x0121, B:176:0x0129, B:161:0x00bd), top: B:258:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x00f7 A[Catch: all -> 0x033e, TRY_ENTER, TryCatch #5 {all -> 0x033e, blocks: (B:153:0x0091, B:158:0x00b3, B:162:0x00c2, B:164:0x00e8, B:165:0x00eb, B:168:0x00f7, B:170:0x010b, B:171:0x010f, B:173:0x0115, B:175:0x0121, B:176:0x0129, B:161:0x00bd), top: B:258:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0265 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0268 A[Catch: all -> 0x025c, TryCatch #4 {all -> 0x025c, blocks: (B:218:0x025f, B:222:0x0268, B:224:0x0270, B:226:0x027d, B:227:0x0297, B:231:0x02a6, B:233:0x02f1, B:235:0x0305, B:236:0x030a, B:237:0x0310, B:239:0x0318, B:230:0x02a0, B:197:0x01a3, B:199:0x01a9, B:201:0x01af, B:203:0x01bb, B:208:0x01e7, B:204:0x01bf, B:206:0x01c6, B:211:0x0202, B:212:0x0219, B:214:0x021d), top: B:257:0x01a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r9v14, types: [long] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long b(long r34, xl1.h r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 874
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io1.l0.b(long, xl1.h, boolean):long");
    }

    public final int c(String inputVideo, String outputVideo) {
        kotlin.jvm.internal.o.g(inputVideo, "inputVideo");
        kotlin.jvm.internal.o.g(outputVideo, "outputVideo");
        n2 n2Var = new n2();
        VideoTransPara videoTransPara = new VideoTransPara();
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        PInt pInt3 = new PInt();
        PInt pInt4 = new PInt();
        com.tencent.mm.plugin.sight.base.e.e(inputVideo, pInt, pInt2, pInt3, pInt4, new PInt());
        VideoTransPara videoTransParaFa = mu0.r.Ka().Fa(videoTransPara, null);
        kotlin.jvm.internal.o.f(videoTransParaFa, "getC2CAlbumVideoPara(...)");
        videoTransParaFa.f66757h = x8.W1(pInt.value);
        videoTransParaFa.f66753d = pInt2.value;
        videoTransParaFa.f66754e = pInt3.value;
        int i16 = pInt4.value;
        if (i16 < videoTransParaFa.f66755f) {
            videoTransParaFa.f66755f = i16;
        }
        g(videoTransParaFa);
        videoTransParaFa.G = 9;
        float f16 = v55.c1.f378898a.f(v55.y.RepairerConfig_Media_ImportConstBRRatioMode_Float, 0.5f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "compressVideoWithSameQuality, useConstBRRatio = " + f16, null);
        if (f16 > 0.0f) {
            videoTransParaFa.P = 5;
        } else {
            videoTransParaFa.P = 12;
        }
        a aVarF = f(inputVideo, videoTransParaFa, n2Var, false, f16);
        videoTransParaFa.f66756g = aVarF.f271482d;
        videoTransParaFa.f66753d = aVarF.f271480b;
        videoTransParaFa.f66754e = aVarF.f271481c;
        videoTransParaFa.M = aVarF.f271483e;
        videoTransParaFa.N = aVarF.f271484f;
        int iC = t2.c(inputVideo, outputVideo, videoTransParaFa, false, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "transferVideo ret = " + iC, null);
        return iC;
    }

    public final int d(String str, String str2) {
        n2 n2Var = new n2();
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        PInt pInt3 = new PInt();
        PInt pInt4 = new PInt();
        com.tencent.mm.plugin.sight.base.e.e(str, pInt, pInt2, pInt3, pInt4, new PInt());
        VideoTransPara videoTransParaFa = mu0.r.Ka().Fa(com.tencent.mm.modelvideoh265toh264.j.a(str), null);
        kotlin.jvm.internal.o.d(videoTransParaFa);
        int i16 = videoTransParaFa.f66753d;
        int i17 = videoTransParaFa.f66754e;
        boolean z16 = i16 > i17;
        int i18 = z16 ? i17 : i16;
        int i19 = TAVExporter.VIDEO_EXPORT_WIDTH;
        if (i18 > 720) {
            if (!z16) {
                i16 = i17;
            }
            int i26 = ((((i16 * TAVExporter.VIDEO_EXPORT_WIDTH) / i18) + 4) / 8) * 8;
            videoTransParaFa.f66753d = z16 ? i26 : 720;
            if (!z16) {
                i19 = i26;
            }
            videoTransParaFa.f66754e = i19;
        }
        videoTransParaFa.f66757h = x8.W1(pInt.value);
        int i27 = pInt4.value;
        if (i27 < videoTransParaFa.f66755f) {
            videoTransParaFa.f66755f = i27;
        }
        g(videoTransParaFa);
        videoTransParaFa.G = 9;
        videoTransParaFa.P = 12;
        a aVarF = f(str, videoTransParaFa, n2Var, true, 0.0f);
        videoTransParaFa.f66756g = aVarF.f271482d;
        videoTransParaFa.f66753d = aVarF.f271480b;
        videoTransParaFa.f66754e = aVarF.f271481c;
        videoTransParaFa.M = aVarF.f271483e;
        videoTransParaFa.N = aVarF.f271484f;
        mu0.d dVar = f271584u;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("videoTransController");
            throw null;
        }
        int iC = t2.c(str, str2, videoTransParaFa, false, dVar);
        StringBuilder sb6 = new StringBuilder("convert h265 inputVideo = ");
        sb6.append(str);
        sb6.append(", outputVideo = ");
        sb6.append(str2);
        sb6.append(", duration = ");
        sb6.append(pInt.value);
        sb6.append(", ret = ");
        sb6.append(iC);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", sb6.toString(), null);
        if (iC != -1 || pInt.value >= 800) {
            return iC;
        }
        StringBuilder sb7 = new StringBuilder("compressVideoWithSendAlbumVideoQuality, pDuration.value = ");
        sb7.append(pInt.value);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", sb7.toString(), null);
        return -1000;
    }

    public final synchronized void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "convertOriginalMediaFinish, duration = " + (System.currentTimeMillis() - f271580q), null);
        synchronized (i()) {
            f271564a.i().clear();
        }
        bv4.m mVarC = bv4.n0.c(p7.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.clean.CleanService");
        ho1.f0 f0Var = (ho1.f0) mVarC;
        if (f0Var.f263650d == null) {
            ho1.v vVar = new ho1.v(f0Var);
            vVar.e();
            f0Var.f263650d = vVar;
        }
        r4 r4Var = f271575l;
        long jP = r4Var.p("mmkv_compress_original_media_done_count", 0L);
        long jP2 = r4Var.p("mmkv_compress_original_media_compressed_size", 0L);
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.c(26980, 30000, Long.valueOf(jP), Long.valueOf(jP2));
        long j16 = r4Var.getLong("mmkv_compress_original_last_task_start_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "convertOriginalMediaFinish, lastTaskIsResume = " + f271566c + ", durationFromMMKV = " + jCurrentTimeMillis, null);
        Object[] objArr = new Object[6];
        objArr[0] = 30000;
        objArr[1] = Long.valueOf(jP);
        objArr[2] = Long.valueOf(jP2);
        objArr[3] = z16 ? "finish" : "stop";
        objArr[4] = f271566c ? "resume" : "new";
        if (j16 == 0) {
            jCurrentTimeMillis = -1;
        }
        objArr[5] = Long.valueOf(jCurrentTimeMillis);
        fVar.c(26980, objArr);
        f271570g = false;
        r4.E("mmkv_compress_original_media_record", f271574k, 1).d();
        r4Var.remove("mmkv_compress_original_media_unfinished_flag");
        r4Var.remove("mmkv_compress_original_media_done_count");
        r4Var.remove("mmkv_compress_original_media_total_count");
        r4Var.remove("mmkv_compress_original_media_compressed_size");
        r4Var.remove("mmkv_compress_original_media_send_compressed_size");
        r4Var.remove("mmkv_compress_original_media_recv_compressed_size");
        r4Var.remove("mmkv_compress_original_media_recv_expected_size");
        r4Var.remove("mmkv_compress_original_media_recv_expected_size");
        f271576m.d();
        if (z16) {
            a();
        }
    }

    public final a f(String path, VideoTransPara ABAPrams, n2 abaParamsContainer, boolean z16, float f16) {
        boolean z17;
        int i16;
        char c16;
        int i17;
        int i18;
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(ABAPrams, "ABAPrams");
        kotlin.jvm.internal.o.g(abaParamsContainer, "abaParamsContainer");
        ABAPrams aBAPramsB = AdaptiveAdjustBitrate.b(path, ABAPrams.f66754e, ABAPrams.f66753d, ABAPrams.f66755f, ABAPrams.f66756g, 10.0f, 0.0f, !z16 ? 13 : 14, ABAPrams.f66769w, ABAPrams.P * 1.0f, ABAPrams.f66771y, ABAPrams.f66772z, ABAPrams.A, ABAPrams.B, ABAPrams.C, false, new com.tencent.mm.plugin.sight.base.a());
        abaParamsContainer.f179088a = aBAPramsB;
        int i19 = ABAPrams.f66756g;
        int i26 = ABAPrams.f66753d;
        int i27 = ABAPrams.f66754e;
        char c17 = 0;
        boolean z18 = false;
        float f17 = 28.0f;
        int i28 = 3000;
        char c18 = '\uffff';
        if (f16 <= 0.0f || aBAPramsB == null || (i18 = aBAPramsB.inputKbps) <= 0) {
            float f18 = v55.c1.f378898a.f(v55.y.RepairerConfig_Media_ImportVideoHEVCCRFRatio_Float, 0.0f);
            ABAPrams aBAPrams = abaParamsContainer.f179088a;
            if (aBAPrams != null) {
                i19 = aBAPrams.outputKbps * 1000;
                f17 = (aBAPrams.crf / 100.0f) + f18;
                i28 = (int) (aBAPrams.vbvBufferSize * (1 - (f18 / 10.0f)));
                z17 = aBAPrams.skipVideoCompress > 0;
                c18 = 0;
            } else {
                z17 = false;
            }
            if (aBAPrams == null || aBAPrams.resolutionAdjust <= 0 || z16) {
                c17 = c18;
            } else {
                i26 = aBAPrams.outputWidth;
                i27 = aBAPrams.outputHeight;
            }
            m2.ga().o(abaParamsContainer.f179088a);
            i16 = i26;
            c16 = c17;
            z18 = z17;
            i17 = i19;
        } else {
            i17 = (int) (i18 * 1000 * f16);
            i16 = i26;
            c16 = '\uffff';
        }
        if (!z16 && abaParamsContainer.f179088a.inputKbps < 1600) {
            z18 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "ABA: Compress_original_video remuxScene " + ABAPrams.G + " useConstBRRatioMode:" + f16 + " videoBitrate " + i17 + " targetWidth " + i16 + " targetHeight " + i27 + " crf " + f17 + " vbvBufferSize" + i28 + " skipTrans" + z18 + " errCode:" + ((int) c16), null);
        return new a(c16, i16, i27, i17, f17, i28, z18, abaParamsContainer.f179088a);
    }

    public final VideoTransPara g(VideoTransPara videoTransPara) {
        int iSa;
        videoTransPara.f66767u = 1;
        videoTransPara.f66771y = 10;
        videoTransPara.f66772z = 10;
        int iR = rg0.j1.u().d().r(y2.USERINFO_C2C_HEVC_INT_SYNC, 0);
        if (iR == 1) {
            iSa = 0;
        } else if (iR != 2) {
            iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_media_c2c_adaptive_config, 0);
        } else {
            iSa = 13;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaSoftH265Config", "getC2cAdaptiveConfig:" + iSa, null);
        videoTransPara.P = iSa;
        videoTransPara.Q = 0;
        videoTransPara.B = 0;
        videoTransPara.C = 36;
        videoTransPara.f66769w = 0.52f;
        videoTransPara.f66770x = 1.0f;
        videoTransPara.f66768v = 0;
        boolean zCa = ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).Ca();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "getABAPras, enableH265 = " + zCa, null);
        videoTransPara.A = zCa ? 1 : 0;
        videoTransPara.D = 0;
        videoTransPara.E = 51;
        videoTransPara.F = videoTransPara.f66756g;
        videoTransPara.G = 1;
        if ((vn.r.a() & 255) < 30 || Build.VERSION.SDK_INT <= 25) {
            videoTransPara.f66767u = 0;
        }
        return videoTransPara;
    }

    public final o0 h() {
        r4 r4Var = f271575l;
        return new o0(r4Var.p("mmkv_compress_original_media_last_task_compressed_size", 0L), r4Var.p("mmkv_compress_original_media_last_task_send_compressed_size", 0L), r4Var.p("mmkv_compress_original_media_last_task_recv_compressed_size", 0L), r4Var.p("mmkv_compress_original_media_last_task_send_expected_size", 0L), r4Var.p("mmkv_compress_original_media_last_task_recv_expected_size", 0L));
    }

    public final List i() {
        return (List) ((oh5.n) f271581r).getValue();
    }

    public final boolean j(String str, String str2) {
        com.tencent.mm.modelimage.e eVarB = com.tencent.mm.modelimage.f.b(str);
        int i16 = eVarB.f66874d;
        int i17 = eVarB.f66873c;
        PBool pBool = new PBool();
        pBool.value = true;
        r7 r7Var = q7.f199827a;
        r6 r6VarN = vj0.b.i0("wxam_temp").n();
        z7 z7VarA = z7.a(str);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        String strO = new r6(r6VarN, strSubstring).o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        boolean zF = com.tencent.mm.modelimage.f.f(str, strO, i17, i16, pBool, 70, 0, false);
        if (zF) {
            zF = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).ya(strO, str2, 1) >= 0;
        }
        w6.h(strO);
        return zF;
    }

    public final synchronized void k(Set msgIdSet, boolean z16) {
        kotlin.jvm.internal.o.g(msgIdSet, "msgIdSet");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "compressOriginalImage, isResume = " + z16 + ", isTaskRunning = " + f271570g + ", msgIdSet = " + msgIdSet.size(), null);
        if (msgIdSet.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "compressOriginalMedia, empty set, return", null);
            return;
        }
        if (f271570g) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "compressOriginalMedia, task already running, return", null);
            return;
        }
        f271583t = new AtomicInteger(0);
        f271580q = System.currentTimeMillis();
        synchronized (this) {
            if (!f271571h) {
                ((com.tencent.mm.feature.performance.adpf.s0) ((c70.f) bv4.n0.c(c70.f.class))).ga(CompressOriginalMediaService$CompressOriginalMediaAdpfCallback.INSTANCE);
                f271571h = true;
            }
            CancellationSignal cancellationSignal = new CancellationSignal();
            f271573j = cancellationSignal;
            f271584u = new mu0.d();
            if (z16) {
                f271566c = true;
                f271565b = 1;
            } else {
                f271576m.d();
                Iterator it = msgIdSet.iterator();
                while (it.hasNext()) {
                    f271576m.y(String.valueOf(((Number) it.next()).longValue()), 0L);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "Save msgid and path to MMKV done", null);
                r4 r4Var = f271575l;
                r4Var.remove("mmkv_compress_original_media_last_task_compressed_size");
                r4Var.remove("mmkv_compress_original_media_last_task_send_compressed_size");
                r4Var.remove("mmkv_compress_original_media_last_task_recv_compressed_size");
                r4Var.remove("mmkv_compress_original_media_last_task_send_expected_size");
                r4Var.remove("mmkv_compress_original_media_last_task_recv_expected_size");
                r4Var.putLong("mmkv_compress_original_last_task_start_time", System.currentTimeMillis());
                long jD = x8.D(a3.f181960a);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "totalMemInGb = " + jD, null);
                if (jD > 10) {
                    f271565b = 4;
                }
            }
            if (kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_compress_media_single_thread", "0", false, true))) {
                f271565b = 1;
            }
            r4 r4Var2 = f271575l;
            r4Var2.C("mmkv_compress_original_media_unfinished_flag", true);
            int size = msgIdSet.size();
            r4Var2.x("mmkv_compress_original_media_total_count", size);
            AtomicInteger atomicInteger = new AtomicInteger(0);
            AtomicLong atomicLong = new AtomicLong(r4Var2.p("mmkv_compress_original_media_compressed_size", 0L));
            AtomicLong atomicLong2 = new AtomicLong(r4Var2.p("mmkv_compress_original_media_send_compressed_size", 0L));
            AtomicLong atomicLong3 = new AtomicLong(r4Var2.p("mmkv_compress_original_media_recv_compressed_size", 0L));
            AtomicLong atomicLong4 = new AtomicLong(r4Var2.p("mmkv_compress_original_media_recv_expected_size", 0L));
            AtomicLong atomicLong5 = new AtomicLong(r4Var2.p("mmkv_compress_original_media_recv_expected_size", 0L));
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            r4 r4Var3 = f271578o;
            h0Var.f292782d = new AtomicLong(r4Var3.p("mmkv_compress_original_media_report_send_img", 0L));
            kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
            h0Var2.f292782d = new AtomicLong(r4Var3.p("mmkv_compress_original_media_report_recv_img", 0L));
            kotlin.jvm.internal.h0 h0Var3 = new kotlin.jvm.internal.h0();
            h0Var3.f292782d = new AtomicLong(r4Var3.p("mmkv_compress_original_media_report_send_video", 0L));
            kotlin.jvm.internal.h0 h0Var4 = new kotlin.jvm.internal.h0();
            h0Var4.f292782d = new AtomicLong(r4Var3.p("mmkv_compress_original_media_report_recv_video", 0L));
            ql3.f.INSTANCE.c(26980, 20000, Integer.valueOf(size));
            boolean z17 = ht4.b1.f264818a;
            if (!ht4.b1.f264818a) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "before compressRunnable", null);
                ((rd5.t0) rd5.t0.f344539d).a(new j0(msgIdSet, cancellationSignal, atomicLong2, atomicLong3, atomicLong4, h0Var, h0Var2, h0Var3, h0Var4, atomicInteger, size, atomicLong, atomicLong5));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "diskFull return", null);
                Iterator it5 = f271572i.iterator();
                while (it5.hasNext()) {
                    ((f0) it5.next()).a(1.0f, 0L, 0L, 0L, 0L, 0L, true);
                }
            }
        }
    }

    public final void l() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "suspendTaskManuallySync, compressingFileCount = " + f271583t.get(), null);
        f271567d = true;
        f271568e = true;
        while (f271583t.get() > 0) {
            try {
                Thread.sleep(1000L);
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CompressOriginalMediaService", "suspendTaskManuallySync sleep error", null);
            }
        }
    }

    public final void m() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "tryToResumeCompressMediaTaskAsync", null);
        boolean z16 = ht4.b1.f264818a;
        if (ht4.b1.f264818a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "diskFull return", null);
            return;
        }
        if (!kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_resume_unifinish_compress_task", "1", false, true))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "tryToResumeCompressMediaTaskAsync expt false, return", null);
            return;
        }
        a();
        if (!f271575l.i("mmkv_compress_original_media_unfinished_flag", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "NO unfinished task, return", null);
            return;
        }
        long jP = r4.G().p("compress_task_last_resume_time", 0L);
        long jP2 = r4.G().p("compress_task_last_resume_count", 0L) + 1;
        if (System.currentTimeMillis() - jP > 600000) {
            jP2 = 0;
        }
        r4.G().y("compress_task_last_resume_count", jP2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "tryToResumeCompressMediaTaskAsync, lastCount = " + jP2, null);
        if (jP2 > 3) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CompressOriginalMediaService", "too frequent resume, task finish", null);
            e(true);
            r4.G().y("compress_task_last_resume_count", 0L);
            r4.G().y("compress_task_last_resume_time", 0L);
            ql3.f.INSTANCE.c(26980, -40000);
            return;
        }
        r4.G().y("compress_task_last_resume_time", System.currentTimeMillis());
        HashSet hashSet = new HashSet();
        String[] strArrB = r4.E("mmkv_compress_original_media_record", f271574k, 1).b();
        kotlin.jvm.internal.o.f(strArrB, "allKeys(...)");
        for (String str : strArrB) {
            kotlin.jvm.internal.o.d(str);
            hashSet.add(Long.valueOf(Long.parseLong(str)));
        }
        k(hashSet, true);
    }

    public final void n() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "wakeTask", null);
        if (f271568e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "wakeTask suspended manually, return", null);
            return;
        }
        f271567d = false;
        synchronized (f271569f) {
            try {
                f271569f.notifyAll();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CompressOriginalMediaService", "wakeTask impl notify", null);
            } catch (InterruptedException unused) {
            }
        }
    }
}
