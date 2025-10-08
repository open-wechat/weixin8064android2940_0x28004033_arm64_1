package com.tencent.mm.plugin.appbrand.appcache;

@cv4.b(dependencies = {com.tencent.mm.plugin.appbrand.app.h9.class})
/* loaded from: classes8.dex */
public final class y8 extends bv4.w implements w3 {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean aa(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L10
            int r1 = r9.length()
            r2 = 1
            if (r1 <= 0) goto Lc
            r1 = r2
            goto Ld
        Lc:
            r1 = r0
        Ld:
            if (r1 != r2) goto L10
            goto L11
        L10:
            r2 = r0
        L11:
            r1 = 0
            java.lang.String r3 = "MicroMsg.WxaPkgPublicStorageRefCountService"
            if (r2 != 0) goto L1c
            java.lang.String r9 = "filename is empty when add ref"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r9, r1)
            return r0
        L1c:
            rg0.m r2 = rg0.j1.b()
            java.lang.String r2 = r2.j()
            java.lang.String r4 = "WxaPkgPublicStorageRefCountService"
            com.tencent.mm.sdk.platformtools.r4 r4 = com.tencent.mm.sdk.platformtools.r4.M(r4)
            java.util.Set r5 = r4.u(r9)
            if (r5 != 0) goto L39
            java.util.Set r0 = ph5.o1.a(r2)
            boolean r9 = r4.B(r9, r0)
            return r9
        L39:
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L50
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "ref count = 0!, file name: "
            r6.<init>(r7)
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r3, r6, r1)
        L50:
            kotlin.jvm.internal.o.d(r2)
            boolean r1 = r5.add(r2)
            if (r1 != 0) goto L5a
            return r0
        L5a:
            boolean r9 = r4.B(r9, r5)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.y8.aa(java.lang.String):boolean");
    }

    public void da(String str) {
        boolean z16 = false;
        if (str != null) {
            if (str.length() > 0) {
                z16 = true;
            }
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.r4.M("WxaPkgPublicStorageRefCountService").remove(str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaPkgPublicStorageRefCountService", "filename is empty when remove record", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean fa(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 1
            r1 = 0
            if (r7 == 0) goto L11
            int r2 = r7.length()
            if (r2 <= 0) goto Lc
            r2 = r0
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 != r0) goto L11
            r2 = r0
            goto L12
        L11:
            r2 = r1
        L12:
            if (r2 != 0) goto L1d
            r7 = 0
            java.lang.String r0 = "MicroMsg.WxaPkgPublicStorageRefCountService"
            java.lang.String r2 = "filename is empty when remove ref"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r2, r7)
            return r1
        L1d:
            rg0.m r2 = rg0.j1.b()
            java.lang.String r2 = r2.j()
            java.lang.String r3 = "WxaPkgPublicStorageRefCountService"
            com.tencent.mm.sdk.platformtools.r4 r3 = com.tencent.mm.sdk.platformtools.r4.M(r3)
            java.util.Set r4 = r3.u(r7)
            if (r4 != 0) goto L32
            return r1
        L32:
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L3c
            r3.remove(r7)
            return r0
        L3c:
            boolean r2 = r4.remove(r2)
            if (r2 != 0) goto L43
            return r1
        L43:
            boolean r1 = r4.isEmpty()
            if (r1 == 0) goto L4d
            r3.remove(r7)
            return r0
        L4d:
            boolean r7 = r3.B(r7, r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.y8.fa(java.lang.String):boolean");
    }
}
