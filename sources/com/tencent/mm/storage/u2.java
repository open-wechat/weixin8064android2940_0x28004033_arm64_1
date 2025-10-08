package com.tencent.mm.storage;

import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class u2 extends com.tencent.mm.sdk.platformtools.u2 {

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.r4 f183809i;

    /* renamed from: j, reason: collision with root package name */
    public final String f183810j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ r2 f183811k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(r2 r2Var, com.tencent.mm.sdk.platformtools.r4 r4Var, String str, String str2, int i16) {
        super(i16);
        this.f183811k = r2Var;
        this.f183809i = r4Var;
        this.f183810j = "SELECT * FROM " + str + " WHERE " + str2 + "=?;";
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b8  */
    @Override // com.tencent.mm.sdk.platformtools.u2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object n(java.lang.Object r7) {
        /*
            r6 = this;
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = com.tencent.mm.storage.r2.f183718s
            long r2 = r0 - r2
            r4 = 300000(0x493e0, double:1.482197E-318)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 1
            if (r2 <= 0) goto L27
            com.tencent.mm.storage.r2.f183718s = r0
            qy1.d r0 = qy1.d.g()
            java.lang.String r1 = "clicfg_confstg_use_mmkv"
            java.lang.String r2 = "1"
            java.lang.String r0 = r0.j(r1, r2, r3, r3)
            java.lang.String r1 = "0"
            boolean r0 = r1.equals(r0)
            r0 = r0 ^ r3
            com.tencent.mm.storage.r2.f183717r = r0
        L27:
            boolean r0 = com.tencent.mm.storage.r2.f183717r
            boolean r1 = r7 instanceof java.lang.Integer
            r2 = 0
            if (r1 == 0) goto L42
            int[] r1 = com.tencent.mm.storage.r2.f183714o
            r4 = r7
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r1 = java.util.Arrays.binarySearch(r1, r4)
            if (r1 < 0) goto L42
            java.lang.Object r1 = r6.t(r7)
            goto L84
        L42:
            if (r0 == 0) goto L77
            java.lang.Object r1 = r6.u(r7)
            if (r1 != 0) goto L85
            java.lang.Object r1 = r6.t(r7)
            if (r1 != 0) goto L51
            goto L52
        L51:
            r3 = r2
        L52:
            com.tencent.mm.storage.r2 r2 = r6.f183811k
            monitor-enter(r2)
            boolean r4 = r7 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L74
            if (r4 == 0) goto L64
            com.tencent.mm.storage.r2 r4 = r6.f183811k     // Catch: java.lang.Throwable -> L74
            java.util.HashMap r4 = r4.f183726i     // Catch: java.lang.Throwable -> L74
            r5 = r7
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch: java.lang.Throwable -> L74
            r4.put(r5, r1)     // Catch: java.lang.Throwable -> L74
            goto L72
        L64:
            boolean r4 = r7 instanceof java.lang.String     // Catch: java.lang.Throwable -> L74
            if (r4 == 0) goto L72
            com.tencent.mm.storage.r2 r4 = r6.f183811k     // Catch: java.lang.Throwable -> L74
            java.util.HashMap r4 = r4.f183727j     // Catch: java.lang.Throwable -> L74
            r5 = r7
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L74
            r4.put(r5, r1)     // Catch: java.lang.Throwable -> L74
        L72:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L74
            goto L85
        L74:
            r7 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L74
            throw r7
        L77:
            java.lang.Object r1 = r6.t(r7)
            if (r1 != 0) goto L84
            java.lang.Object r1 = r6.u(r7)
            if (r1 == 0) goto L84
            goto L85
        L84:
            r3 = r2
        L85:
            if (r3 == 0) goto L8a
            java.lang.String r2 = " {MMKV | "
            goto L8c
        L8a:
            java.lang.String r2 = " {DB | "
        L8c:
            if (r0 == 0) goto L91
            java.lang.String r0 = "MMKV}"
            goto L93
        L91:
            java.lang.String r0 = "DB}"
        L93:
            java.lang.String r0 = r2.concat(r0)
            r2 = 0
            if (r1 != 0) goto Lb8
            java.lang.String r1 = "MicroMsg.ConfigStorage"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "GET: "
            r3.<init>(r4)
            r3.append(r7)
            java.lang.String r7 = " => (DELETED)"
            r3.append(r7)
            r3.append(r0)
            java.lang.String r7 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r2)
            java.lang.Object r7 = com.tencent.mm.storage.r2.f183715p
            return r7
        Lb8:
            java.lang.String r3 = "MicroMsg.ConfigStorage"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "GET: "
            r4.<init>(r5)
            r4.append(r7)
            java.lang.String r7 = " => "
            r4.append(r7)
            r4.append(r1)
            r4.append(r0)
            java.lang.String r7 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r7, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.u2.n(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Float] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object t(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.String r0 = "MicroMsg.ConfigStorage"
            r1 = 0
            r2 = 0
            com.tencent.mm.storage.r2 r3 = r9.f183811k     // Catch: java.lang.RuntimeException -> L77
            xu4.a0 r3 = r3.f183723f     // Catch: java.lang.RuntimeException -> L77
            java.lang.String r4 = r9.f183810j     // Catch: java.lang.RuntimeException -> L77
            r5 = 1
            java.lang.String[] r6 = new java.lang.String[r5]     // Catch: java.lang.RuntimeException -> L77
            java.lang.String r7 = r10.toString()     // Catch: java.lang.RuntimeException -> L77
            r6[r1] = r7     // Catch: java.lang.RuntimeException -> L77
            r7 = 2
            android.database.Cursor r3 = r3.a(r4, r6, r7)     // Catch: java.lang.RuntimeException -> L77
            boolean r4 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L6b
            if (r4 == 0) goto L67
            int r4 = r3.getInt(r5)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r5 = r3.getString(r7)     // Catch: java.lang.Throwable -> L6b
            ql3.f r6 = ql3.f.INSTANCE     // Catch: java.lang.Throwable -> L6b
            r7 = 418(0x1a2, float:5.86E-43)
            r8 = 12
            r6.s(r7, r8)     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r6 = com.tencent.mm.storage.r2.f183715p     // Catch: java.lang.Throwable -> L6b
            if (r5 != r6) goto L35
        L33:
            r5 = r2
            goto L63
        L35:
            switch(r4) {
                case 1: goto L4d;
                case 2: goto L48;
                case 3: goto L63;
                case 4: goto L43;
                case 5: goto L3e;
                case 6: goto L39;
                default: goto L38;
            }
        L38:
            goto L33
        L39:
            java.lang.Double r5 = java.lang.Double.valueOf(r5)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L6b
            goto L63
        L3e:
            java.lang.Float r5 = java.lang.Float.valueOf(r5)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L6b
            goto L63
        L43:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L6b
            goto L63
        L48:
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L6b
            goto L63
        L4d:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L6b
            goto L63
        L52:
            r4 = move-exception
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L6b
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.c4.c(r4)     // Catch: java.lang.Throwable -> L6b
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> L6b
            java.lang.String r5 = "exception:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r5, r4)     // Catch: java.lang.Throwable -> L6b
            goto L33
        L63:
            r3.close()     // Catch: java.lang.RuntimeException -> L77
            return r5
        L67:
            r3.close()     // Catch: java.lang.RuntimeException -> L77
            return r2
        L6b:
            r4 = move-exception
            if (r3 == 0) goto L76
            r3.close()     // Catch: java.lang.Throwable -> L72
            goto L76
        L72:
            r3 = move-exception
            r4.addSuppressed(r3)     // Catch: java.lang.RuntimeException -> L77
        L76:
            throw r4     // Catch: java.lang.RuntimeException -> L77
        L77:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Failed to query UserInfo, id: "
            r4.<init>(r5)
            r4.append(r10)
            java.lang.String r10 = r4.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r3, r10, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.u2.t(java.lang.Object):java.lang.Object");
    }

    public final Object u(Object obj) {
        String string = obj.toString();
        byte[] bArrJ = this.f183809i.j(string);
        if (bArrJ != null) {
            ql3.f.INSTANCE.s(418, 11);
        }
        if (bArrJ != null) {
            if (bArrJ.length == 0) {
                return r2.f183715p;
            }
            try {
                boolean z16 = true;
                switch (bArrJ[0]) {
                    case 1:
                        return Integer.valueOf(ByteBuffer.wrap(bArrJ, 1, 4).getInt());
                    case 2:
                        return Long.valueOf(ByteBuffer.wrap(bArrJ, 1, 8).getLong());
                    case 3:
                        return new String(bArrJ, 1, bArrJ.length - 1);
                    case 4:
                        if (bArrJ[1] == 0) {
                            z16 = false;
                        }
                        return Boolean.valueOf(z16);
                    case 5:
                        return Float.valueOf(ByteBuffer.wrap(bArrJ, 1, 4).getFloat());
                    case 6:
                        return Double.valueOf(ByteBuffer.wrap(bArrJ, 1, 8).getDouble());
                    default:
                        throw new NumberFormatException("Invalid type");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigStorage", "Unable to parse value, key: %s, type: %d, message: %s", string, Byte.valueOf(bArrJ[0]), e16.getMessage());
            }
        }
        return null;
    }
}
