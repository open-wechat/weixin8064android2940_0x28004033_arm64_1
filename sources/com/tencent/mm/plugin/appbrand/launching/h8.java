package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public final class h8 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n8 f79777d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f79778e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8(n8 n8Var, CountDownLatch countDownLatch) {
        super(2);
        this.f79777d = n8Var;
        this.f79778e = countDownLatch;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0040  */
    @Override // di5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "waitForPkgList onError("
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r1 = ", "
            r0.append(r1)
            r0.append(r9)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r2)
            com.tencent.mm.plugin.appbrand.launching.n8 r0 = r7.f79777d
            int r1 = r0.f79935e
            boolean r1 = com.tencent.mm.plugin.appbrand.appcache.g0.a(r1)
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L40
            com.tencent.mm.plugin.appbrand.launching.y5 r1 = com.tencent.mm.plugin.appbrand.launching.y5.f80527e
            r1 = 111(0x6f, float:1.56E-43)
            if (r1 != r8) goto L40
            r0.a()
            goto L85
        L40:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r5 = 2
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            r6 = 2131755831(0x7f100337, float:1.9142552E38)
            java.lang.String r5 = com.tencent.mm.plugin.appbrand.utils.s0.b(r6, r5)
            r1.append(r5)
            if (r9 == 0) goto L67
            int r5 = r9.length()
            if (r5 != 0) goto L65
            goto L67
        L65:
            r5 = r3
            goto L68
        L67:
            r5 = r4
        L68:
            if (r5 == 0) goto L6d
            java.lang.String r9 = ""
            goto L7b
        L6d:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "\n"
            r5.<init>(r6)
            r5.append(r9)
            java.lang.String r9 = r5.toString()
        L7b:
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r0.b(r9)
        L85:
            com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo r9 = r0.f79939i
            r1 = 120(0x78, float:1.68E-43)
            if (r8 > r1) goto L90
            r1 = 101(0x65, float:1.42E-43)
            if (r8 < r1) goto L90
            goto L91
        L90:
            r4 = r3
        L91:
            nh5.a.g(r2, r4)
            int r1 = r0.f79935e
            boolean r2 = com.tencent.mm.plugin.appbrand.appcache.g0.b(r1)
            if (r2 == 0) goto L9e
            int r3 = r9.f73023d
        L9e:
            java.lang.String r9 = r0.f79934d
            int r0 = r0.f79936f
            com.tencent.mm.plugin.appbrand.y5.b(r8, r9, r3, r1, r0)
            java.util.concurrent.CountDownLatch r8 = r7.f79778e
            r8.countDown()
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.h8.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
