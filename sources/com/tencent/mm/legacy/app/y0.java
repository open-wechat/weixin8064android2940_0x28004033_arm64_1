package com.tencent.mm.legacy.app;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsruntime.f2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.xweb.f1;
import com.tencent.xweb.z2;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;
import rg0.j1;

@cv4.b
/* loaded from: classes6.dex */
public class y0 extends bv4.w {
    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.xwebutil.x0.c();
        if (a3.q()) {
            m2.j("XWeb.MM.XWebLegacyBootStepFeatureService", "initXWebChildProcessCrashDumpPath", null);
            bg5.l0.f15789a = new x0();
        }
        z2.w(oj.C());
        qn5.a aVar = qn5.a.MEDIA_QUERY_ONLY;
        XWalkEnvironment.f321776j = 1;
        w3.f("XWalkEnvironment", "setForceDarkBehavior, forceDarkBehavior:" + aVar);
        if (f2.f79071a.b() && !com.tencent.mm.sdk.platformtools.a0.c()) {
            XWalkEnvironment.f321777k = true;
            w3.f("XWalkEnvironment", "setV8LiteMode true");
        }
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
            m2.j("XWeb.MM.XWebUtil", "checkAbTestConfigs, getService costTime:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
            if (e0Var == null) {
                m2.j("XWeb.MM.XWebUtil", "checkAbTestConfigs, IExptService is null", null);
            } else {
                oy1.e eVar = (oy1.e) e0Var;
                int iSa = eVar.sa(iw1.d0.clicfg_xweb_debug_check_value, 0);
                m2.j("XWeb.MM.XWebUtil", "checkAbTestConfigs, clicfg_xweb_debug_check_value:%s", Integer.valueOf(iSa));
                if (iSa == 1) {
                    if (eVar.sa(iw1.d0.clicfg_xweb_turnon_local_debug, 0) == 1) {
                        m2.j("XWeb.MM.XWebUtil", "checkAbTestConfigs, turnonDebugMode is true", null);
                        com.tencent.xweb.t0.f204586a.i(true);
                    }
                    try {
                        int iSa2 = eVar.sa(iw1.d0.clicfg_xweb_mm_webtype, 0);
                        int iSa3 = eVar.sa(iw1.d0.clicfg_xweb_tools_webtype, 0);
                        int iSa4 = eVar.sa(iw1.d0.clicfg_xweb_appbrand_webtype, 0);
                        m2.j("XWeb.MM.XWebUtil", "checkAbTestConfigs, moduleToolsType:%s; moduleAppbrandType:%s; moduleMMType:%s", Integer.valueOf(iSa3), Integer.valueOf(iSa4), Integer.valueOf(iSa2));
                        com.tencent.xweb.u0 u0Var = com.tencent.xweb.t0.f204586a;
                        u0Var.f("mm", f1.values()[iSa2]);
                        u0Var.f("tools", f1.values()[iSa3]);
                        u0Var.f("appbrand", f1.values()[iSa4]);
                    } catch (Throwable th6) {
                        m2.e("XWeb.MM.XWebUtil", "xweb abtest set webview kind error:" + th6, null);
                    }
                    try {
                        String strFa = eVar.Fa(iw1.d0.clicfg_xweb_test_url, "", true);
                        if (!TextUtils.isEmpty(strFa)) {
                            String strFa2 = eVar.Fa(iw1.d0.clicfg_xweb_test_url_enddate, "", true);
                            m2.j("XWeb.MM.XWebUtil", "checkAbTestConfigs, base config url:%s, date:%s", strFa, strFa2);
                            z2.y(strFa, strFa2);
                        }
                        String strFa3 = eVar.Fa(iw1.d0.clicfg_xweb_test_plugin_url, "", true);
                        if (!TextUtils.isEmpty(strFa3)) {
                            String strFa4 = eVar.Fa(iw1.d0.clicfg_xweb_test_plugin_url_enddate, "", true);
                            m2.j("XWeb.MM.XWebUtil", "checkAbTestConfigs, plugin config url:%s, date:%s", strFa3, strFa4);
                            z2.z(strFa3, strFa4);
                        }
                    } catch (Throwable th7) {
                        m2.e("XWeb.MM.XWebUtil", "xweb abtest set config url error:" + th7, null);
                    }
                }
            }
        } catch (Throwable th8) {
            m2.e("XWeb.MM.XWebUtil", "xweb abtest set local debug error:" + th8, null);
        }
        if (a3.q()) {
            eg5.h.a(!com.tencent.xweb.b.m().h("disable_auto_check_update", "tools", false));
        }
        if (a3.q() && j1.a()) {
            m2.j("XWeb.MM.XWebLegacyBootStepFeatureService", "process start:WebViewPreloadAndKeepAliveRenderProcessHelper.INSTANCE.preloadAndKeepAlive", null);
            com.tencent.mm.plugin.webview.modeltools.u0.f173298a.a();
        }
        m2.j("XWeb.MM.XWebLegacyBootStepFeatureService", "onCreate, process:" + com.tencent.mm.app.z.f51272c + ", costTime:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }
}
