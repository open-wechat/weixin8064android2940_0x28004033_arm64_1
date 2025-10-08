package com.tencent.mm.app;

import com.tencent.mars.Mars;
import com.tencent.mars.Mars2;
import com.tencent.mars.app.AppManager;
import com.tencent.mars.mm.AppManagerCallback;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tinker.entry.ApplicationLike;
import tq4.lf;

/* loaded from: classes11.dex */
public final class ToolsProfile extends xn.d {

    /* renamed from: c, reason: collision with root package name */
    public static final String f50637c = z.f51272c;

    /* renamed from: b, reason: collision with root package name */
    public int f50638b = 0;

    @Override // xn.d
    public void a() {
        ApplicationLike applicationLike;
        System.currentTimeMillis();
        ToolsProfile.class.getClassLoader();
        a4.a(new s6(this));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProfileTest", f50637c, null);
        com.tencent.mm.booter.a3 a3Var = new com.tencent.mm.booter.a3(com.tencent.mm.booter.s.b(this.f425453a.getBaseContext()));
        x8.m1(a3Var.a(".com.tencent.mm.debug.test.display_errcode"), false);
        boolean z16 = yy0.o1.f440449a;
        x8.m1(a3Var.a(".com.tencent.mm.debug.test.display_msgstate"), false);
        x8.m1(a3Var.a(".com.tencent.mm.debug.test.network.simulate_fault"), false);
        x8.m1(a3Var.a(".com.tencent.mm.debug.test.network.force_touch"), false);
        x8.m1(a3Var.a(".com.tencent.mm.debug.test.outputToSdCardlog"), false);
        x8.m1(a3Var.a(".com.tencent.mm.debug.test.crashIsExit"), false);
        x8.m1(a3Var.a(".com.tencent.mm.debug.test.album_show_info"), false);
        yy0.o1.f440449a = x8.m1(a3Var.a(".com.tencent.mm.debug.test.location_help"), false);
        x8.m1(a3Var.a(".com.tencent.mm.debug.test.force_soso"), false);
        yy0.o1.f440453c = x8.m1(a3Var.a(".com.tencent.mm.debug.test.simulatePostServerError"), false);
        yy0.o1.f440454d = x8.m1(a3Var.a(".com.tencent.mm.debug.test.simulateUploadServerError"), false);
        x8.m1(a3Var.a(".com.tencent.mm.debug.test.snsNotwirteThumb"), false);
        yy0.o1.f440456f = x8.m1(a3Var.a(".com.tencent.mm.debug.test.filterfpnp"), false);
        x8.m1(a3Var.a(".com.tencent.mm.debug.test.testForPull"), false);
        int iJ1 = x8.j1(a3Var.b(".com.tencent.mm.debug.test.cdnDownloadThread"), 0);
        yy0.o1.f440455e = iJ1;
        if (iJ1 != 4 && iJ1 > 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ToolDebugger", "cdn thread num " + yy0.o1.f440455e, null);
        }
        x8.m1(a3Var.a(".com.tencent.mm.debug.test.logShowSnsItemXml"), false);
        try {
            int iIntValue = Integer.decode(a3Var.c(".com.tencent.mm.debug.log.setversion")).intValue();
            lf.b(iIntValue);
            Integer.toHexString(iIntValue);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolDebugger", "no debugger was got", null);
        }
        try {
            String strC = a3Var.c(".com.tencent.mm.debug.log.setapilevel");
            if (!x8.K0(strC)) {
                vn.q.f384892a = "android-" + strC;
                vn.q.f384896e = "android-" + strC;
                vn.q.f384897f = "" + strC;
                v9.f182559a = strC;
                int i16 = lf.f366620a;
            }
        } catch (Exception unused2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolDebugger", "no debugger was got", null);
        }
        try {
            lf.f366625f = Integer.decode(a3Var.c(".com.tencent.mm.debug.log.setuin")).intValue();
        } catch (Exception unused3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolDebugger", "no debugger was got", null);
        }
        try {
            a3Var.f60685a.f60652a = Integer.decode(a3Var.c(".com.tencent.mm.debug.log.setchannel")).intValue();
        } catch (Exception unused4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolDebugger", "no debugger was got", null);
        }
        try {
            boolean zM1 = x8.m1(a3Var.a(".com.tencent.mm.debug.report.debugmodel"), false);
            boolean zM12 = x8.m1(a3Var.a(".com.tencent.mm.debug.report.kvstat"), false);
            x8.m1(a3Var.a(".com.tencent.mm.debug.report.clientpref"), false);
            x8.m1(a3Var.a(".com.tencent.mm.debug.report.useraction"), false);
            rl3.a.f346852a = zM1;
            rl3.a.f346853b = zM12;
        } catch (Exception unused5) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolDebugger", "no debugger was got", null);
        }
        String strC2 = a3Var.c(".com.tencent.mm.debug.jsapi.permission");
        if (strC2 == null) {
            strC2 = "";
        }
        yy0.o1.f440463m = strC2;
        String strC3 = a3Var.c(".com.tencent.mm.debug.generalcontrol.permission");
        if (strC3 == null) {
            strC3 = "";
        }
        yy0.o1.f440464n = strC3;
        yy0.o1.f440465o = x8.m1(a3Var.a(".com.tencent.mm.debug.skiploadurlcheck"), false);
        x8.m1(a3Var.a(".com.tencent.mm.debug.forcex5webview"), false);
        d0.a(((vg0.c) rg0.j1.p().a()).f381490c);
        Mars.loadDependentLibraries();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProfile", "mars2 start process:%s context:%d", z.f51272c, Long.valueOf(Mars2.getContext().getNativeHandle()));
        AppManager appManager = new AppManager(Mars2.getContext());
        Mars2.getContext().addManager(AppManager.class, appManager);
        appManager.setCallback(new AppManagerCallback(com.tencent.mm.sdk.platformtools.a3.f181960a));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ToolsProfile", "mars2 end process:%s context:%d", z.f51272c, Long.valueOf(Mars2.getContext().getNativeHandle()));
        com.tencent.mm.feature.app.extension.t0.f61920d = MMActivity.initLanguage(this.f425453a.getBaseContext());
        if (eo.h.c(14) && (applicationLike = z.f51270a) != null) {
            applicationLike.getApplication().registerActivityLifecycleCallbacks(new t6(this));
        }
        if (com.tencent.mm.sdk.platformtools.a3.v()) {
            try {
                com.tencent.mm.plugin.appbrand.video.player.thumb.o.f85643a.c().a();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.ThumbPlayerInitLogic", "resetPreloadData", null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.ThumbPlayerInitLogic", e16, "", new Object[0]);
            }
        }
        if (com.tencent.mm.sdk.platformtools.a3.v()) {
            SnsMethodCalculate.markStartTimeMs("onProcessStart", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsProcessPreloader");
            com.tencent.mm.sdk.platformtools.m2.j("AdToolsProcessPreloader", "onProcessStart", null);
            SnsMethodCalculate.markStartTimeMs("preloadAdLandingPagesProxy", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsProcessPreloader");
            try {
                if (AdLandingPagesProxy.getInstance().isConnected()) {
                    com.tencent.mm.sdk.platformtools.m2.j("AdToolsProcessPreloader", "AdLandingPagesProxy connected already", null);
                } else {
                    AdLandingPagesProxy.getInstance().connect(new ss3.m(System.currentTimeMillis()));
                }
            } catch (Throwable unused6) {
                com.tencent.mm.sdk.platformtools.m2.e("AdToolsProcessPreloader", "preloadAdLandingPagesProxy", null);
            }
            SnsMethodCalculate.markEndTimeMs("preloadAdLandingPagesProxy", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsProcessPreloader");
            SnsMethodCalculate.markEndTimeMs("onProcessStart", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsProcessPreloader");
        }
    }

    public String toString() {
        return f50637c;
    }
}
