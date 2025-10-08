package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes8.dex */
public class l9 implements l44.d0 {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    @Override // l44.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDataChanged() {
        /*
            r9 = this;
            java.lang.Class<l44.a0> r0 = l44.a0.class
            bv4.m r1 = bv4.n0.c(r0)
            l44.a0 r1 = (l44.a0) r1
            boolean r1 = r1.isTeenMode()
            bv4.m r0 = bv4.n0.c(r0)
            l44.a0 r0 = (l44.a0) r0
            int r0 = r0.Ob()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r3 = "MicroMsg.SubCoreAppBrand"
            java.lang.String r4 = "onTeenModeDataChanged isTeenMode: %b, miniProgramOption: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            if (r1 == 0) goto Lca
            r1 = 1
            if (r0 == r1) goto Lca
            com.tencent.mm.plugin.appbrand.task.s0 r2 = com.tencent.mm.plugin.appbrand.task.s0.B()
            com.tencent.mm.plugin.appbrand.app.k9 r3 = new com.tencent.mm.plugin.appbrand.app.k9
            r3.<init>(r9, r0)
            java.util.List r0 = r2.k()
            java.util.Iterator r0 = r0.iterator()
        L3f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lca
            java.lang.Object r2 = r0.next()
            com.tencent.mm.plugin.appbrand.task.j r2 = (com.tencent.mm.plugin.appbrand.task.j) r2
            r2.getClass()
            java.util.Collection r4 = r2.h()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.util.Iterator r4 = r4.iterator()
        L5d:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L8b
            java.lang.Object r6 = r4.next()
            r7 = r6
            com.tencent.luggage.sdk.processes.s r7 = (com.tencent.luggage.sdk.processes.s) r7
            boolean r8 = r7.f29204e
            if (r8 != 0) goto L84
            int r8 = r7.f29201b
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.String r7 = r7.f29200a
            java.lang.Object r7 = r3.invoke(r7, r8)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L84
            r7 = r1
            goto L85
        L84:
            r7 = 0
        L85:
            if (r7 == 0) goto L5d
            r5.add(r6)
            goto L5d
        L8b:
            java.util.ArrayList r4 = new java.util.ArrayList
            r6 = 10
            int r6 = ph5.d0.q(r5, r6)
            r4.<init>(r6)
            java.util.Iterator r5 = r5.iterator()
        L9a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Lac
            java.lang.Object r6 = r5.next()
            com.tencent.luggage.sdk.processes.s r6 = (com.tencent.luggage.sdk.processes.s) r6
            java.lang.String r6 = r6.f29200a
            r4.add(r6)
            goto L9a
        Lac:
            java.util.Iterator r4 = r4.iterator()
        Lb0:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L3f
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            com.tencent.mm.plugin.appbrand.task.ipc.AppBrandKillByClientMessage r6 = new com.tencent.mm.plugin.appbrand.task.ipc.AppBrandKillByClientMessage
            com.tencent.luggage.sdk.processes.c r7 = com.tencent.luggage.sdk.processes.c.f29146d
            r7 = 4
            r6.<init>(r5, r7)
            r5 = 2
            r7 = 0
            com.tencent.luggage.sdk.processes.h.q(r2, r6, r7, r5, r7)
            goto Lb0
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.app.l9.onDataChanged():void");
    }
}
