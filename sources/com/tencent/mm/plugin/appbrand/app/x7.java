package com.tencent.mm.plugin.appbrand.app;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShellClientProcessHelper$receiver$1;

/* loaded from: classes8.dex */
public class x7 implements so4.a {
    public x7(PluginAppBrand pluginAppBrand) {
    }

    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!vs4.c.a()) {
            return true;
        }
        if (!"//enable_appbrand_monkey_test".equals(strArr[0])) {
            if ("//disable_appbrand_monkey_test".equals(strArr[0])) {
                v55.d1 d1Var = DebuggerShell.f73157b;
                com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("ENABLE_APPBRAND_DEBUGGER");
                r4VarH.getClass();
                r4VarH.putBoolean("ENABLE_APPBRAND_DEBUGGER", false);
                DebuggerShell.f73159d = false;
            }
            return true;
        }
        v55.d1 d1Var2 = DebuggerShell.f73157b;
        com.tencent.mm.sdk.platformtools.r4 r4VarH2 = com.tencent.mm.sdk.platformtools.r4.H("ENABLE_APPBRAND_DEBUGGER");
        r4VarH2.getClass();
        r4VarH2.putBoolean("ENABLE_APPBRAND_DEBUGGER", true);
        DebuggerShell.f73159d = true;
        com.tencent.mm.plugin.appbrand.report.quality.u1.b();
        DebuggerShellClientProcessHelper$receiver$1 debuggerShellClientProcessHelper$receiver$1 = com.tencent.mm.plugin.appbrand.debugger.f.f73315a;
        com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(new Intent().setAction("com.tencent.mm.appbrand.debugger.appbrand_process_reload_configs"));
        return true;
    }
}
