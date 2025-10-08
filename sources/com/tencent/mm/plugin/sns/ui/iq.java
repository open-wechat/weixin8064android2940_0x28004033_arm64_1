package com.tencent.mm.plugin.sns.ui;

/* loaded from: classes4.dex */
public class iq implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cw3.z f159334a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f159335b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f159336c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f159337d;

    public iq(SnsTimeLineUI snsTimeLineUI, cw3.z zVar, boolean z16, int i16) {
        this.f159337d = snsTimeLineUI;
        this.f159334a = zVar;
        this.f159335b = z16;
        this.f159336c = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a3  */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.String r0 = "call"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$25"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.Void r9 = (java.lang.Void) r9
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.ui.SnsTimeLineUI r2 = r8.f159337d
            com.tencent.mm.plugin.sns.ui.ss r3 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.P6(r2)
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI"
            if (r3 == 0) goto L28
            java.lang.String r3 = "access$1402"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            r5 = 0
            r2.E = r5
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            com.tencent.mm.plugin.sns.ui.ss r3 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.P6(r2)
            r3.b()
        L28:
            com.tencent.mm.plugin.sns.ui.SnsUIAction r3 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.e7(r2)
            cw3.z r5 = r8.f159334a
            boolean r6 = r5.i()
            r3.f157769s = r6
            com.tencent.mm.plugin.sns.ui.SnsUIAction r3 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.e7(r2)
            r3.getClass()
            java.lang.String r6 = "isPendingBottomLoadData"
            java.lang.String r7 = "com.tencent.mm.plugin.sns.ui.SnsUIAction"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r7)
            boolean r3 = r3.K
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)
            if (r3 == 0) goto L5a
            java.lang.String r3 = "onNpSize: do PendingBottomLoadData"
            r6 = 0
            java.lang.String r7 = "MicroMsg.SnsTimeLineUI"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r3, r6)
            com.tencent.mm.plugin.sns.ui.SnsUIAction r3 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.e7(r2)
            r3.h()
        L5a:
            int r3 = r2.f157697m2
            if (r3 != 0) goto L76
            r5.i()
            boolean r3 = r5.i()
            if (r3 == 0) goto L72
            com.tencent.mm.plugin.sns.ui.SnsUIAction r2 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.e7(r2)
            java.lang.String r3 = r5.o()
            r2.w(r3)
        L72:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            goto Leb
        L76:
            boolean r3 = r8.f159335b
            java.lang.String r6 = "access$2000"
            if (r3 == 0) goto La3
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r4)
            java.lang.String r3 = r2.T
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r4)
            java.lang.String r7 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.R6(r2)
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto La3
            com.tencent.mm.plugin.sns.ui.SnsUIAction r3 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.e7(r2)
            r4 = 1
            r3.f157769s = r4
            com.tencent.mm.plugin.sns.ui.SnsUIAction r2 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.e7(r2)
            int r3 = r8.f159336c
            java.lang.String r4 = r5.o()
            r2.x(r3, r4)
            goto Le8
        La3:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r4)
            java.lang.String r3 = r2.T
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r4)
            java.lang.String r4 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.R6(r2)
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto Ld7
            long r3 = r5.g()
            r6 = 0
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 == 0) goto Ld7
            rg0.j1.i()
            rg0.b0 r3 = rg0.j1.u()
            com.tencent.mm.storage.r2 r3 = r3.d()
            com.tencent.mm.storage.y2 r4 = com.tencent.mm.storage.y2.USERINFO_SNS_RECENT_LIMITED_ID_LONG_SYNC
            long r6 = r5.g()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r3.x(r4, r6)
        Ld7:
            boolean r3 = r5.i()
            if (r3 == 0) goto Le8
            com.tencent.mm.plugin.sns.ui.SnsUIAction r2 = com.tencent.mm.plugin.sns.ui.SnsTimeLineUI.e7(r2)
            java.lang.String r3 = r5.o()
            r2.w(r3)
        Le8:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
        Leb:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.iq.call(java.lang.Object):java.lang.Object");
    }
}
