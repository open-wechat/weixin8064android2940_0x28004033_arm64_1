package com.tencent.mm.app;

import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import tq4.lf;

/* loaded from: classes11.dex */
public class ExDeviceProfile extends xn.d {

    /* renamed from: b, reason: collision with root package name */
    public static final String f50571b = com.tencent.mm.sdk.platformtools.a3.f181961b + ":exdevice";

    @Override // xn.d
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExDeviceProfile", "exdevice profile oncreate", null);
        com.tencent.mm.booter.x2 x2Var = new com.tencent.mm.booter.x2(com.tencent.mm.booter.s.b(this.f425453a.getBaseContext()));
        x8.m1(x2Var.a(".com.tencent.mm.debug.test.display_errcode"), false);
        boolean z16 = yy0.o1.f440449a;
        x8.m1(x2Var.a(".com.tencent.mm.debug.test.display_msgstate"), false);
        x8.m1(x2Var.a(".com.tencent.mm.debug.test.network.simulate_fault"), false);
        x8.m1(x2Var.a(".com.tencent.mm.debug.test.network.force_touch"), false);
        x8.m1(x2Var.a(".com.tencent.mm.debug.test.outputToSdCardlog"), false);
        x8.m1(x2Var.a(".com.tencent.mm.debug.test.crashIsExit"), false);
        x8.m1(x2Var.a(".com.tencent.mm.debug.test.album_show_info"), false);
        yy0.o1.f440449a = x8.m1(x2Var.a(".com.tencent.mm.debug.test.location_help"), false);
        x8.m1(x2Var.a(".com.tencent.mm.debug.test.force_soso"), false);
        yy0.o1.f440453c = x8.m1(x2Var.a(".com.tencent.mm.debug.test.simulatePostServerError"), false);
        yy0.o1.f440454d = x8.m1(x2Var.a(".com.tencent.mm.debug.test.simulateUploadServerError"), false);
        x8.m1(x2Var.a(".com.tencent.mm.debug.test.snsNotwirteThumb"), false);
        yy0.o1.f440456f = x8.m1(x2Var.a(".com.tencent.mm.debug.test.filterfpnp"), false);
        x8.m1(x2Var.a(".com.tencent.mm.debug.test.testForPull"), false);
        int iJ1 = x8.j1(x2Var.b(".com.tencent.mm.debug.test.cdnDownloadThread"), 0);
        yy0.o1.f440455e = iJ1;
        if (iJ1 != 4 && iJ1 > 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdDebugger", "cdn thread num " + yy0.o1.f440455e, null);
        }
        x8.m1(x2Var.a(".com.tencent.mm.debug.test.logShowSnsItemXml"), false);
        try {
            int iIntValue = Integer.decode(x2Var.c(".com.tencent.mm.debug.log.setversion")).intValue();
            lf.b(iIntValue);
            Integer.toHexString(iIntValue);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdDebugger", "no debugger was got", null);
        }
        try {
            String strC = x2Var.c(".com.tencent.mm.debug.log.setapilevel");
            if (!x8.K0(strC)) {
                vn.q.f384892a = "android-" + strC;
                vn.q.f384896e = "android-" + strC;
                vn.q.f384897f = "" + strC;
                v9.f182559a = strC;
                int i16 = lf.f366620a;
            }
        } catch (Exception unused2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdDebugger", "no debugger was got", null);
        }
        try {
            lf.f366625f = Integer.decode(x2Var.c(".com.tencent.mm.debug.log.setuin")).intValue();
        } catch (Exception unused3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdDebugger", "no debugger was got", null);
        }
        try {
            boolean zM1 = x8.m1(x2Var.a(".com.tencent.mm.debug.report.debugmodel"), false);
            boolean zM12 = x8.m1(x2Var.a(".com.tencent.mm.debug.report.kvstat"), false);
            x8.m1(x2Var.a(".com.tencent.mm.debug.report.clientpref"), false);
            x8.m1(x2Var.a(".com.tencent.mm.debug.report.useraction"), false);
            rl3.a.f346852a = zM1;
            rl3.a.f346853b = zM12;
        } catch (Exception unused4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdDebugger", "no debugger was got", null);
        }
        String strC2 = x2Var.c(".com.tencent.mm.debug.jsapi.permission");
        if (strC2 == null) {
            strC2 = "";
        }
        yy0.o1.f440463m = strC2;
        String strC3 = x2Var.c(".com.tencent.mm.debug.generalcontrol.permission");
        yy0.o1.f440464n = strC3 != null ? strC3 : "";
        yy0.o1.f440465o = x8.m1(x2Var.a(".com.tencent.mm.debug.skiploadurlcheck"), false);
    }

    public String toString() {
        return f50571b;
    }
}
