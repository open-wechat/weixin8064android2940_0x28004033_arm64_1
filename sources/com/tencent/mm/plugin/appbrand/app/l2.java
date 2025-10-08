package com.tencent.mm.plugin.appbrand.app;

@cv4.b
/* loaded from: classes.dex */
public class l2 extends bv4.w implements o71.n0 {
    @Override // o71.n0
    public int Xf() {
        boolean z16;
        int i16 = 0;
        if (vs4.c.a()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        int iSa = z16 ? 2 : 0;
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        if (e0Var != null) {
            iSa = ((oy1.e) e0Var).sa(iw1.d0.clicfg_android_wxa_video_fix_notify_error, iSa);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SameLayer.AppBrandAVABTests", "notifyErrorWorkaroundChannel, expt is " + iSa, null);
        }
        Boolean boolValueOf = com.tencent.mm.sdk.platformtools.r4.H("xweb_abtest_command").contains("video_fix_notify_error_command_value") ? Boolean.valueOf(com.tencent.mm.sdk.platformtools.r4.H("xweb_abtest_command").getBoolean("video_fix_notify_error_command_value", false)) : null;
        if (boolValueOf == null) {
            i16 = iSa;
        } else if (boolValueOf.booleanValue()) {
            i16 = 2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SameLayer.AppBrandAVABTests", "notifyErrorWorkaroundChannel: " + i16, null);
        return i16;
    }
}
