package nb0;

import bv4.w;

@cv4.b
/* loaded from: classes7.dex */
public class o extends w implements ob0.n {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String aa(java.lang.String r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nb0.o.aa(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList da() {
        /*
            r15 = this;
            java.lang.Class<r53.i3> r0 = r53.i3.class
            wg0.a r1 = rg0.j1.s(r0)
            r53.i3 r1 = (r53.i3) r1
            com.tencent.mm.plugin.messenger.foundation.u1 r1 = (com.tencent.mm.plugin.messenger.foundation.u1) r1
            com.tencent.mm.storage.k8 r1 = r1.Ka()
            r1.getClass()
            r2 = 0
            r3 = 0
            r4 = 1
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r5.<init>()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            xu4.a0 r6 = r1.f183579r     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.String r7 = "message"
            r8 = 0
            java.lang.String r9 = "createTime>=? AND type IN (436207665,419430449)"
            java.lang.String[] r10 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            long r11 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r13 = 86400000(0x5265c00, double:4.2687272E-316)
            long r11 = r11 - r13
            java.lang.String r1 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r10[r3] = r1     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r11 = 0
            r12 = 0
            java.lang.String r13 = "createTime ASC"
            r14 = 2
            android.database.Cursor r1 = r6.k(r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
        L39:
            boolean r6 = r1.moveToNext()     // Catch: java.lang.Exception -> L4f java.lang.Throwable -> Lcd
            if (r6 == 0) goto L4b
            com.tencent.mm.storage.i8 r6 = new com.tencent.mm.storage.i8     // Catch: java.lang.Exception -> L4f java.lang.Throwable -> Lcd
            r6.<init>()     // Catch: java.lang.Exception -> L4f java.lang.Throwable -> Lcd
            r6.convertFrom(r1)     // Catch: java.lang.Exception -> L4f java.lang.Throwable -> Lcd
            r5.add(r6)     // Catch: java.lang.Exception -> L4f java.lang.Throwable -> Lcd
            goto L39
        L4b:
            r1.close()
            goto L6c
        L4f:
            r5 = move-exception
            goto L57
        L51:
            r0 = move-exception
            goto Lcf
        L54:
            r1 = move-exception
            r5 = r1
            r1 = r2
        L57:
            java.lang.String r6 = "MicroMsg.MsgInfoStorage"
            java.lang.String r7 = "getLastDayC2CMsgByTalker error: %s"
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r8 = r5.getMessage()     // Catch: java.lang.Throwable -> Lcd
            r4[r3] = r8     // Catch: java.lang.Throwable -> Lcd
            com.tencent.mm.sdk.platformtools.m2.n(r6, r5, r7, r4)     // Catch: java.lang.Throwable -> Lcd
            if (r1 == 0) goto L6b
            r1.close()
        L6b:
            r5 = r2
        L6c:
            if (r5 == 0) goto Lcc
            int r1 = r5.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "MicroMsg.WalletConvDelCheckLogic"
            java.lang.String r3 = "checkGetUnProcessorWalletConversation, msgInfoList size: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.Iterator r2 = r5.iterator()
        L8a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Lc4
            java.lang.Object r3 = r2.next()
            com.tencent.mm.storage.i8 r3 = (com.tencent.mm.storage.i8) r3
            java.lang.String r4 = r3.V0()
            boolean r4 = r1.contains(r4)
            if (r4 != 0) goto L8a
            wg0.a r4 = rg0.j1.s(r0)
            r53.i3 r4 = (r53.i3) r4
            com.tencent.mm.plugin.messenger.foundation.u1 r4 = (com.tencent.mm.plugin.messenger.foundation.u1) r4
            com.tencent.mm.storage.q3 r4 = r4.ga()
            java.lang.String r5 = r3.V0()
            com.tencent.mm.storage.p3 r4 = r4.p(r5)
            if (r4 == 0) goto L8a
            boolean r4 = mq4.w.a(r3)
            if (r4 == 0) goto L8a
            java.lang.String r3 = r3.V0()
            r1.add(r3)
            goto L8a
        Lc4:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.addAll(r1)
        Lcc:
            return r2
        Lcd:
            r0 = move-exception
            r2 = r1
        Lcf:
            if (r2 == 0) goto Ld4
            r2.close()
        Ld4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nb0.o.da():java.util.ArrayList");
    }
}
