package bj1;

import java.io.Serializable;

/* loaded from: classes10.dex */
public abstract class a implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public long f16425d;

    /* renamed from: e, reason: collision with root package name */
    public String f16426e;

    /* renamed from: f, reason: collision with root package name */
    public int f16427f;

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x003b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:19:0x003b */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static bj1.a b(byte[] r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bj1.a.b(byte[]):bj1.a");
    }

    public abstract byte[] a();

    /* JADX WARN: Removed duplicated region for block: B:61:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] c() throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "MicroMsg.exdevice.Util"
            java.lang.String r2 = "object2bytes IOException:"
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            r4 = 0
            r5 = 0
            java.io.ObjectOutputStream r6 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L44
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L44
            r6.writeObject(r10)     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3e
            r6.flush()     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3e
            byte[] r7 = r3.toByteArray()     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3e
            if (r7 != 0) goto L26
            java.lang.String r8 = "object2bytes result is null"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r8, r4)     // Catch: java.io.IOException -> L24 java.lang.Throwable -> L3b
            goto L26
        L24:
            r8 = move-exception
            goto L48
        L26:
            r6.close()     // Catch: java.io.IOException -> L2a
            goto L30
        L2a:
            r2 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r2, r0, r4)
        L30:
            r3.close()     // Catch: java.io.IOException -> L34
            goto L76
        L34:
            r2 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r2, r0, r3)
            goto L76
        L3b:
            r2 = move-exception
            r4 = r6
            goto L77
        L3e:
            r7 = move-exception
            r8 = r7
            r7 = r4
            goto L48
        L42:
            r2 = move-exception
            goto L77
        L44:
            r6 = move-exception
            r8 = r6
            r6 = r4
            r7 = r6
        L48:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3b
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r2 = r8.getMessage()     // Catch: java.lang.Throwable -> L3b
            r9.append(r2)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r2 = r9.toString()     // Catch: java.lang.Throwable -> L3b
            com.tencent.mm.sdk.platformtools.m2.e(r1, r2, r4)     // Catch: java.lang.Throwable -> L3b
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L3b
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r0, r2)     // Catch: java.lang.Throwable -> L3b
            if (r6 == 0) goto L6c
            r6.close()     // Catch: java.io.IOException -> L66
            goto L6c
        L66:
            r2 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r2, r0, r4)
        L6c:
            r3.close()     // Catch: java.io.IOException -> L70
            goto L76
        L70:
            r2 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r2, r0, r3)
        L76:
            return r7
        L77:
            if (r4 == 0) goto L83
            r4.close()     // Catch: java.io.IOException -> L7d
            goto L83
        L7d:
            r4 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r4, r0, r6)
        L83:
            r3.close()     // Catch: java.io.IOException -> L87
            goto L8d
        L87:
            r3 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r3, r0, r4)
        L8d:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: bj1.a.c():byte[]");
    }
}
