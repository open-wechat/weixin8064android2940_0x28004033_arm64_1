package ac0;

/* loaded from: classes6.dex */
public class c2 extends com.tencent.mm.sdk.event.n {
    public c2() {
        super(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009f  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r12) {
        /*
            r11 = this;
            com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent r12 = (com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent) r12
            boolean r12 = r12 instanceof com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent
            r0 = 0
            if (r12 == 0) goto Lb2
            java.lang.Class<eo4.e> r12 = eo4.e.class
            wg0.a r12 = rg0.j1.s(r12)
            eo4.e r12 = (eo4.e) r12
            com.tencent.mm.plugin.zero.a r12 = (com.tencent.mm.plugin.zero.a) r12
            ho.j r12 = r12.b()
            java.lang.String r1 = "WebKernelMode"
            r2 = -1
            int r12 = r12.b(r1, r2)
            com.tencent.xweb.b r1 = com.tencent.xweb.b.m()
            java.lang.String r2 = "disable_ip_type_change"
            java.lang.String r3 = "tools"
            boolean r1 = r1.h(r2, r3, r0)
            java.lang.String r2 = "XWebSdkInternal"
            if (r1 == 0) goto L34
            java.lang.String r12 = "setIpType, ip type change disabled"
            gg5.w3.f(r2, r12)
            goto L8c
        L34:
            android.content.SharedPreferences r1 = gg5.x3.g()
            r3 = -2
            java.lang.String r4 = "IP_TYPE"
            int r1 = r1.getInt(r4, r3)
            if (r12 == r1) goto L8c
            android.content.SharedPreferences r3 = gg5.x3.g()
            android.content.SharedPreferences$Editor r3 = r3.edit()
            android.content.SharedPreferences$Editor r3 = r3.putInt(r4, r12)
            r3.commit()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "setIpType, ip type changed from "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r4 = " to "
            r3.append(r4)
            r3.append(r12)
            java.lang.String r3 = r3.toString()
            gg5.w3.f(r2, r3)
            r2 = 1
            if (r1 != 0) goto L75
            if (r12 != r2) goto L75
            r3 = 197(0xc5, double:9.73E-322)
            gg5.t0.d(r3, r2)
            goto L7e
        L75:
            if (r1 != r2) goto L7e
            if (r12 != 0) goto L7e
            r3 = 198(0xc6, double:9.8E-322)
            gg5.t0.d(r3, r2)
        L7e:
            if (r1 > 0) goto L82
            if (r12 <= 0) goto L8c
        L82:
            r5 = 1749(0x6d5, double:8.64E-321)
            r7 = 28
            r9 = 1
            gg5.t0.e(r5, r7, r9)
            goto L8d
        L8c:
            r2 = r0
        L8d:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r2)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            java.lang.String r1 = "WvUpdateDynamicConfig"
            java.lang.String r3 = "updateWebViewDynamicConfig, need check update xwalk:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r12)
            if (r2 == 0) goto Lb2
            java.lang.Class<mc0.e> r12 = mc0.e.class
            bv4.m r12 = bv4.n0.c(r12)
            mc0.e r12 = (mc0.e) r12
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            nc0.a0 r12 = (nc0.a0) r12
            r12.getClass()
            r12 = 5
            com.tencent.mm.xwebutil.t0.a(r1, r12)
        Lb2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ac0.c2.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }
}
