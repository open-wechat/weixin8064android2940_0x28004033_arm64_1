package com.tencent.mm.modelvideoh265toh264;

import android.media.MediaFormat;
import android.os.SystemClock;
import android.text.TextUtils;
import aw0.s2;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import java.io.IOException;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class j {

    /* renamed from: a */
    public static final Object f67578a = new Object();

    /* renamed from: b */
    public static volatile boolean f67579b;

    public static VideoTransPara a(String str) throws IOException {
        m2.j("MicroMsg.TransferUtil", "buildPara\uff1asrcPath %s ", str);
        VideoTransPara videoTransPara = new VideoTransPara();
        Boolean boolValueOf = Boolean.valueOf(h(str));
        m2.j("MicroMsg.TransferUtil", "Video format is h265 : %s", boolValueOf);
        if (boolValueOf.booleanValue()) {
            try {
                fo.d dVar = new fo.d();
                dVar.setDataSource(str);
                int iO = x8.O(dVar.extractMetadata(9), 0);
                videoTransPara.f66757h = iO;
                videoTransPara.f66757h = x8.W1(iO);
                videoTransPara.f66753d = x8.O(dVar.extractMetadata(18), 0);
                videoTransPara.f66754e = x8.O(dVar.extractMetadata(19), 0);
                videoTransPara.f66756g = x8.O(dVar.extractMetadata(20), 0);
                d(str, videoTransPara);
                dVar.release();
            } catch (IOException | IllegalArgumentException e16) {
                m2.n("MicroMsg.TransferUtil", e16, "fetch mediaInfo from MediaMetadataRetriever failed", new Object[0]);
                com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
                if (bVarC != null) {
                    videoTransPara.f66757h = x8.W1(bVarC.f152630a);
                    videoTransPara.f66753d = bVarC.f152632c;
                    videoTransPara.f66754e = bVarC.f152633d;
                    videoTransPara.f66756g = bVarC.f152631b;
                    videoTransPara.f66755f = bVarC.f152634e;
                }
            }
            if (videoTransPara.f66756g <= 0 || videoTransPara.f66754e <= 0 || videoTransPara.f66753d <= 0) {
                MediaFormat mediaFormat = null;
                m2.e("MicroMsg.TransferUtil", "error get video info, retry", null);
                fo.c cVar = new fo.c();
                try {
                    try {
                        cVar.k(str);
                        int i16 = 0;
                        while (true) {
                            if (i16 >= cVar.d()) {
                                break;
                            }
                            MediaFormat mediaFormatE = cVar.e(i16);
                            if (mediaFormatE.containsKey("mime") && mediaFormatE.getString("mime").contains("video")) {
                                mediaFormat = mediaFormatE;
                                break;
                            }
                            i16++;
                        }
                        if (mediaFormat != null) {
                            if (mediaFormat.containsKey("durationUs")) {
                                int integer = mediaFormat.getInteger("durationUs");
                                videoTransPara.f66757h = integer;
                                videoTransPara.f66757h = Math.round(integer / 1000000.0f);
                            }
                            if (mediaFormat.containsKey("width") && mediaFormat.containsKey("height")) {
                                videoTransPara.f66753d = mediaFormat.getInteger("width");
                                videoTransPara.f66754e = mediaFormat.getInteger("height");
                            }
                            if (mediaFormat.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE)) {
                                videoTransPara.f66756g = mediaFormat.getInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE);
                            }
                        }
                    } catch (Exception e17) {
                        m2.n("MicroMsg.TransferUtil", e17, "retry get video info error", new Object[0]);
                    }
                } finally {
                    cVar.g();
                }
            }
        } else {
            PInt pInt = new PInt();
            PInt pInt2 = new PInt();
            PInt pInt3 = new PInt();
            PInt pInt4 = new PInt();
            PInt pInt5 = new PInt();
            com.tencent.mm.plugin.sight.base.e.e(str, pInt, pInt2, pInt3, pInt4, pInt5);
            videoTransPara.f66757h = x8.W1(pInt.value);
            videoTransPara.f66753d = pInt2.value;
            videoTransPara.f66754e = pInt3.value;
            videoTransPara.f66755f = pInt4.value;
            videoTransPara.f66756g = pInt5.value;
        }
        return videoTransPara;
    }

    public static VideoTransPara b(VideoTransPara videoTransPara, String str) throws Throwable {
        VideoTransPara videoTransParaFa = mu0.r.Ka().Fa(videoTransPara, null);
        if (videoTransParaFa == null) {
            m2.j("MicroMsg.TransferUtil", "get C2C album video para is null. old para %s", videoTransPara);
            try {
                VideoTransPara videoTransPara2 = new VideoTransPara();
                int[] iArr = new int[2];
                g(str, iArr);
                videoTransPara2.f66753d = iArr[0];
                videoTransPara2.f66754e = iArr[1];
                videoTransPara2.f66756g = com.tencent.mm.plugin.sight.base.d.f152656c;
                videoTransPara2.f66764r = com.tencent.mm.plugin.sight.base.d.f152655b;
                videoTransPara2.f66763q = 2;
                videoTransPara2.f66755f = (int) com.tencent.mm.plugin.sight.base.d.f152657d;
                videoTransPara2.f66757h = f(str);
                return videoTransPara2;
            } catch (Exception e16) {
                m2.n("MicroMsg.TransferUtil", e16, "compressBitrateDefault failed: %s", e16.getMessage());
                return null;
            }
        }
        m2.j("MicroMsg.TransferUtil", "compress new para is %s  old para is:%s", videoTransParaFa, videoTransPara);
        int i16 = videoTransPara.f66756g;
        if (i16 <= 640000 || videoTransParaFa.f66756g > i16) {
            m2.j("MicroMsg.TransferUtil", "new bitrate is bigger than old bitrate %s %s", videoTransParaFa, videoTransPara);
            videoTransParaFa.f66756g = Math.max(Math.min(videoTransParaFa.f66756g, videoTransPara.f66756g), 640000);
        }
        int i17 = videoTransPara.f66753d;
        int i18 = videoTransPara.f66754e;
        if (i18 * i17 < videoTransParaFa.f66753d * videoTransParaFa.f66754e * 0.85d) {
            int i19 = i17 % 16;
            if (i19 != 0) {
                int i26 = (16 - i19) + i17;
                i17 = i26 < Integer.MAX_VALUE ? i26 : i17 - i19;
            }
            videoTransParaFa.f66753d = i17;
            int i27 = i18 % 16;
            if (i27 != 0) {
                int i28 = (16 - i27) + i18;
                i18 = i28 < Integer.MAX_VALUE ? i28 : i18 - i27;
            }
            videoTransParaFa.f66754e = i18;
            m2.j("MicroMsg.TransferUtil", "new resolution is bigger than old, value[%d %d]", Integer.valueOf(i17), Integer.valueOf(videoTransParaFa.f66754e));
        }
        if (videoTransPara.f66755f >= 45 && videoTransPara.f66757h * 1000 >= 180000) {
            m2.j("MicroMsg.TransferUtil", "make fps lower", null);
            videoTransParaFa.f66755f = (int) com.tencent.mm.plugin.sight.base.d.f152657d;
        }
        m2.j("MicroMsg.TransferUtil", "final para is %s", videoTransPara);
        return videoTransParaFa;
    }

    public static void c(String str, String str2, VideoTransPara videoTransPara, long j16) throws Throwable {
        m2.o("MicroMsg.TransferUtil", "fallbackTransferWithVideoTransfer, srcPath:%s, dstPath:%s, newPara:%s", str, str2, videoTransPara);
        m mVar = new m();
        mVar.b(str, str2, videoTransPara);
        mVar.f67597p = true;
        mVar.f67598q = true;
        int iD = mVar.d(0L, f(str));
        m2.j("MicroMsg.TransferUtil", "fallbackTransferWithVideoTransfer, finish, segRet:%s", Integer.valueOf(iD));
        e(iD, j16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0041, code lost:
    
        r0 = r7.getInteger("frame-rate");
        r12.f66755f = r0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransferUtil", "fps: %s", java.lang.Integer.valueOf(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(java.lang.String r11, com.tencent.mm.modelcontrol.VideoTransPara r12) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "mime"
            java.lang.String r1 = "MicroMsg.TransferUtil"
            r2 = 1
            r3 = 0
            r4 = 0
            fo.c r5 = new fo.c     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r5.<init>()     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r5.k(r11)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            int r4 = r5.d()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r6 = r3
        L14:
            if (r6 >= r4) goto L5a
            android.media.MediaFormat r7 = r5.e(r6)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            boolean r8 = r7.containsKey(r0)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r8 == 0) goto L57
            java.lang.String r8 = r7.getString(r0)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r8)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r8 == 0) goto L2b
            goto L57
        L2b:
            java.lang.String r8 = r7.getString(r0)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.String r9 = "mime: %s"
            java.lang.Object[] r10 = new java.lang.Object[]{r8}     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            com.tencent.mm.sdk.platformtools.m2.j(r1, r9, r10)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.String r9 = "video/"
            boolean r8 = r8.startsWith(r9)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r8 == 0) goto L57
            java.lang.String r0 = "frame-rate"
            int r0 = r7.getInteger(r0)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r12.f66755f = r0     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.String r4 = "fps: %s"
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r6[r3] = r0     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r6)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            goto L5a
        L57:
            int r6 = r6 + 1
            goto L14
        L5a:
            r5.g()
            goto L8a
        L5e:
            r11 = move-exception
            r4 = r5
            goto L8b
        L61:
            r0 = move-exception
            r4 = r5
            goto L67
        L64:
            r11 = move-exception
            goto L8b
        L66:
            r0 = move-exception
        L67:
            java.lang.String r5 = "find fps error"
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L64
            com.tencent.mm.sdk.platformtools.m2.n(r1, r0, r5, r6)     // Catch: java.lang.Throwable -> L64
            com.tencent.mm.plugin.sight.base.b r11 = com.tencent.mm.plugin.sight.base.e.c(r11, r2)     // Catch: java.lang.Throwable -> L64
            if (r11 == 0) goto L85
            int r11 = r11.f152634e     // Catch: java.lang.Throwable -> L64
            r12.f66755f = r11     // Catch: java.lang.Throwable -> L64
            java.lang.String r12 = "set fps from getMedia: %s"
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L64
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Throwable -> L64
            r0[r3] = r11     // Catch: java.lang.Throwable -> L64
            com.tencent.mm.sdk.platformtools.m2.j(r1, r12, r0)     // Catch: java.lang.Throwable -> L64
        L85:
            if (r4 == 0) goto L8a
            r4.g()
        L8a:
            return
        L8b:
            if (r4 == 0) goto L90
            r4.g()
        L90:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelvideoh265toh264.j.d(java.lang.String, com.tencent.mm.modelcontrol.VideoTransPara):void");
    }

    public static void e(int i16, long j16) {
        if (i16 < 0) {
            m2.j("MicroMsg.TransferUtil", "Local tranfer to H264 failed\uff1a%s", Integer.valueOf(i16));
        }
        m2.j("MicroMsg.TransferUtil", "Transfer Finish", null);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        m2.j("MicroMsg.TransferUtil", "totalTime\uff1a%d", Long.valueOf(jElapsedRealtime));
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey();
        iDKey.SetID(com.tencent.mm.plugin.appbrand.jsapi.nfc.m.CTRL_INDEX);
        iDKey.SetKey(ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR);
        iDKey.SetValue(jElapsedRealtime);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(com.tencent.mm.plugin.appbrand.jsapi.nfc.m.CTRL_INDEX);
        iDKey2.SetKey(254);
        iDKey2.SetValue(1L);
        arrayList.add(iDKey);
        arrayList.add(iDKey2);
        g0.INSTANCE.j(arrayList, false, false);
    }

    public static int f(String str) throws IOException {
        fo.d dVar = new fo.d();
        dVar.setDataSource(str);
        String strExtractMetadata = dVar.extractMetadata(9);
        try {
            dVar.release();
        } catch (IOException unused) {
        }
        if (strExtractMetadata == null) {
            return 0;
        }
        try {
            return Integer.valueOf(strExtractMetadata).intValue();
        } catch (Exception e16) {
            m2.e("MicroMsg.TransferUtil", "getDuration error %s", e16.getMessage());
            return 0;
        }
    }

    public static void g(String str, int[] iArr) throws Throwable {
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
            for (int i16 = 0; i16 < 3; i16++) {
                if (iO % 2 == 0 && iO2 % 2 == 0) {
                    if ((iO >= iO2 && (iO <= 640 || iO2 <= 480)) || (iO <= iO2 && (iO <= 480 || iO2 <= 640))) {
                        break;
                    }
                    iO /= 2;
                    iO2 /= 2;
                }
                try {
                    dVar.release();
                    return;
                } catch (IOException unused) {
                    return;
                }
            }
            iArr[0] = iO;
            iArr[1] = iO2;
            try {
                dVar.release();
            } catch (IOException unused2) {
            }
        } catch (Throwable th7) {
            th = th7;
            if (dVar != null) {
                try {
                    dVar.release();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    public static boolean h(String str) {
        m2.j("MicroMsg.TransferUtil", "Check video format\uff1ah265 or h264\uff1f", null);
        return s2.b(str);
    }

    public static void i(String str, VideoTransPara videoTransPara) {
        if (videoTransPara == null) {
            m2.e("MicroMsg.TransferUtil", "checkRemuxResult newPara == null", null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.TransferUtil", "checkRemuxResult path is empty, destPath:[%s]", str);
            return;
        }
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        PInt pInt3 = new PInt();
        PInt pInt4 = new PInt();
        PInt pInt5 = new PInt();
        com.tencent.mm.plugin.sight.base.e.e(str, pInt, pInt2, pInt3, pInt4, pInt5);
        float fK = x8.K(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("MMSightCheckSendVideoBitrateLimit"), 1.3f);
        int i16 = pInt5.value;
        int i17 = videoTransPara.f66756g;
        if (i16 < fK * i17) {
            m2.j("MicroMsg.TransferUtil", "checkRemuxResult success currentBitrate:[%d], maxBitrate:[%d]", Integer.valueOf(i16), Integer.valueOf(i17));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.s("MicroMsg.TransferUtil", "checkRemuxResult fail currentBitrate:[%d], maxBitrate:[%d]", Integer.valueOf(i16), Integer.valueOf(i17));
        String str2 = str + ".check_temp";
        w6.c(str, str2);
        w6.h(str);
        int iRemuxingVFS = SightVideoJNI.remuxingVFS(str2, str, videoTransPara.f66753d, videoTransPara.f66754e, videoTransPara.f66756g, videoTransPara.f66764r, 8, videoTransPara.f66763q, 25.0f, videoTransPara.f66755f, null, 0, false, 0, 51);
        g0.INSTANCE.B(986L, 119L, 1L);
        m2.j("MicroMsg.TransferUtil", "checkRemuxResult speedTime:[%s], remuxingVFS ret:[%d]", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(iRemuxingVFS));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:171:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00f1 A[Catch: Exception -> 0x02a3, LOOP:1: B:179:0x00f1->B:181:0x00f5, LOOP_START, PHI: r1
  0x00f1: PHI (r1v16 int) = (r1v15 int), (r1v17 int) binds: [B:177:0x00ec, B:181:0x00f5] A[DONT_GENERATE, DONT_INLINE], TryCatch #5 {Exception -> 0x02a3, blocks: (B:142:0x002c, B:144:0x0033, B:152:0x0061, B:161:0x0073, B:163:0x0092, B:164:0x00a7, B:166:0x00ad, B:168:0x00b1, B:170:0x00d7, B:172:0x00df, B:176:0x00e8, B:182:0x00f8, B:188:0x0106, B:190:0x010a, B:193:0x0110, B:194:0x0141, B:202:0x016c, B:185:0x00ff, B:187:0x0103, B:179:0x00f1, B:181:0x00f5, B:148:0x004c, B:150:0x005d), top: B:270:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00ff A[Catch: Exception -> 0x02a3, LOOP:0: B:185:0x00ff->B:187:0x0103, LOOP_START, PHI: r1
  0x00ff: PHI (r1v20 int) = (r1v19 int), (r1v21 int) binds: [B:183:0x00fc, B:187:0x0103] A[DONT_GENERATE, DONT_INLINE], TryCatch #5 {Exception -> 0x02a3, blocks: (B:142:0x002c, B:144:0x0033, B:152:0x0061, B:161:0x0073, B:163:0x0092, B:164:0x00a7, B:166:0x00ad, B:168:0x00b1, B:170:0x00d7, B:172:0x00df, B:176:0x00e8, B:182:0x00f8, B:188:0x0106, B:190:0x010a, B:193:0x0110, B:194:0x0141, B:202:0x016c, B:185:0x00ff, B:187:0x0103, B:179:0x00f1, B:181:0x00f5, B:148:0x004c, B:150:0x005d), top: B:270:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x010a A[Catch: Exception -> 0x02a3, TryCatch #5 {Exception -> 0x02a3, blocks: (B:142:0x002c, B:144:0x0033, B:152:0x0061, B:161:0x0073, B:163:0x0092, B:164:0x00a7, B:166:0x00ad, B:168:0x00b1, B:170:0x00d7, B:172:0x00df, B:176:0x00e8, B:182:0x00f8, B:188:0x0106, B:190:0x010a, B:193:0x0110, B:194:0x0141, B:202:0x016c, B:185:0x00ff, B:187:0x0103, B:179:0x00f1, B:181:0x00f5, B:148:0x004c, B:150:0x005d), top: B:270:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0110 A[Catch: Exception -> 0x02a3, TryCatch #5 {Exception -> 0x02a3, blocks: (B:142:0x002c, B:144:0x0033, B:152:0x0061, B:161:0x0073, B:163:0x0092, B:164:0x00a7, B:166:0x00ad, B:168:0x00b1, B:170:0x00d7, B:172:0x00df, B:176:0x00e8, B:182:0x00f8, B:188:0x0106, B:190:0x010a, B:193:0x0110, B:194:0x0141, B:202:0x016c, B:185:0x00ff, B:187:0x0103, B:179:0x00f1, B:181:0x00f5, B:148:0x004c, B:150:0x005d), top: B:270:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0141 A[Catch: Exception -> 0x02a3, TryCatch #5 {Exception -> 0x02a3, blocks: (B:142:0x002c, B:144:0x0033, B:152:0x0061, B:161:0x0073, B:163:0x0092, B:164:0x00a7, B:166:0x00ad, B:168:0x00b1, B:170:0x00d7, B:172:0x00df, B:176:0x00e8, B:182:0x00f8, B:188:0x0106, B:190:0x010a, B:193:0x0110, B:194:0x0141, B:202:0x016c, B:185:0x00ff, B:187:0x0103, B:179:0x00f1, B:181:0x00f5, B:148:0x004c, B:150:0x005d), top: B:270:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x025b A[Catch: all -> 0x022f, Exception -> 0x0286, TryCatch #4 {Exception -> 0x0286, blocks: (B:247:0x024a, B:249:0x025b, B:250:0x0273, B:244:0x0234), top: B:268:0x0234 }] */
    /* JADX WARN: Type inference failed for: r0v7, types: [om0.n] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int j(java.lang.String r49, java.lang.String r50, com.tencent.mm.modelcontrol.VideoTransPara r51, boolean r52) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelvideoh265toh264.j.j(java.lang.String, java.lang.String, com.tencent.mm.modelcontrol.VideoTransPara, boolean):int");
    }
}
