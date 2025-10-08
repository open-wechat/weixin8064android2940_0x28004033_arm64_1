package com.tencent.mm.plugin.sns.ad.remote.ipc.impl;

import or4.b;
import or4.k;

/* loaded from: classes4.dex */
public final class IPCRemoteProxy extends b {

    /* renamed from: f */
    public final vt3.b f153465f;

    public IPCRemoteProxy(k kVar, vt3.b bVar) {
        super(kVar);
        this.f153465f = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x004a A[Catch: all -> 0x005f, TryCatch #1 {all -> 0x005f, blocks: (B:39:0x0011, B:41:0x0032, B:43:0x0035, B:45:0x003b, B:49:0x004a, B:51:0x0059, B:46:0x0041, B:47:0x0044), top: B:64:0x0011 }] */
    @Override // or4.b, or4.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCallback(java.lang.String r9, android.os.Bundle r10, boolean r11) {
        /*
            r8 = this;
            java.lang.String r9 = "onCallback"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRemoteProxy"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r0)
            r1 = 0
            if (r11 != 0) goto L63
            java.lang.String r11 = "onServerCall"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r11, r0)
            vt3.b r2 = new vt3.b     // Catch: java.lang.Throwable -> L5f
            r2.<init>()     // Catch: java.lang.Throwable -> L5f
            java.lang.String r3 = "setRemoteProxy"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRequestImpl"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)     // Catch: java.lang.Throwable -> L5f
            r2.f386132c = r8     // Catch: java.lang.Throwable -> L5f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)     // Catch: java.lang.Throwable -> L5f
            java.lang.Object[] r3 = r8.getArgs(r10)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r4 = "findParams"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r0)     // Catch: java.lang.Throwable -> L5f
            boolean r5 = bv3.b0.g(r3)     // Catch: java.lang.Throwable -> L5f
            if (r5 == 0) goto L44
            int r5 = r3.length     // Catch: java.lang.Throwable -> L5f
        L33:
            if (r1 >= r5) goto L44
            r6 = r3[r1]     // Catch: java.lang.Throwable -> L5f
            boolean r7 = r6 instanceof android.os.Bundle     // Catch: java.lang.Throwable -> L5f
            if (r7 == 0) goto L41
            android.os.Bundle r6 = (android.os.Bundle) r6     // Catch: java.lang.Throwable -> L5f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r0)     // Catch: java.lang.Throwable -> L5f
            goto L48
        L41:
            int r1 = r1 + 1
            goto L33
        L44:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r0)     // Catch: java.lang.Throwable -> L5f
            r6 = 0
        L48:
            if (r6 == 0) goto L5f
            java.lang.Class<com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRemoteProxy> r1 = com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRemoteProxy.class
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.Throwable -> L5f
            r6.setClassLoader(r1)     // Catch: java.lang.Throwable -> L5f
            android.os.Bundle r1 = r2.b(r2, r6)     // Catch: java.lang.Throwable -> L5f
            if (r1 == 0) goto L5f
            java.lang.String r2 = "result_key"
            r10.putBundle(r2, r1)     // Catch: java.lang.Throwable -> L5f
        L5f:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r0)
            goto L7b
        L63:
            java.lang.String r11 = "onClientCallback"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r11, r0)
            java.lang.Object[] r10 = r8.getArgs(r10)     // Catch: java.lang.Exception -> L78
            vt3.b r2 = r8.f153465f     // Catch: java.lang.Exception -> L78
            if (r2 == 0) goto L78
            r10 = r10[r1]     // Catch: java.lang.Exception -> L78
            android.os.Bundle r10 = (android.os.Bundle) r10     // Catch: java.lang.Exception -> L78
            r2.a(r10)     // Catch: java.lang.Exception -> L78
        L78:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r0)
        L7b:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.remote.ipc.impl.IPCRemoteProxy.onCallback(java.lang.String, android.os.Bundle, boolean):void");
    }
}
