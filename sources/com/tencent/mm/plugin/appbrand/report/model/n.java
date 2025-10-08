package com.tencent.mm.plugin.appbrand.report.model;

import android.net.Uri;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.kc;

/* loaded from: classes6.dex */
public abstract class n {
    public static final void a(AppBrandUI activity, AppBrandInitConfigWC config, String scene) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(scene, "scene");
        int i16 = kotlin.jvm.internal.o.b("onNewIntent", scene) ? 100 : 0;
        String appId = config.f72848d;
        kotlin.jvm.internal.o.f(appId, "appId");
        k kVar = new k(appId, config.f72851g);
        kVar.f82916d = i16;
        kVar.f82915c.add(new IDKey(1774, kVar.f82916d + 0, 1));
        boolean z16 = x8.f182599a;
        kVar.b(System.currentTimeMillis() - config.I);
        kVar.a();
        if (ph5.z.D(h91.n.f260139g, config.R1.f82713f) || ph5.z.D(h91.n.f260140h, config.R1.f82713f)) {
            try {
                String queryParameter = Uri.parse(config.f72853i).getQueryParameter("scancode_time");
                kotlin.jvm.internal.o.d(queryParameter);
                long j16 = Long.parseLong(queryParameter) * 1000;
                long jB = kc.b();
                if (j16 <= 0 || jB <= 0) {
                    return;
                }
                m2.j("MicroMsg.AppBrandUIInvalidIntentTraceReport", "reportOnRuntimeLoad, appId:" + config.f72848d + ", appScene:" + config.R1.f82713f + ", uiScene:" + scene + ", scanCodeTime:" + j16 + ", serverSyncTime:" + jB, null);
                String appId2 = config.f72848d;
                kotlin.jvm.internal.o.f(appId2, "appId");
                k kVar2 = new k(appId2, config.f72851g);
                kVar2.f82916d = i16 + 20;
                kVar2.f82915c.add(new IDKey(1774, kVar2.f82916d + 0, 1));
                long j17 = jB - j16;
                kVar2.b(j17);
                kVar2.a();
                long jBa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_android_appbrand_ban_open_scancode_time_expired_span, 3600000L);
                if (jBa > 0 && j17 > jBa) {
                    throw new a();
                }
            } catch (Exception unused) {
            }
        }
    }

    public static final void b() {
        String str = a3.f181961b;
        kotlin.jvm.internal.o.f(str, "getMainProcessName(...)");
        com.tencent.mm.ipcinvoker.f.a(str, IPCVoid.f64407d, m.f82967d, null);
    }
}
