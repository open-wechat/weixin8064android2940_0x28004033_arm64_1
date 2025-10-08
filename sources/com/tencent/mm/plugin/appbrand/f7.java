package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchErrorAction;

/* loaded from: classes8.dex */
public class f7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandLaunchErrorAction f73622d;

    /* renamed from: e */
    public final /* synthetic */ e7 f73623e;

    public f7(e7 e7Var, AppBrandLaunchErrorAction appBrandLaunchErrorAction) {
        this.f73623e = e7Var;
        this.f73622d = appBrandLaunchErrorAction;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r5 = this;
            com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchErrorAction r0 = r5.f73622d
            if (r0 == 0) goto L33
            com.tencent.mm.plugin.appbrand.e7 r1 = r5.f73623e
            com.tencent.mm.plugin.appbrand.k6 r1 = r1.f73565h
            android.app.Activity r2 = r1.U()
            r0.getClass()
            if (r2 == 0) goto L1d
            boolean r3 = r2.isFinishing()
            if (r3 != 0) goto L1d
            boolean r3 = r2.isDestroyed()
            if (r3 == 0) goto L1f
        L1d:
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
        L1f:
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r3 = r1.a0()
            com.tencent.luggage.sdk.launching.p r3 = r3.M1
            com.tencent.luggage.sdk.launching.p[] r4 = com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchErrorAction.f79466f
            boolean r3 = ym5.a.b(r4, r3)
            if (r3 == 0) goto L2e
            goto L33
        L2e:
            java.lang.String r3 = "handleSync"
            r0.a(r2, r1, r3)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.f7.run():void");
    }
}
