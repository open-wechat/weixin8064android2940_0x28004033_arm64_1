package com.tencent.mm.plugin.ipcall;

/* loaded from: classes13.dex */
public class f implements Runnable {
    public f(j jVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x008c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r11 = this;
            od4.k0 r6 = com.tencent.mm.plugin.ipcall.model.r.Fa()
            java.lang.String r1 = "ipcall_phonering"
            r0 = 0
            r6.f318808f = r0
            java.lang.String r7 = "MicroMsg.RingPlayer"
            r8 = 0
            r9 = 1
            boolean r2 = com.tencent.mm.sdk.platformtools.a3.q()     // Catch: java.lang.Exception -> L4e
            if (r2 == 0) goto L2b
            rg0.b0 r2 = rg0.j1.u()     // Catch: java.lang.Exception -> L4e
            com.tencent.mm.storage.r2 r2 = r2.d()     // Catch: java.lang.Exception -> L4e
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L4e
            r4 = 73218(0x11e02, float:1.026E-40)
            java.lang.Object r2 = r2.l(r4, r3)     // Catch: java.lang.Exception -> L4e
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Exception -> L4e
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Exception -> L4e
            goto L2c
        L2b:
            r2 = r9
        L2c:
            boolean r3 = ho.b.b()     // Catch: java.lang.Exception -> L4c
            java.lang.String r4 = "startPlayCustomRingWithCustomInterval, voipSound: %s, msgSound: %s, isCallingParty: %s"
            r5 = 3
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L4c
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> L4c
            r5[r0] = r10     // Catch: java.lang.Exception -> L4c
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Exception -> L4c
            r5[r9] = r3     // Catch: java.lang.Exception -> L4c
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L4c
            r10 = 2
            r5[r10] = r3     // Catch: java.lang.Exception -> L4c
            com.tencent.mm.sdk.platformtools.m2.j(r7, r4, r5)     // Catch: java.lang.Exception -> L4c
            r2 = r9
            goto L66
        L4c:
            r3 = move-exception
            goto L51
        L4e:
            r2 = move-exception
            r3 = r2
            r2 = r9
        L51:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "get voip sound failed: "
            r4.<init>(r5)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r7, r3, r8)
        L66:
            if (r2 != 0) goto L69
            goto Lb0
        L69:
            boolean r2 = r6.f318807e
            if (r2 == 0) goto L6e
            goto Lb0
        L6e:
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L9a
            r6.f318809g = r2     // Catch: java.lang.Exception -> L9a
            sn.g r2 = new sn.g     // Catch: java.lang.Exception -> L9a
            r2.<init>()     // Catch: java.lang.Exception -> L9a
            r6.f318805c = r2     // Catch: java.lang.Exception -> L9a
            boolean r2 = nf1.f.ma()     // Catch: java.lang.Exception -> L9a
            boolean r3 = nf1.f.sa()     // Catch: java.lang.Exception -> L9a
            vn.c r2 = vn.v1.f384935c     // Catch: java.lang.Exception -> L9a
            int r2 = r2.H     // Catch: java.lang.Exception -> L9a
            r3 = -1
            if (r2 <= r3) goto L8c
            r5 = r2
            goto L8d
        L8c:
            r5 = r0
        L8d:
            r6.d(r0)     // Catch: java.lang.Exception -> L9a
            r2 = 3500(0xdac, double:1.729E-320)
            r4 = 1
            r0 = r6
            r0.e(r1, r2, r4, r5)     // Catch: java.lang.Exception -> L9a
            r6.f318807e = r9     // Catch: java.lang.Exception -> L9a
            goto Lb0
        L9a:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "new MediaPlayer failed, "
            r1.<init>(r2)
            java.lang.String r0 = r0.toString()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r7, r0, r8)
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ipcall.f.run():void");
    }
}
