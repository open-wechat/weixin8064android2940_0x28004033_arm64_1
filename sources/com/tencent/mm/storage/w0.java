package com.tencent.mm.storage;

/* loaded from: classes6.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f183849d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(x0 x0Var) {
        super(0);
        this.f183849d = x0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r11 = this;
            long r0 = com.tencent.mm.sdk.platformtools.x8.i1()
            r2 = 2592000(0x278d00, float:3.632166E-39)
            long r2 = (long) r2
            long r0 = r0 - r2
            com.tencent.mm.storage.x0 r2 = r11.f183849d
            r2.getClass()
            lt4.i0 r3 = gl.i1.f249988o
            r3.getClass()
            lt4.a r4 = gl.i1.f249990q
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            lt4.h0 r4 = r4.x(r5)
            boolean r5 = r3 instanceof lt4.v
            if (r5 != 0) goto L99
            java.lang.String r3 = r3.c()
            lt4.e r4 = (lt4.e) r4
            java.lang.String r5 = r4.c()
            java.lang.String[] r4 = r4.e()
            java.lang.String r6 = "table"
            kotlin.jvm.internal.o.g(r3, r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "deleteLastModifiedEarlierThan, sql: "
            r6.<init>(r7)
            r7 = 0
            if (r5 == 0) goto L54
            boolean r8 = wk5.n0.K(r5)
            r8 = r8 ^ 1
            if (r8 == 0) goto L49
            r8 = r5
            goto L4a
        L49:
            r8 = r7
        L4a:
            if (r8 == 0) goto L54
            java.lang.String r8 = " WHERE "
            java.lang.String r8 = r8.concat(r5)
            if (r8 != 0) goto L56
        L54:
            java.lang.String r8 = ""
        L56:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "DELETE FROM "
            r9.<init>(r10)
            r9.append(r3)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r6.append(r8)
            java.lang.String r8 = ", timeMs: "
            r6.append(r8)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            java.lang.String r1 = "MicroMsg.BizScreenshotInfoStorage"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r7)
            ht4.i0 r0 = r2.f183883d
            if (r0 == 0) goto L84
            int r0 = r0.delete(r3, r5, r4)
            goto L85
        L84:
            r0 = -1
        L85:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "deleteAllExpired, deleteCount: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r7)
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        L99:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Not support multi table delete"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.w0.invoke():java.lang.Object");
    }
}
