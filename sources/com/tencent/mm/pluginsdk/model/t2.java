package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes10.dex */
public final class t2 {

    /* renamed from: a */
    public static final t2 f179155a = new t2();

    public static final int b(String inputPath, String outputPath, VideoTransPara videoParam, boolean z16, long j16, mu0.m mVar, String str) {
        kotlin.jvm.internal.o.g(inputPath, "inputPath");
        kotlin.jvm.internal.o.g(outputPath, "outputPath");
        kotlin.jvm.internal.o.g(videoParam, "videoParam");
        return d(inputPath, outputPath, videoParam, z16, false, j16, mVar, str);
    }

    public static final int c(String inputPath, String outputPath, VideoTransPara videoParam, boolean z16, mu0.m mVar) {
        kotlin.jvm.internal.o.g(inputPath, "inputPath");
        kotlin.jvm.internal.o.g(outputPath, "outputPath");
        kotlin.jvm.internal.o.g(videoParam, "videoParam");
        return b(inputPath, outputPath, videoParam, z16, 0L, mVar, null);
    }

    public static final int d(String inputPath, String outputPath, VideoTransPara videoParam, boolean z16, boolean z17, long j16, mu0.m mVar, String str) {
        float f16;
        com.tencent.mm.plugin.sight.base.b bVarC;
        kotlin.jvm.internal.o.g(inputPath, "inputPath");
        kotlin.jvm.internal.o.g(outputPath, "outputPath");
        kotlin.jvm.internal.o.g(videoParam, "videoParam");
        if (((aw0.f) ((oh5.n) aw0.e.f9731a).getValue()) == null) {
            throw new IllegalStateException("transcoder creator is null");
        }
        bb4.f fVar = new bb4.f();
        fVar.f14094b = mVar;
        int mp4RotateVFS = SightVideoJNI.getMp4RotateVFS(inputPath);
        VideoTransPara videoTransPara = new VideoTransPara(videoParam);
        int i16 = (mp4RotateVFS == 0 || mp4RotateVFS == 180) ? videoTransPara.f66753d : videoTransPara.f66754e;
        int i17 = (mp4RotateVFS == 0 || mp4RotateVFS == 180) ? videoTransPara.f66754e : videoTransPara.f66753d;
        videoTransPara.f66753d = i16;
        videoTransPara.f66754e = i17;
        aw0.c cVar = new aw0.c(videoTransPara);
        cVar.f9699f = false;
        if (videoTransPara.A == 1) {
            cVar.f9697d = true;
            cVar.f9698e = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoTransfer", "outputHevc, force soft encode", null);
        }
        com.tencent.mm.plugin.sight.base.b bVarC2 = com.tencent.mm.plugin.sight.base.e.c(inputPath, true);
        if (cVar.f9697d) {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_c2c_hevc_soft_encode_duration_limit, CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
            int i18 = bVarC2 != null ? bVarC2.f152630a : 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoTransfer", "c2c export hevc, soft encode duration limit:" + iSa + ", videoDuration:" + i18, null);
            if (1 <= iSa && iSa < i18) {
                cVar.f9697d = false;
                cVar.f9698e = false;
            } else {
                cVar.f9698e = true;
            }
        } else {
            boolean z18 = !f179155a.a();
            cVar.f9698e = z18;
            if (!z18) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoTransfer", "report avc hard encode", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(106L, 52L, 1L, false);
            }
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoTransfer", "forceSoftEncode", null);
            cVar.f9698e = true;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoTransfer", "forceSoftDecode", null);
            cVar.f9704k = true;
        }
        cVar.f9701h = videoTransPara.H;
        cVar.f9702i = videoTransPara.I;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_vc_video_parallel_mux_enable_c2c, false);
        if ((bVarC2 != null ? bVarC2.f152630a : 0) > 20000 && zNa && com.tencent.mm.sdk.platformtools.z.f182626k) {
            aw0.v1 v1Var = cVar.f9700g;
            v1Var.f10021a = true;
            v1Var.f10022b = 2;
        }
        boolean z19 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_enable_c2c_soft_encode_vcodec2_faster_preset, 1) == 1;
        v55.c1 c1Var = v55.c1.f378898a;
        int i19 = c1Var.i(v55.y.RepairerConfig_Media_ImportVideoHEVC_ABR_Int, 0);
        float fMa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(iw1.c0.clicfg_c2c_soft_vcodec2_faster_preset_bitrate_ratio, 1.3f);
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_enable_c2c_soft_encode_vcodec2_crf_preset, 14);
        float f17 = c1Var.f(v55.y.RepairerConfig_Media_ImportVideoBRRatio_Float, 0.0f);
        int i26 = c1Var.i(v55.y.RepairerConfig_Media_ImportVideoHEVC_CRF_Int, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoTransfer", "enableFastPreset:" + z19 + ", fastPresetBitrateRatio:" + fMa + ", repairerVideoBRRatio:" + f17 + " constQualityMode:" + iSa2 + " repairerHEVCCRFMode:" + i26, null);
        if ((z19 || i19 > 0) && cVar.f9697d && cVar.f9698e) {
            cVar.f9703j = new aw0.b2(16, 0.0f, 0, 0, 14, null);
            if (i19 > 0) {
                f16 = 0.0f;
                cVar.f9703j = new aw0.b2(i19, 0.0f, 0, 0, 14, null);
            } else {
                f16 = 0.0f;
            }
            cVar.f9694a.f66756g = (int) (videoParam.f66756g * fMa);
        } else {
            f16 = 0.0f;
        }
        if ((iSa2 > 0 || i26 > 0) && cVar.f9697d && cVar.f9698e) {
            float f18 = videoTransPara.M;
            int i27 = videoTransPara.N;
            cVar.f9703j = new aw0.b2(iSa2, f18, i27, 0, 8, null);
            if (i26 > 0) {
                cVar.f9703j = new aw0.b2(i26, f18, i27, 0, 8, null);
            }
        }
        if (videoTransPara.G == 9 && cVar.f9697d && cVar.f9698e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoTransfer", "compress stocking video, use hevc preset " + videoTransPara.P, null);
            int i28 = videoTransPara.P;
            if (i28 == 5) {
                cVar.f9703j = new aw0.b2(i28, 0.0f, 0, 0, 14, null);
            } else if (i28 == 12) {
                float f19 = videoTransPara.M;
                int i29 = videoTransPara.N;
                cVar.f9703j = new aw0.b2(i28, f19, i29, 0, 8, null);
                if (i26 > 0) {
                    cVar.f9703j = new aw0.b2(i26, f19, i29, 0, 8, null);
                }
            }
        }
        if (f17 > f16 && cVar.f9697d && cVar.f9698e) {
            cVar.f9694a.f66756g = (int) (videoParam.f66756g * f17);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoTransfer", "transferVideo softEncode:" + cVar.f9698e + " outputHevc:" + cVar.f9697d + " parallelParam :" + cVar.f9700g + " videoParam.videoBitrate:" + cVar.f9694a.f66756g, null);
        Object obj = new Object();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        fs4.d0.f233201a.e(str, cVar.f9697d ? 2 : 1, cVar.f9698e ? 1 : 2);
        boolean zB = fVar.b(inputPath, outputPath, cVar, new s2(c0Var, str, obj));
        c0Var.f292771d = zB;
        if (!zB) {
            return -1;
        }
        synchronized (obj) {
            try {
                obj.wait(j16);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ImportVideoTransfer", e16, "", new Object[0]);
            }
        }
        int i36 = (!c0Var.f292771d || (bVarC = com.tencent.mm.plugin.sight.base.e.c(outputPath, true)) == null) ? -1 : bVarC.f152630a;
        if (i36 > 0) {
            return x8.W1(i36);
        }
        return -1;
    }

    public final boolean a() {
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_c2c_remuxing_avc_use_hard_encode, 0) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoTransfer", "expt enableAvcHard:%s", Boolean.valueOf(z16));
        int i16 = v55.c1.f378898a.i(v55.y.RepairerConfig_Media_AvcEncodeHard_Int, 0);
        if (i16 == 0) {
            return z16;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoTransfer", "debug repairerConfig:" + i16, null);
        return i16 == 1;
    }
}
