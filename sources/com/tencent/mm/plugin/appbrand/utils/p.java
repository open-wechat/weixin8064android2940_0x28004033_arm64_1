package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes6.dex */
public abstract class p {
    public static int a() {
        if (bv4.n0.c(iw1.e0.class) == null) {
            return 2500;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_xweb_video_loadcontrol_bufferforplaybackms, 2500);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SameLayer.AppBrandAVABTests", "getXWebVideoBufferForPlaybackMS, expt is %s", Integer.valueOf(iSa));
        return iSa;
    }

    public static int b() {
        if (bv4.n0.c(iw1.e0.class) == null) {
            return 30000;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_xweb_video_loadcontrol_maxbufferms, 30000);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SameLayer.AppBrandAVABTests", "getXWebVideoMaxBufferMS, expt is %s", Integer.valueOf(iSa));
        return iSa;
    }

    public static int c() {
        if (bv4.n0.c(iw1.e0.class) == null) {
            return 15000;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_xweb_video_loadcontrol_minbufferms, 15000);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SameLayer.AppBrandAVABTests", "getXWebVideoMinBufferDuration, expt is %s", Integer.valueOf(iSa));
        return iSa;
    }

    public static int d() {
        int iN = com.tencent.mm.sdk.platformtools.r4.H("xweb_abtest_command").n("xweb_video_player_command_value", -1);
        if (-1 != iN) {
            return iN;
        }
        oh5.g gVar = aa1.b.f2002a;
        boolean zNa = true;
        if (((Boolean) ((oh5.n) aa1.b.f2002a).getValue()).booleanValue()) {
            iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
            boolean zNa2 = e0Var != null ? ((oy1.e) e0Var).Na(iw1.d0.clicfg_android_wxa_video_sys_in_3g, true) : true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SameLayer.AppBrandAVABTests", "useSysPlayerIn3GUserSpace, " + zNa2, null);
            if (zNa2) {
                return 3;
            }
        }
        iw1.e0 e0Var2 = (iw1.e0) bv4.n0.c(iw1.e0.class);
        if (e0Var2 != null) {
            zNa = ((oy1.e) e0Var2).Na(iw1.d0.clicfg_android_xweb_video_tp, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SameLayer.AppBrandAVABTests", "useThumbPlayer, expt is " + zNa, null);
        }
        return zNa ? 5 : 4;
    }

    public static boolean e() {
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        boolean z16 = false;
        if (e0Var != null) {
            if (((oy1.e) e0Var).sa(iw1.c0.clicfg_appbrand_wxeb_video_support_switch_thumbplayer_for_ua, 0) == 1) {
                z16 = true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SameLayer.AppBrandAVABTests", "supportThumbPlayerSwitchUA, " + z16, null);
        return z16;
    }
}
