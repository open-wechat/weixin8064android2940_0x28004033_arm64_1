package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public final class r2 {

    /* renamed from: a, reason: collision with root package name */
    public static final r2 f179142a = new r2();

    public final boolean a() {
        boolean z16 = false;
        if (!com.tencent.mm.sdk.platformtools.z.f182626k) {
            return false;
        }
        if (!((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).Ca()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoHevcChecker", "importVideoEnableHevc: hevc not support", null);
            return false;
        }
        int i16 = v55.c1.f378898a.i(v55.y.RepairerConfig_Media_ImportVideoRemuxHevc_Int, 0);
        boolean z17 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_import_video_enable_hevc_soft, 0) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoHevcChecker", "importVideoEnableHevc software encode enable:" + z17, null);
        int i17 = r4.H("mmkv_gpu_info").getInt("gpu_info_rating", -1);
        if (z17) {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_import_video_enable_hevc_soft_gpu_rating_limit, -1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoHevcChecker", "importVideoEnableHevc software encode gpu rating limit:" + iSa + ", gpuRating:" + i17, null);
            if (iSa > 0 && i17 >= iSa) {
                z16 = true;
            }
        } else {
            z16 = z17;
        }
        boolean z18 = i16 != 1 ? z16 : true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImportVideoHevcChecker", "importVideoEnableHevc software encode enable:" + z18 + ", repairerConfig:" + i16 + ", gpuRating:" + i17, null);
        return z18;
    }
}
