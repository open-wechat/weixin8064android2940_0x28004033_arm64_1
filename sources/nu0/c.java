package nu0;

/* loaded from: classes8.dex */
public abstract class c {
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object a(java.io.InputStream r6) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "Read close exception:"
            java.lang.String r1 = "MicroMsg.ObjectUtil"
            java.lang.String r2 = "Read exception:"
            r3 = 0
            if (r6 == 0) goto L7e
            java.io.ObjectInputStream r4 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            java.lang.Object r6 = r4.readObject()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r4.close()     // Catch: java.lang.Exception -> L16
            goto L2a
        L16:
            r2 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r0)
            java.lang.String r0 = r2.getMessage()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r1, r0, r3)
        L2a:
            r3 = r6
            goto L7e
        L2c:
            r6 = move-exception
            goto L63
        L2e:
            r6 = move-exception
            goto L35
        L30:
            r6 = move-exception
            r4 = r3
            goto L63
        L33:
            r6 = move-exception
            r4 = r3
        L35:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2c
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Throwable -> L2c
            r5.append(r6)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r6 = r5.toString()     // Catch: java.lang.Throwable -> L2c
            com.tencent.mm.sdk.platformtools.m2.s(r1, r6, r3)     // Catch: java.lang.Throwable -> L2c
            if (r4 == 0) goto L7e
            r4.close()     // Catch: java.lang.Exception -> L4e
            goto L7e
        L4e:
            r6 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            java.lang.String r6 = r6.getMessage()
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r1, r6, r3)
            goto L7e
        L63:
            if (r4 == 0) goto L7d
            r4.close()     // Catch: java.lang.Exception -> L69
            goto L7d
        L69:
            r2 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r0)
            java.lang.String r0 = r2.getMessage()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r1, r0, r3)
        L7d:
            throw r6
        L7e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: nu0.c.a(java.io.InputStream):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(java.io.Serializable r5, java.io.OutputStream r6) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "Write close exception:"
            java.lang.String r1 = "MicroMsg.ObjectUtil"
            java.lang.String r2 = "Write exception:"
            if (r5 == 0) goto L73
            if (r6 == 0) goto L73
            r3 = 0
            java.io.ObjectOutputStream r4 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L36
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L36
            r4.writeObject(r5)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            r4.flush()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            r4.close()     // Catch: java.lang.Exception -> L1a
            goto L73
        L1a:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r0)
        L20:
            java.lang.String r5 = r5.getMessage()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r1, r5, r3)
            goto L73
        L2f:
            r5 = move-exception
            goto L58
        L31:
            r5 = move-exception
            goto L38
        L33:
            r5 = move-exception
            r4 = r3
            goto L58
        L36:
            r5 = move-exception
            r4 = r3
        L38:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2f
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L2f
            r6.append(r5)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Throwable -> L2f
            com.tencent.mm.sdk.platformtools.m2.s(r1, r5, r3)     // Catch: java.lang.Throwable -> L2f
            if (r4 == 0) goto L73
            r4.close()     // Catch: java.lang.Exception -> L51
            goto L73
        L51:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r0)
            goto L20
        L58:
            if (r4 == 0) goto L72
            r4.close()     // Catch: java.lang.Exception -> L5e
            goto L72
        L5e:
            r6 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            java.lang.String r6 = r6.getMessage()
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r1, r6, r3)
        L72:
            throw r5
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nu0.c.b(java.io.Serializable, java.io.OutputStream):void");
    }
}
