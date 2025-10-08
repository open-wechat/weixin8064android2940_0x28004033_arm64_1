package com.tencent.mm.plugin.finder.assist;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class u8 {

    /* renamed from: a */
    public static final u8 f97112a = new u8();

    /* renamed from: b */
    public static final ArrayList f97113b = new ArrayList();

    /* renamed from: c */
    public static String f97114c = "";

    /* renamed from: d */
    public static final long f97115d = 1552;

    /* JADX WARN: Removed duplicated region for block: B:75:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(com.tencent.mm.plugin.finder.assist.u8 r7, java.lang.String r8, com.tencent.mm.protobuf.g r9, boolean r10, boolean r11, int r12, java.lang.Object r13) {
        /*
            r13 = r12 & 2
            r0 = 0
            if (r13 == 0) goto L6
            r9 = r0
        L6:
            r13 = r12 & 4
            r1 = 0
            if (r13 == 0) goto Lc
            r10 = r1
        Lc:
            r12 = r12 & 8
            if (r12 == 0) goto L11
            r11 = r1
        L11:
            java.lang.String r12 = "tag, stage:"
            monitor-enter(r7)
            java.lang.String r13 = "stage"
            kotlin.jvm.internal.o.g(r8, r13)     // Catch: java.lang.Throwable -> Lc3
            r13 = 2
            r2 = 3
            r3 = 1
            if (r10 == 0) goto L26
            com.tencent.mm.plugin.finder.assist.s8.f97066b = r1     // Catch: java.lang.Throwable -> Lc3
            java.util.ArrayList r4 = com.tencent.mm.plugin.finder.assist.u8.f97113b     // Catch: java.lang.Throwable -> Lc3
            r4.clear()     // Catch: java.lang.Throwable -> Lc3
            goto L59
        L26:
            java.util.ArrayList r4 = com.tencent.mm.plugin.finder.assist.u8.f97113b     // Catch: java.lang.Throwable -> Lc3
            boolean r5 = r4.isEmpty()     // Catch: java.lang.Throwable -> Lc3
            if (r5 != 0) goto Lc1
            java.lang.Object r5 = ph5.n0.X(r4)     // Catch: java.lang.Throwable -> Lc3
            wq4.m06 r5 = (wq4.m06) r5     // Catch: java.lang.Throwable -> Lc3
            if (r5 == 0) goto L40
            int r5 = r5.getInteger(r2)     // Catch: java.lang.Throwable -> Lc3
            com.tencent.mm.plugin.finder.assist.w8 r6 = com.tencent.mm.plugin.finder.assist.y8.f97209a     // Catch: java.lang.Throwable -> Lc3
            if (r5 != r3) goto L40
            r5 = r3
            goto L41
        L40:
            r5 = r1
        L41:
            if (r5 == 0) goto Lc1
            java.lang.Object r4 = ph5.n0.i0(r4)     // Catch: java.lang.Throwable -> Lc3
            wq4.m06 r4 = (wq4.m06) r4     // Catch: java.lang.Throwable -> Lc3
            if (r4 == 0) goto L55
            int r4 = r4.getInteger(r2)     // Catch: java.lang.Throwable -> Lc3
            com.tencent.mm.plugin.finder.assist.w8 r5 = com.tencent.mm.plugin.finder.assist.y8.f97209a     // Catch: java.lang.Throwable -> Lc3
            if (r4 != r13) goto L55
            r4 = r3
            goto L56
        L55:
            r4 = r1
        L56:
            if (r4 == 0) goto L59
            goto Lc1
        L59:
            wq4.m06 r4 = new wq4.m06     // Catch: java.lang.Throwable -> Lc3
            r4.<init>()     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r5 = ""
            r4.set(r1, r5)     // Catch: java.lang.Throwable -> Lc3
            r4.set(r3, r8)     // Catch: java.lang.Throwable -> Lc3
            long r5 = nt0.kc.a()     // Catch: java.lang.Throwable -> Lc3
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> Lc3
            r4.set(r13, r5)     // Catch: java.lang.Throwable -> Lc3
            if (r10 == 0) goto L77
            com.tencent.mm.plugin.finder.assist.w8 r13 = com.tencent.mm.plugin.finder.assist.y8.f97209a     // Catch: java.lang.Throwable -> Lc3
            r13 = r3
            goto L7d
        L77:
            if (r11 == 0) goto L7c
            com.tencent.mm.plugin.finder.assist.w8 r3 = com.tencent.mm.plugin.finder.assist.y8.f97209a     // Catch: java.lang.Throwable -> Lc3
            goto L7d
        L7c:
            r13 = r1
        L7d:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch: java.lang.Throwable -> Lc3
            r4.set(r2, r13)     // Catch: java.lang.Throwable -> Lc3
            r13 = 4
            r4.set(r13, r9)     // Catch: java.lang.Throwable -> Lc3
            com.tencent.mm.plugin.finder.assist.s8 r9 = com.tencent.mm.plugin.finder.assist.s8.f97065a     // Catch: java.lang.Throwable -> Lc3
            r9.a(r4)     // Catch: java.lang.Throwable -> Lc3
            java.util.ArrayList r9 = com.tencent.mm.plugin.finder.assist.u8.f97113b     // Catch: java.lang.Throwable -> Lc3
            r9.add(r4)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r9 = "Finder.LiveAnchorFlowStats"
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc3
            r13.<init>(r12)     // Catch: java.lang.Throwable -> Lc3
            r13.append(r8)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r8 = ", isStart:"
            r13.append(r8)     // Catch: java.lang.Throwable -> Lc3
            r13.append(r10)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r8 = ", isEnd:"
            r13.append(r8)     // Catch: java.lang.Throwable -> Lc3
            r13.append(r11)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r8 = r13.toString()     // Catch: java.lang.Throwable -> Lc3
            com.tencent.mm.sdk.platformtools.m2.j(r9, r8, r0)     // Catch: java.lang.Throwable -> Lc3
            if (r11 == 0) goto Lbf
            rd5.u0 r8 = rd5.t0.f344539d     // Catch: java.lang.Throwable -> Lc3
            com.tencent.mm.plugin.finder.assist.t8 r9 = com.tencent.mm.plugin.finder.assist.t8.f97084d     // Catch: java.lang.Throwable -> Lc3
            long r10 = (long) r1     // Catch: java.lang.Throwable -> Lc3
            rd5.t0 r8 = (rd5.t0) r8     // Catch: java.lang.Throwable -> Lc3
            r8.j(r9, r10)     // Catch: java.lang.Throwable -> Lc3
        Lbf:
            monitor-exit(r7)
            goto Lc2
        Lc1:
            monitor-exit(r7)
        Lc2:
            return
        Lc3:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.u8.c(com.tencent.mm.plugin.finder.assist.u8, java.lang.String, com.tencent.mm.protobuf.g, boolean, boolean, int, java.lang.Object):void");
    }

    public final void a() {
        s8.f97066b = 0;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(f97115d, 1123L);
    }

    public final void b() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(f97115d, 61L);
    }
}
