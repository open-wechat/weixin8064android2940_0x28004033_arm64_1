package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public abstract class q3 {
    public static int a() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_enable_c2c_100_video, true);
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_c2c_max_video_size, 100);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoUploadConfig", "getBigVideoSize  enable:%s configMB:%s", Boolean.valueOf(zNa), Integer.valueOf(iSa));
        if (zNa) {
            return iSa * 1024 * 1024;
        }
        return 26214400;
    }

    public static boolean b(String str) {
        long jL = w6.l(str);
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_enable_c2c_100_video, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoUploadConfig", "C2C send big file:%s size:%s enable:%s", str, Long.valueOf(jL), Boolean.valueOf(zNa));
        return jL >= 25165824 && zNa;
    }

    public static boolean c(String str) {
        long jL = w6.l(str);
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_enable_sns_100_video, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoUploadConfig", "SNS send big file:%s size:%s enable:%s", str, Long.valueOf(jL), Boolean.valueOf(zNa));
        return jL >= 25165824 && zNa;
    }
}
