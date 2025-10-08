package com.tencent.mm.plugin.appbrand.utils;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/utils/g1;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class g1 implements com.tencent.mm.ipcinvoker.k0 {
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ac  */
    @Override // com.tencent.mm.ipcinvoker.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r5) {
        /*
            r4 = this;
            com.tencent.mm.ipcinvoker.type.IPCVoid r5 = (com.tencent.mm.ipcinvoker.type.IPCVoid) r5
            java.lang.Class<ha0.e> r5 = ha0.e.class
            bv4.m r5 = bv4.n0.c(r5)
            ha0.e r5 = (ha0.e) r5
            hv4.k r5 = (hv4.k) r5
            boolean r5 = r5.da()
            if (r5 == 0) goto L22
            com.tencent.mm.ipcinvoker.type.IPCString r5 = new com.tencent.mm.ipcinvoker.type.IPCString
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r1 = 2131769862(0x7f103a06, float:1.917101E38)
            java.lang.String r0 = r0.getString(r1)
            r5.<init>(r0)
            goto Ld1
        L22:
            java.lang.Class<lb0.n> r5 = lb0.n.class
            bv4.m r0 = bv4.n0.c(r5)
            lb0.n r0 = (lb0.n) r0
            kb0.r r0 = (kb0.r) r0
            r0.getClass()
            boolean r0 = nd4.p0.f()
            if (r0 != 0) goto Lc3
            bv4.m r0 = bv4.n0.c(r5)
            lb0.n r0 = (lb0.n) r0
            kb0.r r0 = (kb0.r) r0
            r0.getClass()
            boolean r0 = nd4.p0.d()
            if (r0 != 0) goto Lc3
            boolean r0 = gp.b.H()
            if (r0 == 0) goto L4e
            goto Lc3
        L4e:
            bv4.m r5 = bv4.n0.c(r5)
            lb0.n r5 = (lb0.n) r5
            kb0.r r5 = (kb0.r) r5
            r5.getClass()
            boolean r5 = nd4.p0.e()
            if (r5 != 0) goto Lb4
            java.lang.Class<com.tencent.mm.plugin.appbrand.backgroundrunning.x0> r5 = com.tencent.mm.plugin.appbrand.backgroundrunning.x0.class
            boolean r0 = bv4.n0.h(r5)
            if (r0 == 0) goto La8
            bv4.m r5 = bv4.n0.c(r5)
            com.tencent.mm.plugin.appbrand.backgroundrunning.x0 r5 = (com.tencent.mm.plugin.appbrand.backgroundrunning.x0) r5
            com.tencent.mm.plugin.appbrand.backgroundrunning.b1 r5 = (com.tencent.mm.plugin.appbrand.backgroundrunning.b1) r5
            java.util.List r5 = r5.fa()
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.util.Iterator r5 = r5.iterator()
        L79:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r0 = r5.next()
            com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningApp r0 = (com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningApp) r0
            int r1 = r0.f72506f
            r2 = 4
            boolean r1 = com.tencent.mm.plugin.appbrand.backgroundrunning.w.b(r1, r2)
            r2 = 0
            java.lang.String r3 = "MicroMsg.AppBrandVoipHelper"
            if (r1 == 0) goto L97
            java.lang.String r5 = "isAnyAppInVOIP, already exist wxa using VOIP"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r2)
            goto La6
        L97:
            int r0 = r0.f72506f
            r1 = 16
            boolean r0 = com.tencent.mm.plugin.appbrand.backgroundrunning.w.b(r0, r1)
            if (r0 == 0) goto L79
            java.lang.String r5 = "isAnyAppInVOIP, already exist wxa using VOIP 1v1"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r2)
        La6:
            r5 = 1
            goto La9
        La8:
            r5 = 0
        La9:
            if (r5 == 0) goto Lac
            goto Lb4
        Lac:
            com.tencent.mm.ipcinvoker.type.IPCString r5 = new com.tencent.mm.ipcinvoker.type.IPCString
            java.lang.String r0 = ""
            r5.<init>(r0)
            goto Ld1
        Lb4:
            com.tencent.mm.ipcinvoker.type.IPCString r5 = new com.tencent.mm.ipcinvoker.type.IPCString
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r1 = 2131769865(0x7f103a09, float:1.9171017E38)
            java.lang.String r0 = r0.getString(r1)
            r5.<init>(r0)
            goto Ld1
        Lc3:
            com.tencent.mm.ipcinvoker.type.IPCString r5 = new com.tencent.mm.ipcinvoker.type.IPCString
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r1 = 2131769866(0x7f103a0a, float:1.9171019E38)
            java.lang.String r0 = r0.getString(r1)
            r5.<init>(r0)
        Ld1:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.utils.g1.invoke(java.lang.Object):java.lang.Object");
    }
}
