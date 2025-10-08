package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.autogen.mmdata.rpt.MiniProgramHalfScreenActionReportStruct;
import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes8.dex */
public final class e2 {

    /* renamed from: a */
    public final k6 f82763a;

    public e2(k6 k6Var) {
        this.f82763a = k6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.autogen.mmdata.rpt.MiniProgramHalfScreenActionReportStruct a(com.tencent.mm.plugin.appbrand.k6 r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto Lc
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r1 = r7.a0()
            if (r1 == 0) goto Lc
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r1 = r1.D1
            goto Ld
        Lc:
            r1 = r0
        Ld:
            if (r1 == 0) goto La4
            boolean r2 = r1.c()
            if (r2 != 0) goto L17
            goto La4
        L17:
            com.tencent.mm.autogen.mmdata.rpt.MiniProgramHalfScreenActionReportStruct r2 = new com.tencent.mm.autogen.mmdata.rpt.MiniProgramHalfScreenActionReportStruct
            r2.<init>()
            h21.e2 r1 = r1.D
            h21.e2 r3 = h21.e2.f258156e
            r4 = 1
            if (r1 != r3) goto L25
            r1 = r4
            goto L26
        L25:
            r1 = 2
        L26:
            r2.f56325e = r1
            java.lang.String r1 = "embedWxa"
            kotlin.jvm.internal.o.g(r7, r1)
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r1 = r7.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r1 = r1.D1
            java.lang.String r3 = "halfScreenConfig"
            kotlin.jvm.internal.o.f(r1, r3)
            boolean r3 = r1.c()
            r5 = 0
            if (r3 == 0) goto L47
            h21.e2 r3 = h21.e2.f258156e
            h21.e2 r1 = r1.D
            if (r1 != r3) goto L47
            r1 = r4
            goto L48
        L47:
            r1 = r5
        L48:
            if (r1 == 0) goto L55
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r1 = r7.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r1 = r1.D1
            boolean r1 = r1.P
            if (r1 == 0) goto L55
            r5 = r4
        L55:
            r2.f56326f = r5
            com.tencent.mm.plugin.appbrand.xb r1 = r7.f70464e
            if (r1 == 0) goto L60
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r1 = r1.i(r7)
            goto L61
        L60:
            r1 = r0
        L61:
            if (r1 == 0) goto L66
            java.lang.String r3 = r1.f70470m
            goto L67
        L66:
            r3 = r0
        L67:
            java.lang.String r5 = "FromAppId"
            java.lang.String r3 = r2.b(r5, r3, r4)
            r2.f56328h = r3
            if (r1 == 0) goto L76
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig r1 = r1.a0()
            goto L77
        L76:
            r1 = r0
        L77:
            boolean r3 = r1 instanceof com.tencent.luggage.sdk.config.AppBrandInitConfigLU
            if (r3 == 0) goto L7e
            com.tencent.luggage.sdk.config.AppBrandInitConfigLU r1 = (com.tencent.luggage.sdk.config.AppBrandInitConfigLU) r1
            goto L7f
        L7e:
            r1 = r0
        L7f:
            if (r1 == 0) goto L83
            java.lang.String r0 = r1.f28806v
        L83:
            java.lang.String r1 = "FromSessionId"
            java.lang.String r0 = r2.b(r1, r0, r4)
            r2.f56329i = r0
            java.lang.String r0 = r7.f70470m
            java.lang.String r1 = "TargetAppId"
            java.lang.String r0 = r2.b(r1, r0, r4)
            r2.f56330j = r0
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r7 = r7.a0()
            java.lang.String r7 = r7.f28806v
            java.lang.String r0 = "TargetSessionId"
            java.lang.String r7 = r2.b(r0, r7, r4)
            r2.f56331k = r7
            return r2
        La4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.report.e2.a(com.tencent.mm.plugin.appbrand.k6):com.tencent.mm.autogen.mmdata.rpt.MiniProgramHalfScreenActionReportStruct");
    }

    public final void b(j1 expandScene) {
        kotlin.jvm.internal.o.g(expandScene, "expandScene");
        MiniProgramHalfScreenActionReportStruct miniProgramHalfScreenActionReportStructA = a(this.f82763a);
        if (miniProgramHalfScreenActionReportStructA != null) {
            miniProgramHalfScreenActionReportStructA.f56324d = 1;
            miniProgramHalfScreenActionReportStructA.f56327g = expandScene.f82813d;
            miniProgramHalfScreenActionReportStructA.k();
        }
    }
}
