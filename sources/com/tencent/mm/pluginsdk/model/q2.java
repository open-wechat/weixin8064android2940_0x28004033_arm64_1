package com.tencent.mm.pluginsdk.model;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.gcm.Task;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import com.tencent.mm.plugin.sight.base.ABAPrams;
import com.tencent.mm.plugin.sight.base.AdaptiveAdjustBitrate;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public class q2 extends Thread {

    /* renamed from: v */
    public static final HashMap f179119v = new HashMap();

    /* renamed from: w */
    public static final Object f179120w = new byte[0];

    /* renamed from: x */
    public static m6 f179121x;

    /* renamed from: y */
    public static int f179122y;

    /* renamed from: d */
    public final Context f179123d;

    /* renamed from: e */
    public final List f179124e;

    /* renamed from: f */
    public final Intent f179125f;

    /* renamed from: g */
    public final String f179126g;

    /* renamed from: h */
    public final int f179127h;

    /* renamed from: i */
    public final boolean f179128i;

    /* renamed from: m */
    public com.tencent.mm.modelimage.a f179129m;

    /* renamed from: n */
    public String f179130n;

    /* renamed from: s */
    public final o2 f179135s;

    /* renamed from: t */
    public boolean f179136t;

    /* renamed from: u */
    public final n2 f179137u = new n2();

    /* renamed from: o */
    public final List f179131o = new ArrayList();

    /* renamed from: p */
    public final List f179132p = new ArrayList();

    /* renamed from: q */
    public final List f179133q = new ArrayList();

    /* renamed from: r */
    public final List f179134r = new ArrayList();

    public q2(Context context, List list, Intent intent, String str, int i16, o2 o2Var, boolean z16) {
        this.f179123d = context;
        this.f179124e = list;
        this.f179125f = intent;
        this.f179135s = o2Var;
        this.f179126g = str;
        this.f179127h = i16;
        this.f179128i = z16;
    }

    public static VideoTransPara a(String str, PInt pInt, n2 n2Var, String str2) {
        int i16;
        char c16;
        char c17;
        VideoTransPara videoTransPara;
        VideoTransPara videoTransPara2;
        int i17;
        int i18;
        String str3;
        if (mu0.r.Ka().ma(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportMultiVideo", "check remuxing, this video had wx meta do not remuxing. %s ", str);
            pInt.value = 1;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(422L, 51L, 1L, false);
            return null;
        }
        VideoTransPara videoTransParaA = com.tencent.mm.modelvideoh265toh264.j.a(str);
        Boolean boolValueOf = Boolean.valueOf(com.tencent.mm.modelvideoh265toh264.j.h(str));
        VideoTransPara videoTransParaFa = mu0.r.Ka().Fa(videoTransParaA, str2);
        if (videoTransParaFa == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportMultiVideo", "get C2C album video para is null. old para %s", videoTransParaA);
            pInt.value = -5;
            return null;
        }
        if (r2.f179142a.a()) {
            videoTransParaFa.A = 1;
        }
        Boolean boolValueOf2 = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_enable_c2c_soft_encode_vcodec2_faster_preset, 1) > 0);
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_enable_c2c_soft_encode_vcodec2_crf_preset, 14);
        int i19 = v55.c1.f378898a.i(v55.y.RepairerConfig_Media_ImportVideoHEVC_CRF_Int, 0);
        if (iSa > 0 || i19 > 0) {
            videoTransParaFa.P = iSa;
            if (i19 > 0) {
                videoTransParaFa.P = i19;
            }
        } else if (boolValueOf2.booleanValue()) {
            videoTransParaFa.P = 16;
        }
        int[] iArr = {0, 0, 0, 0, 0};
        iArr[0] = videoTransParaFa.f66756g;
        iArr[1] = videoTransParaFa.f66753d;
        iArr[2] = videoTransParaFa.f66754e;
        int i26 = videoTransParaFa.f66767u;
        if ((i26 == 1 || i26 == 2) && ((i16 = videoTransParaFa.G) == 2 || i16 == 4 || i16 == 1)) {
            com.tencent.mm.plugin.sight.base.a aVar = new com.tencent.mm.plugin.sight.base.a();
            if (mu0.a.a()) {
                aVar.f152629a = false;
            }
            c16 = 4;
            c17 = 2;
            videoTransPara = null;
            videoTransPara2 = videoTransParaFa;
            ABAPrams aBAPramsB = AdaptiveAdjustBitrate.b(str, videoTransParaFa.f66754e, videoTransParaFa.f66753d, videoTransParaFa.f66755f, videoTransParaFa.f66756g, 10.0f, 0.0f, videoTransParaFa.G, videoTransParaFa.f66769w, videoTransParaFa.P * 1.0f, videoTransParaFa.f66771y, videoTransParaFa.f66772z, videoTransParaFa.A, videoTransParaFa.B, videoTransParaFa.C, false, aVar);
            n2Var.f179088a = aBAPramsB;
            if (aBAPramsB != null) {
                i17 = 0;
                iArr[0] = aBAPramsB.outputKbps * 1000;
                iArr[3] = aBAPramsB.crf;
                iArr[4] = aBAPramsB.vbvBufferSize;
            } else {
                i17 = 0;
            }
            if (aBAPramsB == null || aBAPramsB.resolutionAdjust <= 0) {
                i18 = 1;
            } else {
                i18 = 1;
                iArr[1] = aBAPramsB.outputWidth;
                iArr[2] = aBAPramsB.outputHeight;
            }
            str3 = "MicroMsg.ImportMultiVideo";
            com.tencent.mm.sdk.platformtools.m2.j(str3, "ABA: Adaptive Bitrate Methods:videoBitrate [%d]  targetWidth [%d]  targetHeight [%d] crf[%d] vbvBufferSize[%d]", Integer.valueOf(iArr[i17]), Integer.valueOf(iArr[i18]), Integer.valueOf(iArr[2]), Integer.valueOf(iArr[3]), Integer.valueOf(iArr[4]));
            aw0.m2.ga().o(n2Var.f179088a);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportMultiVideo", "c2c ABA: No use ABA algorithm", null);
            c16 = 4;
            c17 = 2;
            i17 = 0;
            videoTransPara2 = videoTransParaFa;
            videoTransPara = null;
            str3 = "MicroMsg.ImportMultiVideo";
            i18 = 1;
        }
        int i27 = iArr[i17];
        videoTransPara2.f66756g = i27;
        videoTransPara2.f66753d = iArr[i18];
        videoTransPara2.f66754e = iArr[c17];
        videoTransPara2.M = iArr[3] / 100.0f;
        videoTransPara2.N = iArr[c16];
        int i28 = videoTransParaA.f66756g;
        if (i28 <= 640000 || i27 > i28) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "new bitrate is bigger than old bitrate %s %s", videoTransPara2, videoTransParaA);
            if (boolValueOf.booleanValue()) {
                pInt.value = i17;
                return videoTransParaA;
            }
            pInt.value = i18;
            return videoTransPara;
        }
        if (videoTransParaA.f66757h * 1000 >= ho.a.f263459a.a() * 1000) {
            pInt.value = -6;
            return videoTransPara;
        }
        if (boolValueOf.booleanValue()) {
            pInt.value = i17;
        } else {
            boolean zO = w4.o(com.tencent.mm.sdk.platformtools.a3.f181960a);
            pInt.value = SightVideoJNI.shouldRemuxingVFS(str, videoTransPara2.f66753d, videoTransPara2.f66754e, zO ? 10485760 : q3.a(), zO ? 60000.0d : r2.a() * 1000, 1000000);
        }
        return videoTransPara2;
    }

    public static void b(String str, int[] iArr, int i16, int i17) {
        fo.d dVar;
        try {
            dVar = new fo.d();
        } catch (Throwable th6) {
            th = th6;
            dVar = null;
        }
        try {
            dVar.setDataSource(str);
            int iO = x8.O(dVar.extractMetadata(18), 0);
            int iO2 = x8.O(dVar.extractMetadata(19), 0);
            iArr[0] = iO;
            iArr[1] = iO2;
            for (int i18 = 0; i18 < 3; i18++) {
                if (iO % 2 == 0 && iO2 % 2 == 0) {
                    if ((iO >= iO2 && (iO <= i16 || iO2 <= i17)) || (iO <= iO2 && (iO <= i17 || iO2 <= i16))) {
                        break;
                    }
                    iO /= 2;
                    iO2 /= 2;
                }
                try {
                    dVar.release();
                } catch (IOException unused) {
                }
                int i19 = iArr[0];
                if (i19 % 2 != 0) {
                    iArr[0] = i19 + 1;
                }
                int i26 = iArr[1];
                if (i26 % 2 != 0) {
                    iArr[1] = i26 + 1;
                    return;
                }
                return;
            }
            iArr[0] = iO;
            iArr[1] = iO2;
            try {
                dVar.release();
            } catch (IOException unused2) {
            }
            int i27 = iArr[0];
            if (i27 % 2 != 0) {
                iArr[0] = i27 + 1;
            }
            int i28 = iArr[1];
            if (i28 % 2 != 0) {
                iArr[1] = i28 + 1;
            }
        } catch (Throwable th7) {
            th = th7;
            try {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImportMultiVideo", "VFSMediaMetadataRetriever error", th);
                if (dVar != null) {
                    try {
                        dVar.release();
                    } catch (IOException unused3) {
                    }
                }
                int i29 = iArr[0];
                if (i29 % 2 != 0) {
                    iArr[0] = i29 + 1;
                }
                int i36 = iArr[1];
                if (i36 % 2 != 0) {
                    iArr[1] = i36 + 1;
                }
            } finally {
            }
        }
    }

    public static long c(int i16) {
        return i16 != 1 ? 2L : 5L;
    }

    public static boolean d(String str) {
        boolean zContainsKey;
        synchronized (f179120w) {
            zContainsKey = f179119v.containsKey(str);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportMultiVideo", "check %s is remuxing, ret %B", str, Boolean.valueOf(zContainsKey));
        return zContainsKey;
    }

    public static void g(boolean z16, String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AtomStatUtil", "report video remuxing but path is null.", null);
            return;
        }
        try {
            long jL = w6.l(str);
            long jL2 = w6.l(str2);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11098, Integer.valueOf(TXLiteAVCode.WARNING_VIRTUAL_BACKGROUND_DEVICE_UNSURPORTED), (z16 ? 1 : 0) + ";" + jL + ";" + jL2 + ";" + ((int) ((100 * jL2) / jL)));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AtomStatUtil", e16, "", new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AtomStatUtil", "reportVideoRemuxing error : " + e16.toString(), null);
        }
    }

    public static void i(String str, int i16) {
        int i17;
        int i18;
        int i19;
        if (i16 == 1) {
            i17 = 220;
            i18 = la.CTRL_INDEX;
            i19 = 219;
        } else {
            i17 = 234;
            i18 = 242;
            i19 = 233;
        }
        int iL = (int) (w6.l(str) / 1024);
        int[] iArr = {512, 1024, 2048, 5120, 8192, Task.EXTRAS_LIMIT_BYTES, 15360, 20480};
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int iQ1 = x8.q1((Integer) ql3.f.u(iL, iArr, i17, i18));
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var2.idkeyStat(106L, iQ1, 1L, false);
        g0Var2.idkeyStat(106L, i19, 1L, false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:360|(15:362|363|478|364|(0)(1:368)|(1:372)|373|484|374|375|(0)|(1:389)(1:390)|486|391|(2:396|397)(3:398|(1:400)(3:401|(1:403)(1:404)|405)|406))(1:369)|370|(0)|373|484|374|375|(0)|(0)(0)|486|391|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:476|358)|(13:360|(15:362|363|478|364|(0)(1:368)|(1:372)|373|484|374|375|(0)|(1:389)(1:390)|486|391|(2:396|397)(3:398|(1:400)(3:401|(1:403)(1:404)|405)|406))(1:369)|370|(0)|373|484|374|375|(0)|(0)(0)|486|391|(0)(0))(1:386)|387|(0)(0)|486|391|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x03c4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x03e1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x03e2, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ImportMultiVideo", r0, "", new java.lang.Object[0]);
        r0 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:303:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0380 A[Catch: Exception -> 0x03c6, TryCatch #5 {Exception -> 0x03c6, blocks: (B:364:0x0364, B:366:0x036c, B:368:0x0376, B:372:0x0380, B:373:0x0385), top: B:478:0x0364 }] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x04c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(android.content.Context r30, android.content.Intent r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.q2.e(android.content.Context, android.content.Intent):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v10 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r23v9, types: [java.lang.Long, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [int] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(java.lang.String r25, java.lang.String r26, java.lang.String r27, android.content.Intent r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.q2.f(java.lang.String, java.lang.String, java.lang.String, android.content.Intent, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x036c A[PHI: r12 r41 r46
  0x036c: PHI (r12v15 java.lang.Object[]) = (r12v11 java.lang.Object[]), (r12v16 java.lang.Object[]) binds: [B:286:0x0369, B:229:0x0127] A[DONT_GENERATE, DONT_INLINE]
  0x036c: PHI (r41v2 java.util.HashMap) = (r41v0 java.util.HashMap), (r41v3 java.util.HashMap) binds: [B:286:0x0369, B:229:0x0127] A[DONT_GENERATE, DONT_INLINE]
  0x036c: PHI (r46v6 com.tencent.mm.pluginsdk.model.p2) = (r46v2 com.tencent.mm.pluginsdk.model.p2), (r46v7 com.tencent.mm.pluginsdk.model.p2) binds: [B:286:0x0369, B:229:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x05c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(int r46, java.lang.String r47, java.lang.String r48, int r49, com.tencent.mm.modelcontrol.VideoTransPara r50, android.content.Intent r51) {
        /*
            Method dump skipped, instructions count: 1605
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.q2.h(int, java.lang.String, java.lang.String, int, com.tencent.mm.modelcontrol.VideoTransPara, android.content.Intent):void");
    }

    public final void j(boolean z16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(106L, this.f179127h == 1 ? z16 ? 217 : 218 : z16 ? x61.z0.CTRL_INDEX : x61.b0.CTRL_INDEX, 1L, false);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        Context context = this.f179123d;
        Intent intent = this.f179125f;
        List list = this.f179124e;
        if (list == null || list.size() <= 0) {
            e(context, intent);
        } else {
            for (int i16 = 0; i16 < list.size() && !this.f179136t; i16++) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportMultiVideo", "start to import %s", list.get(i16));
                Intent intent2 = new Intent();
                intent2.setData(Uri.parse("file://" + ((String) list.get(i16))));
                if (intent != null) {
                    intent2.putExtra("ImportMsgLocalId", intent.getLongExtra("ImportMsgLocalId", -1L));
                    if (i16 == 0) {
                        Object objA = m45.d.a(intent, "key_quote_extcommon");
                        if (objA instanceof wn4.b) {
                            m45.d.b(intent2, "key_quote_extcommon", objA, new m45.h());
                        }
                    }
                }
                e(context, intent2);
            }
        }
        if (this.f179135s == null || this.f179136t) {
            return;
        }
        x3.h(new m2(this));
    }
}
