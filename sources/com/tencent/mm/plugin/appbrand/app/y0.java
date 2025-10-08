package com.tencent.mm.plugin.appbrand.app;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import com.tencent.mars.Mars;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShellClientProcessHelper$receiver$1;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.plugin.report.service.KVCommCrossProcessReceiver;
import com.tencent.mm.ui.ck;
import com.tencent.mm.ui.xj;
import com.tencent.mm.ui.yj;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@cv4.b(dependencies = {com.tencent.mm.ipcinvoker.wx_extension.i0.class})
/* loaded from: classes8.dex */
public class y0 extends bv4.w {

    /* renamed from: d */
    public final com.tencent.mm.plugin.appbrand.utils.z0 f70985d = new com.tencent.mm.plugin.appbrand.utils.z0();

    @Override // bv4.w
    public void onCreate(Context context) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginAppBrand", "installedOfPluginAppBrand()", null);
        if (com.tencent.mm.sdk.platformtools.a3.m()) {
            j21.j jVar = j21.j.f276192a;
            com.tencent.mm.app.a4.a(new j21.i());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginAppBrand", "configure()", null);
        com.tencent.mm.ipcinvoker.extension.c.a(xc1.b.f422323w);
        com.tencent.mm.plugin.appbrand.utils.q3 q3Var = com.tencent.mm.plugin.appbrand.utils.q3.f85279a;
        if (!com.tencent.mm.sdk.platformtools.a3.q() && ma5.j.f303716a == null) {
            f65.j jVar2 = new f65.j(new ma5.e(new com.tencent.mm.sdk.platformtools.q3(ot4.a.a("WeChat.WORKER").getLooper())), "WeChat.WORKER");
            ma5.j.f303716a = jVar2;
            f65.i.c("WeChat.WORKER", jVar2);
        }
        boolean z16 = true;
        if (com.tencent.mm.sdk.platformtools.a3.m()) {
            h7.b();
            if (!j21.f.f276189b.getAndSet(true)) {
                MMCrashReportContents.S.f(j21.d.f276186d);
                MMBugReportContents.f50582k.f50793v.f(j21.e.f276187d);
            }
        }
        if (tb1.a.a()) {
            com.tencent.mm.plugin.appbrand.keylogger.f0 f0Var = new com.tencent.mm.plugin.appbrand.keylogger.f0();
            com.tencent.mm.plugin.appbrand.keylogger.z zVar = com.tencent.mm.plugin.appbrand.keylogger.w.f79333a;
            zVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("KeyStepLoggerWrapper", "setLoggerDelegate", null);
            zVar.f79338a = f0Var;
            com.tencent.mm.plugin.appbrand.keylogger.w.f79334b = true;
        }
        com.tencent.mm.plugin.appbrand.report.quality.u1 u1Var = com.tencent.mm.plugin.appbrand.report.quality.u1.f83278a;
        com.tencent.mm.plugin.appbrand.keylogger.x xVar = com.tencent.mm.plugin.appbrand.keylogger.y.f79336a;
        HashMap map = (HashMap) com.tencent.mm.plugin.appbrand.keylogger.t.f79331a.f79332a;
        List linkedList = (List) map.get(KSProcessWeAppLaunch.NAME);
        if (linkedList == null) {
            linkedList = new LinkedList();
            map.put(KSProcessWeAppLaunch.NAME, linkedList);
        }
        linkedList.add(u1Var);
        if (com.tencent.mm.sdk.platformtools.a3.m()) {
            boolean z17 = f31.e.f225759a;
            f31.a aVar = new f31.a();
            hg.d.f261298b = aVar;
            w7.c.f389485a = new hg.b(aVar);
            com.tencent.mm.udp.libmmudp.c.f184868a = new f31.b();
            com.tencent.mm.tcp.libmmtcp.c.f184832a = new f31.c();
            sd0.c.f354813a = new f31.d();
            String strIa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_android_appbrand_disable_preinit_egl", "");
            if (strIa == null || !strIa.equals("1")) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginAppBrand", "try to pre initialize egl", null);
                int[] iArr = new int[2];
                EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
                if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                    EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginAppBrand", "initialize egl done, version = [%d.%d]", Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
                }
            }
            zc1.z.f443520c = false;
            eg5.n.b(com.tencent.mm.sdk.platformtools.a3.f181960a, xe1.p.f422865a);
        }
        Application application = com.tencent.mm.app.z.f51270a.getApplication();
        if (com.tencent.mm.sdk.platformtools.a3.m()) {
            application.registerActivityLifecycleCallbacks(l0.f70818i);
            l0.f70817h.set(true);
            ql3.f.INSTANCE.idkeyStat(365L, 4L, 1L, false);
            KVCommCrossProcessReceiver.f148795d = 1000;
        }
        if (com.tencent.mm.sdk.platformtools.a3.q() || com.tencent.mm.sdk.platformtools.a3.m()) {
            com.tencent.mm.plugin.appbrand.report.i2 i2Var = com.tencent.mm.plugin.appbrand.report.i2.f82800b;
            ud.p.f372153a = i2Var;
            ud.m.f372152a = i2Var;
        }
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            if (!DebuggerShell.f73159d && !vs4.c.a()) {
                z16 = false;
            }
            if (z16) {
                DebuggerShell debuggerShell = (DebuggerShell) DebuggerShell.f73157b.b();
                debuggerShell.getClass();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.tencent.mm.appbrand.debugger");
                if (eo.h.a(33)) {
                    com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(debuggerShell, intentFilter);
                } else {
                    com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(debuggerShell, intentFilter, 2);
                }
                for (com.tencent.mm.plugin.appbrand.debugger.e eVar : com.tencent.mm.plugin.appbrand.debugger.c.f73211a) {
                    if (eVar != null && !com.tencent.mm.sdk.platformtools.x8.K0(eVar.name())) {
                        ((HashMap) debuggerShell.f73160a).put(eVar.name(), eVar);
                    }
                }
                return;
            }
            return;
        }
        if (com.tencent.mm.sdk.platformtools.a3.m()) {
            try {
                boolean zA = eo.h.a(33);
                DebuggerShellClientProcessHelper$receiver$1 debuggerShellClientProcessHelper$receiver$1 = com.tencent.mm.plugin.appbrand.debugger.f.f73315a;
                if (zA) {
                    Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    IntentFilter intentFilter2 = new IntentFilter();
                    intentFilter2.addAction("com.tencent.mm.appbrand.debugger.appbrand_process_reload_configs");
                    context2.registerReceiver(debuggerShellClientProcessHelper$receiver$1, intentFilter2);
                } else {
                    Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    IntentFilter intentFilter3 = new IntentFilter();
                    intentFilter3.addAction("com.tencent.mm.appbrand.debugger.appbrand_process_reload_configs");
                    context3.registerReceiver(debuggerShellClientProcessHelper$receiver$1, intentFilter3, 2);
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.DebuggerShellClientProcessHelper", "setup get exception " + th6, null);
            }
            com.tencent.mm.plugin.appbrand.utils.z0 z0Var = this.f70985d;
            z0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppSingletonRegistry", "AppSingletonRegistry.AppSingletonRegistry ", null);
            application.registerActivityLifecycleCallbacks(z0Var);
            com.tencent.mm.plugin.appbrand.utils.z0 z0Var2 = this.f70985d;
            z0Var2.f85377f = true;
            z0Var2.f85378g = application;
            ad1.a aVar2 = ad1.a.INST;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppSingletonRegistry", "registerAppSingleton() called with: singleton = [%s]", aVar2);
            ((LinkedList) z0Var2.f85375d).offer(aVar2);
            AtomicBoolean atomicBoolean = ck.f193363b;
            application.registerActivityLifecycleCallbacks(new yj(new xj()));
            ck.f193363b.set(true);
        }
        if (com.tencent.mm.sdk.platformtools.a3.m()) {
            Mars.loadDependentLibraries();
            CdnLogic.InitSavePath("/data/user/0/" + com.tencent.mm.sdk.platformtools.a3.f181961b + "/MicroMsg/CronetCache/appbrand/cache/", new v0(this), "cdnwx2013usrname", true ^ nt0.b2.X());
            w0 w0Var = w0.f70967a;
            if (w0Var == null) {
                synchronized (w0.class) {
                    if (w0.f70967a == null) {
                        w0.f70967a = new w0();
                    }
                }
                w0Var = w0.f70967a;
            }
            CronetLogic.setGetHostImpl(w0Var);
        }
    }
}
