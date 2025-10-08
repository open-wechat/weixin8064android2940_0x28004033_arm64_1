package com.tencent.mm.plugin.sns.statistics;

import java.util.List;

/* loaded from: classes4.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f155261d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(List list) {
        super(0);
        this.f155261d = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke() {
        /*
            r12 = this;
            java.lang.String r0 = "invoke"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion$setMediaSource$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = ""
            r2.<init>(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            java.util.List r5 = r12.f155261d
            java.util.Iterator r6 = r5.iterator()
            r7 = 0
        L1a:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L7a
            java.lang.Object r8 = r6.next()
            pw3.u0 r8 = (pw3.u0) r8
            boolean r9 = r8.f331579o
            java.lang.String r8 = r8.f331565a
            if (r9 != 0) goto L3d
            com.tencent.mm.plugin.sns.statistics.b0 r9 = com.tencent.mm.plugin.sns.statistics.c0.f155083a
            java.lang.String r10 = "path"
            kotlin.jvm.internal.o.f(r8, r10)
            boolean r9 = r9.j(r8)
            if (r9 == 0) goto L3b
            goto L3d
        L3b:
            r9 = 2
            goto L40
        L3d:
            int r7 = r7 + 1
            r9 = 1
        L40:
            java.lang.String r10 = r2.toString()
            boolean r10 = kotlin.jvm.internal.o.b(r10, r3)
            if (r10 == 0) goto L55
            r2.append(r9)
            java.lang.String r8 = rj.k.e(r8)
            r4.append(r8)
            goto L1a
        L55:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "#"
            r10.<init>(r11)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r2.append(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r11)
            java.lang.String r8 = rj.k.e(r8)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r4.append(r8)
            goto L1a
        L7a:
            lp1.f r3 = lp1.g.f299044a
            java.lang.String r2 = r2.toString()
            java.lang.String r6 = "toString(...)"
            kotlin.jvm.internal.o.f(r2, r6)
            java.lang.String r8 = "SnsPublishProcess"
            java.lang.String r9 = "mediaSource_"
            r3.i(r8, r9, r2)
            java.lang.String r2 = "endSessionShotMedia"
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r3.i(r8, r2, r7)
            int r2 = r5.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r5 = "endSessionMedia"
            r3.i(r8, r5, r2)
            java.lang.String r2 = r4.toString()
            kotlin.jvm.internal.o.f(r2, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.statistics.z.invoke():java.lang.Object");
    }
}
