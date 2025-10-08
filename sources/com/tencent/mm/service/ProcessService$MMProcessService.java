package com.tencent.mm.service;

import com.tencent.mm.booter.k;
import com.tencent.mm.platformtools.BroadcastHelper;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class ProcessService$MMProcessService extends CommonProcessService {

    /* renamed from: i */
    public k f182725i = null;

    /* JADX WARN: Removed duplicated region for block: B:39:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d() {
        /*
            qy1.d r0 = qy1.d.g()
            java.lang.String r1 = "clicfg_notify_service_threadpool_enable"
            r2 = 0
            int r0 = r0.i(r1, r2, r2, r2)
            r1 = 1
            if (r0 == r1) goto L2c
            int r0 = com.tencent.mm.sdk.platformtools.z.f182623h
            r3 = 788529167(0x2f00000f, float:1.1641553E-10)
            if (r0 == r3) goto L1d
            r3 = 788529166(0x2f00000e, float:1.1641552E-10)
            if (r0 != r3) goto L1b
            goto L1d
        L1b:
            r0 = r2
            goto L1e
        L1d:
            r0 = r1
        L1e:
            if (r0 != 0) goto L29
            boolean r0 = vs4.c.a()
            if (r0 == 0) goto L27
            goto L29
        L27:
            r0 = r2
            goto L2a
        L29:
            r0 = r1
        L2a:
            if (r0 == 0) goto L2d
        L2c:
            r2 = r1
        L2d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "enableThreadPool: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r3 = "MicroMsg.MMProcessService"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.service.ProcessService$MMProcessService.d():boolean");
    }

    @Override // com.tencent.mm.service.CommonProcessService
    public String c() {
        return "MicroMsg.MMProcessService";
    }

    @Override // com.tencent.mm.service.CommonProcessService, android.app.Service
    public void onCreate() {
        try {
            int i16 = BroadcastHelper.f68220a;
            k kVar = (k) BroadcastHelper.class.newInstance();
            this.f182725i = kVar;
            kVar.registerBroadcasts();
        } catch (Exception e16) {
            m2.e("MicroMsg.MMProcessService", "onCreate Class.forName(com.tencent.mm.platformtools.BroadcastHelper) Exception = %s ", e16.getMessage());
        }
        super.onCreate();
    }

    @Override // com.tencent.mm.service.CommonProcessService, android.app.Service
    public void onDestroy() {
        k kVar = this.f182725i;
        if (kVar != null) {
            try {
                kVar.unRegisterBroadcasts();
            } catch (Exception e16) {
                m2.e("MicroMsg.MMProcessService", "onDestroy unRegisterBroadcasts() Exception = %s ", e16.getMessage());
            }
        }
        super.onDestroy();
    }
}
