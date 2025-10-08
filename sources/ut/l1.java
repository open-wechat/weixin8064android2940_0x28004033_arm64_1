package ut;

import java.util.Comparator;

/* loaded from: classes7.dex */
public final class l1 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final l1 f375497d = new l1();

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        if (r6 == tt.h0.f366903h) goto L12;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compare(java.lang.Object r11, java.lang.Object r12) {
        /*
            r10 = this;
            tt.d0 r11 = (tt.d0) r11
            tt.d0 r12 = (tt.d0) r12
            long r0 = r11.f366880a
            long r2 = r12.f366880a
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L11
            java.lang.String r11 = com.tencent.mm.sdk.platformtools.z.f182616a
            r11 = 0
            goto L6d
        L11:
            r4 = 1
            r5 = -1
            tt.h0 r6 = r11.f366881b
            tt.h0 r7 = r12.f366881b
            tt.f0 r8 = r11.f366882c
            tt.f0 r9 = r12.f366882c
            if (r8 != r9) goto L2a
            if (r6 != r7) goto L22
            long r0 = r0 - r2
        L20:
            int r11 = (int) r0
            goto L6d
        L22:
            tt.h0 r11 = tt.h0.f366903h
            if (r6 != r11) goto L28
        L26:
            r11 = r5
            goto L6d
        L28:
            r11 = r4
            goto L6d
        L2a:
            tt.f0 r0 = tt.f0.f366890g
            if (r8 != r0) goto L2f
            goto L26
        L2f:
            if (r9 != r0) goto L32
            goto L28
        L32:
            tt.f0 r0 = tt.f0.f366894n
            if (r8 != r0) goto L37
            goto L26
        L37:
            if (r9 != r0) goto L3a
            goto L28
        L3a:
            tt.h0 r0 = tt.h0.f366903h
            if (r6 != r0) goto L3f
            goto L26
        L3f:
            if (r7 != r0) goto L42
            goto L28
        L42:
            tt.f0 r0 = tt.f0.f366889f
            if (r8 == r0) goto L48
            if (r9 != r0) goto L67
        L48:
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "use removeStateByPkgId() instead push NORMAL info. info1="
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r1 = ", info2="
            r0.append(r1)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "MicroMsg.RoamBackup.TaskStatusService"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r1)
        L67:
            long r0 = r11.f366880a
            long r11 = r12.f366880a
            long r0 = r0 - r11
            goto L20
        L6d:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ut.l1.compare(java.lang.Object, java.lang.Object):int");
    }
}
