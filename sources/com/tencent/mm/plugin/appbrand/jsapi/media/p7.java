package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.modelvideo.APIVideoTransPara;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.repairer.config.webview.RepairerConfigMPKeepUserCommentInExifInfo;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.tavkit.component.TAVPlayer;

/* loaded from: classes10.dex */
public abstract class p7 {

    /* renamed from: a */
    public static final int f77147a = com.tencent.mm.plugin.sight.base.d.f152656c;

    public static int a(String str) {
        int iShouldRemuxingVFS;
        com.tencent.mm.plugin.appbrand.app.m7.a();
        boolean zA = ez0.c.a(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxHelper", "checkRemux, isMp4 = %b", Boolean.valueOf(zA));
        if (zA) {
            iShouldRemuxingVFS = ((ISightJNIService) bv4.n0.c(ISightJNIService.class)).shouldRemuxingVFS(str, com.tencent.mm.plugin.appbrand.jsapi.appdownload.q1.CTRL_INDEX, 500, 26214400, 1200000.0d, 1000000);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxHelper", "checkRemux, ret = %d", Integer.valueOf(iShouldRemuxingVFS));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxHelper", "fileLength = %d", Integer.valueOf((int) com.tencent.mm.vfs.w6.l(str)));
            iShouldRemuxingVFS = 1;
        }
        switch (iShouldRemuxingVFS) {
            case -6:
            case -5:
            case -4:
            case -3:
            case -2:
            case -1:
                return -50002;
            case 0:
                return -50006;
            case 1:
                return 2;
            case 2:
            case 3:
            case 4:
            case 5:
                return 1;
            default:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemuxHelper", "unknown check type", null);
                return -50001;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0031, code lost:
    
        r3 = r5.getInteger("frame-rate");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static float b(java.lang.String r8) {
        /*
            java.lang.String r0 = "frame-rate"
            java.lang.String r1 = "MicroMsg.RemuxHelper"
            fo.c r2 = new fo.c
            r2.<init>()
            r3 = 0
            r2.k(r8)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            int r8 = r2.d()     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            r4 = r3
        L12:
            if (r4 >= r8) goto L36
            android.media.MediaFormat r5 = r2.e(r4)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            java.lang.String r6 = "mime"
            java.lang.String r6 = r5.getString(r6)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            java.lang.String r7 = "video/"
            boolean r6 = r6.startsWith(r7)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            if (r6 == 0) goto L33
            boolean r6 = r5.containsKey(r0)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            if (r6 == 0) goto L33
            int r8 = r5.getInteger(r0)     // Catch: java.lang.Throwable -> L3a java.io.IOException -> L3c
            r3 = r8
            goto L36
        L33:
            int r4 = r4 + 1
            goto L12
        L36:
            r2.g()
            goto L45
        L3a:
            r8 = move-exception
            goto L57
        L3c:
            r8 = move-exception
            java.lang.String r0 = ""
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L3a
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r0, r4)     // Catch: java.lang.Throwable -> L3a
            goto L36
        L45:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r0 = "getVideoFrameRate fps: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r8)
            float r8 = (float) r3
            r0 = 1065353216(0x3f800000, float:1.0)
            float r8 = r8 * r0
            return r8
        L57:
            r2.g()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.media.p7.b(java.lang.String):float");
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00b3: MOVE (r13 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:47:0x00b3 */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.appbrand.jsapi.media.o7 c(java.lang.String r17) throws java.lang.Throwable {
        /*
            r0 = r17
            java.lang.String r12 = "MicroMsg.RemuxHelper"
            r13 = 0
            fo.d r14 = new fo.d     // Catch: java.lang.Throwable -> Lb5 java.lang.Exception -> Lb7
            r14.<init>()     // Catch: java.lang.Throwable -> Lb5 java.lang.Exception -> Lb7
            r14.setDataSource(r0)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r1 = 24
            java.lang.String r1 = r14.extractMetadata(r1)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r2 = 0
            int r3 = com.tencent.mm.sdk.platformtools.x8.O(r1, r2)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r1 = 12
            java.lang.String r4 = r14.extractMetadata(r1)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r1 = 9
            java.lang.String r5 = r14.extractMetadata(r1)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            int r5 = com.tencent.mm.sdk.platformtools.x8.O(r5, r2)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            long r6 = com.tencent.mm.vfs.w6.l(r17)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r8 = 18
            java.lang.String r8 = r14.extractMetadata(r8)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            int r8 = com.tencent.mm.sdk.platformtools.x8.O(r8, r2)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r9 = 19
            java.lang.String r9 = r14.extractMetadata(r9)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            int r9 = com.tencent.mm.sdk.platformtools.x8.O(r9, r2)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r10 = 20
            java.lang.String r10 = r14.extractMetadata(r10)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            int r10 = com.tencent.mm.sdk.platformtools.x8.O(r10, r2)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r11 = 25
            java.lang.String r11 = r14.extractMetadata(r11)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r15 = 0
            float r11 = com.tencent.mm.sdk.platformtools.x8.K(r11, r15)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            int r15 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r15 != 0) goto L62
            java.lang.String r11 = "fps is 0"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r11, r13)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            float r11 = b(r17)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
        L62:
            java.lang.String r15 = "filepath: %s, rotation: %d, type: %s, duration: %d, size %d, width: %d, height: %d, bitrate: %d, fps: %f"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r1[r2] = r0     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r16 = 1
            r1[r16] = r2     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r2 = 2
            r1[r2] = r4     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r16 = 3
            r1[r16] = r2     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            java.lang.Long r2 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r16 = 4
            r1[r16] = r2     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r16 = 5
            r1[r16] = r2     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r16 = 6
            r1[r16] = r2     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r16 = 7
            r1[r16] = r2     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            java.lang.Float r2 = java.lang.Float.valueOf(r11)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r16 = 8
            r1[r16] = r2     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            com.tencent.mm.sdk.platformtools.m2.j(r12, r15, r1)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            com.tencent.mm.plugin.appbrand.jsapi.media.o7 r15 = new com.tencent.mm.plugin.appbrand.jsapi.media.o7     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r1 = r15
            r2 = r17
            r1.<init>(r2, r3, r4, r5, r6, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Lb2 java.lang.Exception -> Lb8
            r14.release()     // Catch: java.io.IOException -> Lb1
        Lb1:
            return r15
        Lb2:
            r0 = move-exception
            r13 = r14
            goto Lc3
        Lb5:
            r0 = move-exception
            goto Lc3
        Lb7:
            r14 = r13
        Lb8:
            java.lang.String r0 = "getVideoInfo error"
            com.tencent.mm.sdk.platformtools.m2.s(r12, r0, r13)     // Catch: java.lang.Throwable -> Lb2
            if (r14 == 0) goto Lc2
            r14.release()     // Catch: java.io.IOException -> Lc2
        Lc2:
            return r13
        Lc3:
            if (r13 == 0) goto Lc8
            r13.release()     // Catch: java.io.IOException -> Lc8
        Lc8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.media.p7.c(java.lang.String):com.tencent.mm.plugin.appbrand.jsapi.media.o7");
    }

    public static String d(n7 n7Var) throws Throwable {
        if (n7Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemuxHelper", "remuxIfNeed, compress request is null", null);
            return null;
        }
        String str = n7Var.f77106a;
        if (a(str) != -50006) {
            s0.a(15);
            return str;
        }
        int i16 = n7Var.f77107b;
        Integer numValueOf = Integer.valueOf(i16);
        int i17 = n7Var.f77108c;
        Integer numValueOf2 = Integer.valueOf(i17);
        int i18 = n7Var.f77109d;
        Integer numValueOf3 = Integer.valueOf(i18);
        int i19 = n7Var.f77110e;
        Integer numValueOf4 = Integer.valueOf(i19);
        int i26 = n7Var.f77111f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxHelper", "compress info: filePath: %s, suggestWidth: %d, suggestHeight: %d, outputWidth: %d, outputHeight: %d, remuxBitRate %d", str, numValueOf, numValueOf2, numValueOf3, numValueOf4, Integer.valueOf(i26));
        if (i18 == 0 || i19 == 0) {
            if (i16 <= 0) {
                i16 = TAVExporter.VIDEO_EXPORT_WIDTH;
            }
            if (i17 <= 0) {
                i17 = TAVPlayer.VIDEO_PLAYER_WIDTH;
            }
            o7 o7VarC = c(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxHelper", "sourceWidth: %d, sourceHeight: %d", Integer.valueOf(o7VarC == null ? 0 : o7VarC.f77135e), Integer.valueOf(o7VarC == null ? 0 : o7VarC.f77136f));
            int[] iArr = new int[2];
            ((gb0.t0) ((hb0.h0) bv4.n0.c(hb0.h0.class))).getClass();
            com.tencent.mm.pluginsdk.model.q2.b(str, iArr, i16, i17);
            i18 = iArr[0];
            i19 = iArr[1];
        } else {
            if (i18 % 2 != 0) {
                i18++;
            }
            if (i19 % 2 != 0) {
                i19++;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxHelper", "outputWidth: %d, outputHeight: %d", Integer.valueOf(i18), Integer.valueOf(i19));
        if (i26 <= 0) {
            i26 = com.tencent.mm.plugin.sight.base.d.f152656c;
        }
        float f16 = n7Var.f77112g;
        if (f16 <= 0.0f) {
            f16 = com.tencent.mm.plugin.sight.base.d.f152657d;
        }
        if (!com.tencent.mm.vfs.w6.k(vj0.b.L())) {
            com.tencent.mm.vfs.w6.v(vj0.b.L());
        }
        String str2 = vj0.b.L() + "microMsg." + System.currentTimeMillis() + ".mp4";
        s0.a(0);
        APIVideoTransPara aPIVideoTransPara = new APIVideoTransPara();
        aPIVideoTransPara.D = 0;
        aPIVideoTransPara.E = 51;
        aPIVideoTransPara.f67501d = i18;
        aPIVideoTransPara.f67502e = i19;
        aPIVideoTransPara.f67503f = Math.round(f16);
        aPIVideoTransPara.f67504g = i26;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxHelper", "hard remux mode.", null);
        s0.a(1);
        int iAa = ((gb0.v0) ((dp4.n) bv4.n0.c(dp4.n.class))).aa(str, str2, aPIVideoTransPara, false);
        if (iAa <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemuxHelper", "remux failed, ret: %d, try soft remux mode", Integer.valueOf(iAa));
            s0.a(12);
            iAa = ((gb0.v0) ((dp4.n) bv4.n0.c(dp4.n.class))).aa(str, str2, aPIVideoTransPara, true);
        } else {
            s0.a(10);
        }
        if (iAa < 0) {
            s0.a(13);
        } else if (iAa > 0 && qy1.d.g().c(new RepairerConfigMPKeepUserCommentInExifInfo()) == 1) {
            ((d80.v1) ((e80.u0) bv4.n0.c(e80.u0.class))).getClass();
            SightVideoJNI.checkAIGCMetaData(str, str2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxHelper", "remuxIfNeed [%s] to [%s], result %d, resolution:[%d, %d]", str, str2, Integer.valueOf(iAa), Integer.valueOf(i18), Integer.valueOf(i19));
        return str2;
    }

    public static String e(String str) {
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemuxHelper", "remuxIfNeed, filePath is null", null);
            return null;
        }
        com.tencent.mm.plugin.appbrand.app.m7.a();
        return d(new n7(str, TAVExporter.VIDEO_EXPORT_WIDTH, TAVPlayer.VIDEO_PLAYER_WIDTH, 0, 0, com.tencent.mm.plugin.sight.base.d.f152656c, com.tencent.mm.plugin.sight.base.d.f152657d));
    }
}
