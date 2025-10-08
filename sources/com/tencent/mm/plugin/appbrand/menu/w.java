package com.tencent.mm.plugin.appbrand.menu;

/* loaded from: classes6.dex */
public final class w extends ba1.a {
    public w() {
        super(33);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    @Override // ba1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(android.content.Context r19, com.tencent.mm.plugin.appbrand.page.p5 r20, tw4.g4 r21, java.lang.String r22, com.tencent.mm.plugin.appbrand.menu.t0 r23) {
        /*
            r18 = this;
            r0 = r19
            r1 = r21
            r2 = r23
            r3 = r20
            com.tencent.mm.plugin.appbrand.page.h7 r3 = (com.tencent.mm.plugin.appbrand.page.h7) r3
            java.lang.String r4 = "context"
            kotlin.jvm.internal.o.g(r0, r4)
            java.lang.String r4 = "pageView"
            kotlin.jvm.internal.o.g(r3, r4)
            java.lang.String r4 = "MicroMsg.MenuDelegate_GameRewards"
            java.lang.String r5 = " attachTo "
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r6)
            boolean r5 = com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible.d(r3)
            r7 = 1
            if (r5 == 0) goto L95
            if (r22 == 0) goto L95
            com.tencent.mm.plugin.appbrand.k6 r5 = r3.T1()
            byte[] r5 = jb1.c.b(r5)
            r8 = 0
            if (r5 == 0) goto L33
            r5 = r7
            goto L34
        L33:
            r5 = r8
        L34:
            if (r5 != 0) goto L37
            goto L95
        L37:
            com.tencent.mm.plugin.appbrand.k6 r5 = r3.T1()
            com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader r5 = r5.l2(r8)
            java.lang.String r9 = "gameComponent"
            java.lang.String r5 = r5.Uc(r9)
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.y(r5, r8)
            if (r5 != 0) goto L53
            java.lang.String r0 = "gameRewards is not permitted due to the develop_config"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r6)
            r9 = r18
            goto L9c
        L53:
            r4 = 2131234024(0x7f080ce8, float:1.8084202E38)
            r5 = 2131755667(0x7f100293, float:1.914222E38)
            r9 = r18
            int r6 = r9.f13712a
            if (r2 == 0) goto L74
            java.lang.String r10 = "key_temp_show_high_light"
            boolean r11 = com.tencent.mm.plugin.appbrand.menu.k1.c(r2, r10, r8)
            if (r11 == 0) goto L74
            com.tencent.mm.plugin.appbrand.menu.k1.d(r2, r10, r8)
            if (r1 == 0) goto L9c
            java.lang.String r0 = r0.getString(r5)
            r1.w(r6, r0, r4)
            goto L9c
        L74:
            if (r1 == 0) goto L7d
            java.lang.String r0 = r0.getString(r5)
            r1.l(r6, r0, r4, r8)
        L7d:
            java.lang.String r10 = r3.getAppId()
            java.lang.String r11 = r3.e1()
            r12 = 67
            java.lang.String r13 = ""
            long r14 = com.tencent.mm.sdk.platformtools.x8.i1()
            r16 = 1
            r17 = 0
            com.tencent.mm.plugin.appbrand.report.s0.e(r10, r11, r12, r13, r14, r16, r17)
            goto L9c
        L95:
            r9 = r18
            java.lang.String r0 = "gameRewards is permitted isGameAppOnly or notAble"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r6)
        L9c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.menu.w.b(android.content.Context, com.tencent.mm.plugin.appbrand.page.p5, tw4.g4, java.lang.String, com.tencent.mm.plugin.appbrand.menu.t0):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0057  */
    @Override // ba1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.content.Context r9, com.tencent.mm.plugin.appbrand.page.p5 r10, java.lang.String r11, com.tencent.mm.plugin.appbrand.menu.t0 r12) {
        /*
            r8 = this;
            com.tencent.mm.plugin.appbrand.page.h7 r10 = (com.tencent.mm.plugin.appbrand.page.h7) r10
            java.lang.String r11 = "context"
            kotlin.jvm.internal.o.g(r9, r11)
            java.lang.String r9 = "pageView"
            kotlin.jvm.internal.o.g(r10, r9)
            java.lang.String r0 = r10.getAppId()
            java.lang.String r1 = r10.e1()
            r2 = 65
            java.lang.String r3 = ""
            long r4 = com.tencent.mm.sdk.platformtools.x8.i1()
            r6 = 1
            r7 = 0
            com.tencent.mm.plugin.appbrand.report.s0.e(r0, r1, r2, r3, r4, r6, r7)
            com.tencent.mm.plugin.appbrand.k6 r9 = r10.T1()
            if (r9 == 0) goto L66
            com.tencent.mm.plugin.appbrand.t8 r9 = r9.f70473p
            com.tencent.mm.plugin.appbrand.service.c0 r9 = (com.tencent.mm.plugin.appbrand.service.c0) r9
            if (r9 == 0) goto L66
            com.tencent.mm.plugin.appbrand.k6 r10 = r10.T1()
            byte[] r10 = jb1.c.b(r10)
            com.tencent.mm.plugin.appbrand.menu.v r11 = new com.tencent.mm.plugin.appbrand.menu.v
            r11.<init>()
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
            if (r10 == 0) goto L57
            int r0 = r10.length
            r1 = 1
            if (r0 != 0) goto L48
            r0 = r1
            goto L49
        L48:
            r0 = 0
        L49:
            r0 = r0 ^ r1
            if (r0 == 0) goto L57
            wq4.lx2 r0 = new wq4.lx2
            r0.<init>()
            r0.parseFrom(r10)
            java.lang.String r10 = r0.f404491d
            goto L58
        L57:
            r10 = 0
        L58:
            java.lang.String r0 = "bizData"
            r12.put(r0, r10)
            r11.t(r12)
            r11.u(r9)
            r11.m()
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.menu.w.c(android.content.Context, com.tencent.mm.plugin.appbrand.page.p5, java.lang.String, com.tencent.mm.plugin.appbrand.menu.t0):void");
    }
}
