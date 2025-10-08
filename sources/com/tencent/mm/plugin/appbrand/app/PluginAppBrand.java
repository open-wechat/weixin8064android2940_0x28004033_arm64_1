package com.tencent.mm.plugin.appbrand.app;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.luggage.sdk.processes.main.LuggageInitTask;
import com.tencent.mm.plugin.appbrand.ub;
import com.tencent.mm.plugin.appbrand.vb;

@cv4.b(dependencies = {y0.class})
/* loaded from: classes8.dex */
public final class PluginAppBrand extends bv4.w implements j11.m0, vb {
    public static final String TAG = "MicroMsg.PluginAppBrand[speedtest]";
    private com.tencent.mm.plugin.appbrand.appcache.ba mWxaPkgStorageRouter;

    private void configure() {
    }

    public static SharedPreferences getProcessSharedPrefs() {
        return k0.f70805a.a();
    }

    private void installed() {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "installed()", null);
    }

    public static boolean isAppBrandProcess() {
        try {
            String str = com.tencent.mm.sdk.platformtools.a3.f181961b;
            return ((vg0.c) rg0.j1.p().a()).f381488a.startsWith(str + ":appbrand");
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isSupportProcess() {
        try {
            return com.tencent.mm.sdk.platformtools.z9.f182659k.equals(((vg0.c) rg0.j1.p().a()).f381488a);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.vb
    public void deliveryInstall(ub ubVar) {
        lz.h hVar = (lz.h) bv4.n0.c(lz.h.class);
        v7 v7Var = new v7(this, ubVar);
        ((kz.a) hVar).getClass();
        com.tencent.mm.plugin.expansions.i0.c(v7Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.vb
    public boolean deliveryInstalled() {
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).aa();
        return true;
    }

    @Override // j11.m0
    public void ensureWxaDecodeKeyFileCopied() {
        String str = com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext().getFilesDir().getAbsolutePath() + "/wasae.dat";
        if (com.tencent.mm.vfs.w6.k(str) && "43bff1e72298b0ea0b73e2960d3c97b8".equals(com.tencent.mm.vfs.w6.q(str))) {
            return;
        }
        com.tencent.mm.sdk.platformtools.k1.b(com.tencent.mm.sdk.platformtools.a3.f181960a, "wasae.dat", str);
    }

    public void execute() {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "execute() current process name = %s, isMainThread %b", ((vg0.c) rg0.j1.p().a()).f381488a, Boolean.valueOf(com.tencent.mm.sdk.platformtools.x3.e()));
        if (isAppBrandProcess()) {
            new LuggageInitTask(com.tencent.mm.app.z.f51272c).d();
        }
        je.g.b("WeChatMultiProcessInitDelegateImpl", new w7(this));
        com.tencent.mm.app.z.f51270a.getApplication();
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            isAppBrandProcess();
            com.tencent.mm.sdk.platformtools.a3.v();
            isAppBrandProcess();
        } else if (((com.tencent.mm.plugin.appbrand.debugger.j0) bv4.n0.c(com.tencent.mm.plugin.appbrand.debugger.j0.class)) != null) {
            so4.b.b(new com.tencent.mm.plugin.appbrand.p(), "//wagame", "//enable_appbrand_monkey_test", "//disable_appbrand_monkey_test", "//appbrand_monkey_bringtofront", "//appbrand_monkey_test_skip_appbrand_process_suicide", "//appbrand_predownload_trigger", "//appbrand_opensdk_export_prefetch_trigger", "//callsearchshowoutwxaapp", "//getsearchshowoutwxaapp", "//appbrandtest", "//wxafts", "//wxatest", "//xweb_video_player", "//appbrand_video", "//appbrand_tp_download_strategy", "//showad", "//allshowad", "//localwxalibrary", "//enable_appbrand_file_size_statistics_debug", "//enableweappallhalfscreen", "//deletexnetlibdebugdir", "//xnetusingdebugso", "//appbrand_file_clean", "//appbrand_switch_render", "//appbrand_service_debug");
        } else {
            so4.b.b(new x7(this), "//enable_appbrand_monkey_test", "//disable_appbrand_monkey_test");
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            com.tencent.mm.plugin.appbrand.debugger.console.n0.f73265a.a();
        }
    }

    public com.tencent.mm.plugin.appbrand.appcache.ba getWxaPkgStorageRouter() {
        if (this.mWxaPkgStorageRouter == null) {
            this.mWxaPkgStorageRouter = new com.tencent.mm.plugin.appbrand.appcache.ba(h9.ga(), (com.tencent.mm.plugin.appbrand.appcache.t8) h9.Ma(com.tencent.mm.plugin.appbrand.appcache.t8.class));
        }
        return this.mWxaPkgStorageRouter;
    }

    @Override // com.tencent.mm.plugin.appbrand.vb
    public boolean isOnPowerSavedMode() {
        return dh.e1.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        installed();
        configure();
        execute();
    }

    public void requireAndWaitForAccountInitialized() {
        requireAccountInitialized();
    }

    @Override // com.tencent.mm.plugin.appbrand.vb
    public void waitFor() {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.plugin.appbrand.task.s0.B();
        }
    }
}
