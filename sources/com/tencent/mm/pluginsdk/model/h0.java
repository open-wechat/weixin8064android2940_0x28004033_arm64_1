package com.tencent.mm.pluginsdk.model;

/* loaded from: classes6.dex */
public abstract class h0 {
    public static boolean a(int i16, int i17) {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_c2c_video_compress_type, 0);
        String lowerCase = vn.w0.m().toLowerCase();
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(iSa);
        objArr[1] = lowerCase;
        objArr[2] = iSa == 1 ? "mediaCodec" : "x264";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CTransferConfig", "transferType:%s model:%s select %s mode", objArr);
        if (iSa == 1) {
            return true;
        }
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_mediacodec_side_limit, 3000);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CTransferConfig", "rawWidth %d rawHeight:%d limit:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(iSa2));
        return Math.max(i17, i16) >= iSa2;
    }
}
