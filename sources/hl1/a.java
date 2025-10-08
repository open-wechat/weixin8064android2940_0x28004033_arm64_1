package hl1;

/* loaded from: classes6.dex */
public abstract class a implements e {
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(java.lang.String r10, fl1.o r11, java.lang.String r12, int r13) {
        /*
            r9 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "target"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "host"
            kotlin.jvm.internal.o.g(r12, r0)
            r0 = 200(0xc8, float:2.8E-43)
            r1 = 0
            r2 = 1
            java.lang.String r4 = "MicroMsg.BaseContentFetcher"
            r5 = 1
            if (r13 == r0) goto Lca
            r0 = 304(0x130, float:4.26E-43)
            if (r13 == r0) goto L9d
            r0 = 301(0x12d, float:4.22E-43)
            r6 = 0
            if (r13 == r0) goto L4f
            r0 = 302(0x12e, float:4.23E-43)
            if (r13 == r0) goto L4f
            int r11 = r11.j()
            r7 = 5
            vj4.s.c(r7, r2, r11)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "processResponseCode fetch error: respCode: "
            r11.<init>(r12)
            r11.append(r13)
            java.lang.String r12 = ", url: %s"
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            com.tencent.mm.sdk.platformtools.m2.e(r4, r11, r10)
        L4c:
            r5 = r6
            goto Ld8
        L4f:
            java.util.HashMap r0 = r11.l()
            java.util.Set r0 = r0.keySet()
            java.lang.String r2 = "<get-keys>(...)"
            kotlin.jvm.internal.o.f(r0, r2)
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L64
        L62:
            r0 = r6
            goto L8a
        L64:
            java.util.Iterator r0 = r0.iterator()
        L68:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L62
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            kotlin.jvm.internal.o.d(r2)
            java.lang.String r2 = r2.toLowerCase()
            java.lang.String r3 = "toLowerCase(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            java.lang.String r3 = "location"
            boolean r2 = kotlin.jvm.internal.o.b(r2, r3)
            if (r2 == 0) goto L68
            r0 = r5
        L8a:
            if (r0 == 0) goto L92
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2 r10 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2.f88818g
            r11.z(r10, r12)
            goto Ld8
        L92:
            java.lang.String r11 = "processResponseCode fetch error: invalid headers url: %s"
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            com.tencent.mm.sdk.platformtools.m2.e(r4, r11, r10)
            goto L4c
        L9d:
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2 r0 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2.f88818g
            r11.z(r0, r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "update "
            r12.<init>(r0)
            r12.append(r10)
            java.lang.String r10 = ": "
            r12.append(r10)
            java.lang.String r10 = r11.v()
            r12.append(r10)
            java.lang.String r10 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r10, r1)
            int r10 = r11.j()
            r11 = 4
            vj4.s.c(r11, r2, r10)
            goto Ld8
        Lca:
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2 r10 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2.f88818g
            r11.z(r10, r12)
            int r10 = r11.j()
            r11 = 3
            vj4.s.c(r11, r2, r10)
        Ld8:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "processResponseCode responseCode: "
            r10.<init>(r11)
            r10.append(r13)
            java.lang.String r11 = ", ret: "
            r10.append(r11)
            r10.append(r5)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r10, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: hl1.a.c(java.lang.String, fl1.o, java.lang.String, int):boolean");
    }
}
