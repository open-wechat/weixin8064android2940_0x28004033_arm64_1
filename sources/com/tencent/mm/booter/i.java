package com.tencent.mm.booter;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes11.dex */
public class i implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CoreService f60485d;

    public i(CoreService coreService) {
        this.f60485d = coreService;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    @Override // com.tencent.mm.sdk.platformtools.d4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTimerExpired() {
        /*
            r12 = this;
            com.tencent.mm.booter.CoreService r0 = r12.f60485d
            yy0.j0 r1 = r0.f60341t
            long r2 = r1.f440427a
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r4 = r4 - r2
            r2 = 180000(0x2bf20, double:8.8932E-319)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 >= 0) goto L4c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "frequency limited, last="
            r2.<init>(r6)
            long r6 = r1.f440427a
            r2.append(r6)
            java.lang.String r6 = ", cur="
            r2.append(r6)
            long r6 = android.os.SystemClock.elapsedRealtime()
            r2.append(r6)
            java.lang.String r6 = ", retries="
            r2.append(r6)
            int r6 = r1.f440428b
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            java.lang.String r6 = "MicroMsg.FrequncyLimiter"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r4)
            int r2 = r1.f440428b
            if (r2 > 0) goto L48
            r1 = r3
            goto L56
        L48:
            int r2 = r2 - r5
            r1.f440428b = r2
            goto L4f
        L4c:
            r2 = 3
            r1.f440428b = r2
        L4f:
            long r6 = android.os.SystemClock.elapsedRealtime()
            r1.f440427a = r6
            r1 = r5
        L56:
            java.lang.String r2 = "MicroMsg.CoreService"
            if (r1 != 0) goto L60
            java.lang.String r1 = "setNetworkAvailable checker frequency limited"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r1, r4)
            goto L76
        L60:
            com.tencent.mm.booter.m r1 = new com.tencent.mm.booter.m
            com.tencent.mm.booter.CoreService r7 = r12.f60485d
            r8 = 1
            r9 = 0
            r10 = 0
            r11 = 0
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11)
            boolean r1 = r1.b()
            if (r1 == 0) goto L73
            goto L76
        L73:
            com.tencent.mm.booter.CoreService.f(r5, r4)
        L76:
            long r6 = r0.f60337p
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            long r6 = r0.f60339r
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            long r6 = java.lang.System.currentTimeMillis()
            long r8 = r0.f60338q
            long r6 = r6 - r8
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r4, r6}
            java.lang.String r4 = "setNetworkAvailable finish lockCount:%d delayCount:%d delayDur:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r1)
            r1 = 0
            r0.f60337p = r1
            r0.f60339r = r1
            r0.f60338q = r1
            com.tencent.mm.sdk.platformtools.e4 r0 = new com.tencent.mm.sdk.platformtools.e4
            com.tencent.mm.booter.h r1 = new com.tencent.mm.booter.h
            r1.<init>(r12)
            r0.<init>(r1, r3)
            r1 = 500(0x1f4, double:2.47E-321)
            r0.c(r1, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.booter.i.onTimerExpired():boolean");
    }
}
