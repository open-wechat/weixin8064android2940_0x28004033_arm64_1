package com.tencent.mm.app;

import com.tencent.mars.Mars;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import tq4.lf;

/* loaded from: classes11.dex */
public class SupportProfile extends xn.d {
    @Override // xn.d
    public void a() {
        SupportProfile.class.getClassLoader();
        a4.a(new l6(this));
        com.tencent.mm.booter.z2 z2Var = new com.tencent.mm.booter.z2(com.tencent.mm.booter.s.b(this.f425453a.getBaseContext()));
        x8.m1(z2Var.a(".com.tencent.mm.debug.test.display_errcode"), false);
        boolean z16 = yy0.o1.f440449a;
        x8.m1(z2Var.a(".com.tencent.mm.debug.test.display_msgstate"), false);
        x8.m1(z2Var.a(".com.tencent.mm.debug.test.network.simulate_fault"), false);
        x8.m1(z2Var.a(".com.tencent.mm.debug.test.network.force_touch"), false);
        x8.m1(z2Var.a(".com.tencent.mm.debug.test.outputToSdCardlog"), false);
        x8.m1(z2Var.a(".com.tencent.mm.debug.test.crashIsExit"), false);
        x8.m1(z2Var.a(".com.tencent.mm.debug.test.album_show_info"), false);
        yy0.o1.f440449a = x8.m1(z2Var.a(".com.tencent.mm.debug.test.location_help"), false);
        x8.m1(z2Var.a(".com.tencent.mm.debug.test.force_soso"), false);
        yy0.o1.f440453c = x8.m1(z2Var.a(".com.tencent.mm.debug.test.simulatePostServerError"), false);
        yy0.o1.f440454d = x8.m1(z2Var.a(".com.tencent.mm.debug.test.simulateUploadServerError"), false);
        x8.m1(z2Var.a(".com.tencent.mm.debug.test.snsNotwirteThumb"), false);
        yy0.o1.f440456f = x8.m1(z2Var.a(".com.tencent.mm.debug.test.filterfpnp"), false);
        x8.m1(z2Var.a(".com.tencent.mm.debug.test.testForPull"), false);
        int iJ1 = x8.j1(z2Var.b(".com.tencent.mm.debug.test.cdnDownloadThread"), 0);
        yy0.o1.f440455e = iJ1;
        if (iJ1 != 4 && iJ1 > 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SetupSupportDebugger", "cdn thread num " + yy0.o1.f440455e, null);
        }
        x8.m1(z2Var.a(".com.tencent.mm.debug.test.logShowSnsItemXml"), false);
        x8.m1(z2Var.a(".com.tencent.mm.debug.forcex5webview"), false);
        String strC = z2Var.c(".com.tencent.mm.debug.jsapi.permission");
        if (strC == null) {
            strC = "";
        }
        yy0.o1.f440463m = strC;
        try {
            int iIntValue = Integer.decode(z2Var.c(".com.tencent.mm.debug.log.setversion")).intValue();
            lf.b(iIntValue);
            Integer.toHexString(iIntValue);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.j("SetupSupportDebugger", "no debugger was got", null);
        }
        try {
            String strC2 = z2Var.c(".com.tencent.mm.debug.log.setapilevel");
            if (!x8.K0(strC2)) {
                vn.q.f384892a = "android-" + strC2;
                vn.q.f384896e = "android-" + strC2;
                vn.q.f384897f = "" + strC2;
                v9.f182559a = strC2;
                int i16 = lf.f366620a;
            }
        } catch (Exception unused2) {
            com.tencent.mm.sdk.platformtools.m2.j("SetupSupportDebugger", "no debugger was got", null);
        }
        try {
            lf.f366625f = Integer.decode(z2Var.c(".com.tencent.mm.debug.log.setuin")).intValue();
        } catch (Exception unused3) {
            com.tencent.mm.sdk.platformtools.m2.j("SetupSupportDebugger", "no debugger was got", null);
        }
        try {
            z2Var.f60685a.f60652a = Integer.decode(z2Var.c(".com.tencent.mm.debug.log.setchannel")).intValue();
        } catch (Exception unused4) {
            com.tencent.mm.sdk.platformtools.m2.j("SetupSupportDebugger", "no debugger was got", null);
        }
        try {
            boolean zM1 = x8.m1(z2Var.a(".com.tencent.mm.debug.report.debugmodel"), false);
            boolean zM12 = x8.m1(z2Var.a(".com.tencent.mm.debug.report.kvstat"), false);
            x8.m1(z2Var.a(".com.tencent.mm.debug.report.clientpref"), false);
            x8.m1(z2Var.a(".com.tencent.mm.debug.report.useraction"), false);
            rl3.a.f346852a = zM1;
            rl3.a.f346853b = zM12;
        } catch (Exception unused5) {
            com.tencent.mm.sdk.platformtools.m2.j("SetupSupportDebugger", "no debugger was got", null);
        }
        Mars.loadDependentLibraries();
        MMActivity.initLanguage(this.f425453a.getBaseContext());
        ((t80.e) ((u80.e) bv4.n0.c(u80.e.class))).getClass();
        rs4.d1 d1Var = rs4.c1.f349250a;
    }
}
