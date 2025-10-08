package com.tencent.mm.plugin.sns.storage;

/* loaded from: classes4.dex */
public class b2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f156224d;

    /* renamed from: e */
    public final /* synthetic */ long f156225e;

    /* renamed from: f */
    public final /* synthetic */ int f156226f;

    public b2(c2 c2Var, String str, long j16, int i16) {
        this.f156224d = str;
        this.f156225e = j16;
        this.f156226f = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r22 = this;
            r0 = r22
            java.lang.String r1 = "run"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.storage.SnsInfoStorage$1$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            java.lang.String r3 = "SnsMMKV"
            com.tencent.mm.sdk.platformtools.r4 r3 = com.tencent.mm.sdk.platformtools.r4.H(r3)
            java.lang.String r4 = "SnsMMKVCleanDbCount"
            r5 = -1
            long r4 = r3.getLong(r4, r5)
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 < 0) goto Ld3
            java.lang.String r6 = "getSQLHashMap"
            java.lang.String r7 = "com.tencent.mm.plugin.sns.storage.SnsSqliteDB"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r7)
            java.util.concurrent.ConcurrentHashMap r8 = com.tencent.mm.plugin.sns.storage.k2.f156311b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)
            if (r8 == 0) goto Ld3
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r7)
            java.util.concurrent.ConcurrentHashMap r8 = com.tencent.mm.plugin.sns.storage.k2.f156311b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)
            java.lang.String r6 = r0.f156224d
            int r7 = r6.hashCode()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object r7 = r8.get(r7)
            com.tencent.mm.plugin.sns.storage.j2 r7 = (com.tencent.mm.plugin.sns.storage.j2) r7
            if (r7 == 0) goto Ld3
            java.lang.String r8 = r7.f156301a
            if (r8 != 0) goto L4e
            java.lang.String r8 = ""
            r7.f156301a = r8
        L4e:
            java.lang.String r8 = "SnsMMKVCleanDbIsFirstTime"
            r9 = 1
            boolean r3 = r3.getBoolean(r8, r9)
            java.lang.String[] r8 = com.tencent.mm.plugin.sns.storage.a2.f156196h
            java.lang.String r8 = "access$100"
            java.lang.String r10 = "com.tencent.mm.plugin.sns.storage.SnsInfoStorage"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r10)
            int r8 = com.tencent.mm.plugin.sns.storage.a2.D
            long r11 = (long) r8
            long r13 = r0.f156225e
            int r8 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r8 < 0) goto L78
            java.lang.String r8 = "access$200"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r10)
            boolean r8 = com.tencent.mm.plugin.sns.storage.a2.E
            if (r8 == 0) goto L78
            r8 = r9
            goto L79
        L78:
            r8 = 0
        L79:
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r8)
            int r10 = r0.f156226f
            java.lang.Integer r16 = java.lang.Integer.valueOf(r10)
            java.lang.Long r17 = java.lang.Long.valueOf(r13)
            java.lang.Boolean r18 = java.lang.Boolean.valueOf(r3)
            boolean r11 = r7.f156302b
            java.lang.Boolean r19 = java.lang.Boolean.valueOf(r11)
            java.lang.String r12 = r0.f156224d
            java.lang.String r9 = r7.f156301a
            r20 = r12
            r21 = r9
            java.lang.Object[] r9 = new java.lang.Object[]{r15, r16, r17, r18, r19, r20, r21}
            java.lang.String r12 = "MicroMsg.SnsInfoStorage"
            java.lang.String r15 = "SQLExecuted needReport:%s, type:%s, time:%s, isBeforeFirstTime:%s, isMainThread:%s, sql:%s, stack:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r15, r9)
            if (r8 == 0) goto Ld3
            com.tencent.mm.autogen.mmdata.rpt.SnsSQLExecuteReportStruct r8 = new com.tencent.mm.autogen.mmdata.rpt.SnsSQLExecuteReportStruct
            r8.<init>()
            r8.f57793d = r4
            r8.f57795f = r13
            r4 = 44
            r5 = 32
            java.lang.String r4 = r6.replace(r4, r5)
            java.lang.String r5 = "Sql"
            r6 = 1
            java.lang.String r4 = r8.b(r5, r4, r6)
            r8.f57796g = r4
            r8.f57794e = r10
            java.lang.String r4 = r7.f156301a
            java.lang.String r5 = "Stack"
            java.lang.String r4 = r8.b(r5, r4, r6)
            r8.f57797h = r4
            r8.f57798i = r3
            r8.f57799j = r11
            r8.l()
        Ld3:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.b2.run():void");
    }
}
