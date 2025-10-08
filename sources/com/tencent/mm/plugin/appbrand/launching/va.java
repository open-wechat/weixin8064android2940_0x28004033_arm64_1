package com.tencent.mm.plugin.appbrand.launching;

import android.content.Intent;
import android.os.Build;

/* loaded from: classes8.dex */
public abstract class va implements com.tencent.mm.ui.v9, z6 {

    /* renamed from: d, reason: collision with root package name */
    public final int f80398d = va.class.hashCode() & 65535;

    public final void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PreLaunchCheckForXWEB", "dealCannotDownload reason:%s", str);
        if (eo.h.c(17)) {
            ((com.tencent.mm.plugin.appbrand.launching.precondition.d) this).f80076e.run();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.tencent.mm.plugin.appbrand.launching.wa r9) {
        /*
            r8 = this;
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            int r0 = com.tencent.xweb.z2.f(r0)
            r1 = 400(0x190, float:5.6E-43)
            r2 = 0
            java.lang.String r3 = "MicroMsg.AppBrand.PreLaunchCheckForXWEB"
            if (r0 <= r1) goto L1b
            java.lang.String r9 = "have available version , no need check"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r9, r2)
            r9 = r8
            com.tencent.mm.plugin.appbrand.launching.precondition.d r9 = (com.tencent.mm.plugin.appbrand.launching.precondition.d) r9
            java.lang.Runnable r9 = r9.f80076e
            r9.run()
            return
        L1b:
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            com.tencent.mm.storage.y2 r1 = com.tencent.mm.storage.y2.APPBRAND_TBS_CHECK_INSTALL_LAST_TIME_IN_SECOND_LONG
            r4 = 0
            long r4 = r0.t(r1, r4)
            long r6 = com.tencent.mm.sdk.platformtools.x8.i1()
            long r6 = r6 - r4
            long r4 = java.lang.Math.abs(r6)
            r6 = 1800(0x708, double:8.893E-321)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 >= 0) goto L45
            java.lang.String r9 = "check xweb download, not exceed interval, just return"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r9, r2)
            java.lang.String r9 = "not exceed interval"
            r8.a(r9)
            return
        L45:
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            long r2 = com.tencent.mm.sdk.platformtools.x8.i1()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.x(r1, r2)
            java.lang.System.currentTimeMillis()
            java.lang.System.currentTimeMillis()
            if (r9 != 0) goto L66
            java.lang.String r9 = "ActivityProxy is null"
            r8.a(r9)
            goto L9c
        L66:
            com.tencent.mm.plugin.appbrand.launching.precondition.c r9 = (com.tencent.mm.plugin.appbrand.launching.precondition.c) r9
            com.tencent.mm.plugin.appbrand.launching.precondition.a r0 = r9.f80073a
            boolean r1 = r0.g()
            r2 = 1
            if (r1 != 0) goto L89
            boolean r1 = r0.c()
            r3 = 0
            if (r1 == 0) goto L86
            android.content.Context r0 = r0.getBaseContext()
            com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI r0 = (com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI) r0
            boolean r0 = r0.isDestroyed()
            if (r0 == 0) goto L86
            r0 = r2
            goto L87
        L86:
            r0 = r3
        L87:
            if (r0 == 0) goto L8a
        L89:
            r3 = r2
        L8a:
            if (r3 == 0) goto L92
            java.lang.String r9 = "ActivityProxy destroyed or finishing"
            r8.a(r9)
            goto L9c
        L92:
            com.tencent.mm.plugin.appbrand.launching.va$$a r0 = new com.tencent.mm.plugin.appbrand.launching.va$$a
            r0.<init>()
            com.tencent.mm.plugin.appbrand.launching.precondition.a r9 = r9.f80073a
            r9.j(r0, r2)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.va.b(com.tencent.mm.plugin.appbrand.launching.wa):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.z6
    public boolean d() {
        return true;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (this.f80398d != i16) {
            return;
        }
        if (i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PreLaunchCheckForXWEB", "onActivityResult, xweb download ok", null);
            com.tencent.mm.plugin.appbrand.task.s0.B().q(com.tencent.luggage.sdk.processes.c.f29146d);
            ((com.tencent.mm.plugin.appbrand.launching.precondition.d) this).f80076e.run();
        } else if (i17 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PreLaunchCheckForXWEB", "onActivityResult, xweb cancel loading, download in background", null);
            ((com.tencent.mm.plugin.appbrand.launching.precondition.d) this).f80077f.e(null, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PreLaunchCheckForXWEB", "onActivityResult, xweb download unknown error, resultCode = %d, apiLevel = %d", Integer.valueOf(i17), Integer.valueOf(Build.VERSION.SDK_INT));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(366L, 8L, 1L, false);
            a("onActivityResult, xweb download unknown error");
        }
    }
}
