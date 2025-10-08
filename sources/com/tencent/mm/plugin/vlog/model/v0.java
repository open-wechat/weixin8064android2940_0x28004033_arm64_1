package com.tencent.mm.plugin.vlog.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.core.Database;

/* loaded from: classes6.dex */
public abstract class v0 {
    public static final boolean a() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_edit_enable_add_finder_audio, 0) == 1;
    }

    public static final boolean b() {
        return r4.H("FINDER_CONFIG_USER_KEY").getInt("FINDER_FOLLOW_PAT_ENTRANCE", 0) == 1 || ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_follow_pat_entrance, 0) == 1;
    }

    public static final boolean c() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return r4.H("FINDER_CONFIG_USER_KEY").getInt("USERINFO_FINDER_EDITOR_MAGIC_INT_SYNC", 0) == 1;
    }

    public static final boolean d() {
        r4.H("FINDER_CONFIG_USER_KEY").getInt("USERINFO_FINDER_EDITOR_VIDEO_TEMPLATE_INT_SYNC", 0);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean e() {
        /*
            Method dump skipped, instructions count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.model.v0.e():boolean");
    }

    public static final boolean f(boolean z16, long j16) {
        boolean z17 = false;
        if (b0.f165476a.a()) {
            return b0.f165493r == 1;
        }
        int i16 = r4.H("FINDER_CONFIG_USER_KEY").getInt("USERINFO_FINDER_HEVC_ENCODE_OPTION_INT_SYNC", -1);
        ei3.n nVar = ei3.n.f221646a;
        if (com.tencent.mm.sdk.platformtools.z.f182626k) {
            if (((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).Ca()) {
                boolean z18 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_enable_hevc_soft_encode, 0) == 1;
                boolean z19 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_enable_hevc_soft_encode_long_video, 0) == 1;
                long jBa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_enable_hevc_soft_encode_long_video_max_duration, Database.DictDefaultMatchValue);
                int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_enable_hevc_min_gpu_rating, -1);
                int iF = um0.n.f374270d.f();
                boolean z26 = !z16 ? z18 : z19 && j16 <= jBa;
                m2.j("MicroMsg.HevcEncodeChecker", "canEncodeHevcSoft, svr isEnable:" + z26 + ", cpuName:" + ei3.n.f221647b + ", longVideo:" + z16 + ", duration:" + j16 + ", enableShortSoft:" + z18 + ", enableLongSoft:" + z19 + ", longSoftDurationLimit:" + jBa + ", enableSoftMinGpuRating:" + iSa + ", gpuRating:" + iF, null);
                z17 = z26 && iF > 0 && iSa > 0 && iF >= iSa;
            } else {
                m2.j("MicroMsg.HevcEncodeChecker", "finderEnableHevcSoft: hevc not support", null);
            }
        }
        return i16 != -1 ? i16 == 1 : z17;
    }
}
