package com.tencent.mm.plugin.game;

/* loaded from: classes9.dex */
public class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ vt2.c1 f132197d;

    public r0(p0 p0Var, vt2.c1 c1Var) {
        this.f132197d = c1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x006a A[Catch: Exception -> 0x009b, TryCatch #0 {Exception -> 0x009b, blocks: (B:51:0x002e, B:53:0x003f, B:55:0x0045, B:57:0x004b, B:58:0x004f, B:60:0x0056, B:61:0x006a, B:64:0x0076, B:66:0x007c, B:68:0x0082, B:69:0x0084), top: B:79:0x002e }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r10 = this;
            vv2.l1 r0 = com.tencent.mm.plugin.game.commlib.i.i()
            vt2.c1 r1 = r10.f132197d
            if (r0 == 0) goto Lb1
            vv2.h3 r0 = r0.f386573e
            if (r0 == 0) goto Lb1
            java.lang.String r0 = r0.f386463d
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 == 0) goto L16
            goto Lb1
        L16:
            java.lang.Class<vt2.s1> r0 = vt2.s1.class
            bv4.m r0 = bv4.n0.c(r0)
            vt2.s1 r0 = (vt2.s1) r0
            com.tencent.mm.plugin.game.p1 r0 = (com.tencent.mm.plugin.game.p1) r0
            com.tencent.mm.plugin.game.model.o1 r0 = r0.ga()
            r0.getClass()
            java.lang.String r2 = "MicroMsg.GameMessageStorage"
            vt2.d1 r3 = new vt2.d1
            r3.<init>()
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L9b
            java.lang.String r6 = "select count(*) from GameRawMessage where rawXML like \"%<chatmsg%\" and isRead=0"
            r7 = 0
            java.lang.String[] r8 = new java.lang.String[r7]     // Catch: java.lang.Exception -> L9b
            android.database.Cursor r6 = r0.rawQuery(r6, r8)     // Catch: java.lang.Exception -> L9b
            r8 = 1
            if (r6 == 0) goto L6a
            boolean r9 = r6.moveToFirst()     // Catch: java.lang.Exception -> L9b
            if (r9 == 0) goto L4f
            int r9 = r6.getInt(r7)     // Catch: java.lang.Exception -> L9b
            if (r9 <= 0) goto L4f
            r3.f386061a = r8     // Catch: java.lang.Exception -> L9b
            r3.f386062b = r9     // Catch: java.lang.Exception -> L9b
        L4f:
            r6.close()     // Catch: java.lang.Exception -> L9b
            boolean r6 = r3.f386061a     // Catch: java.lang.Exception -> L9b
            if (r6 == 0) goto L6a
            java.lang.String r0 = "unread logic costtime:%d"
            java.lang.Object[] r6 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> L9b
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L9b
            long r8 = r8 - r4
            java.lang.Long r4 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Exception -> L9b
            r6[r7] = r4     // Catch: java.lang.Exception -> L9b
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r6)     // Catch: java.lang.Exception -> L9b
            goto La9
        L6a:
            java.lang.String r6 = "select count(*) from GameRawMessage where rawXML like \"%<chatmsg%\""
            java.lang.String[] r9 = new java.lang.String[r7]     // Catch: java.lang.Exception -> L9b
            android.database.Cursor r0 = r0.rawQuery(r6, r9)     // Catch: java.lang.Exception -> L9b
            if (r0 != 0) goto L76
            goto La9
        L76:
            boolean r6 = r0.moveToFirst()     // Catch: java.lang.Exception -> L9b
            if (r6 == 0) goto L84
            int r6 = r0.getInt(r7)     // Catch: java.lang.Exception -> L9b
            if (r6 <= 0) goto L84
            r3.f386061a = r8     // Catch: java.lang.Exception -> L9b
        L84:
            r0.close()     // Catch: java.lang.Exception -> L9b
            java.lang.String r0 = "loop logic costtime:%d"
            java.lang.Object[] r6 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> L9b
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L9b
            long r8 = r8 - r4
            java.lang.Long r4 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Exception -> L9b
            r6[r7] = r4     // Catch: java.lang.Exception -> L9b
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r6)     // Catch: java.lang.Exception -> L9b
            goto La9
        L9b:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r4 = "errMsg:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r0)
        La9:
            if (r1 == 0) goto Lb0
            pw2.u r1 = (pw2.u) r1
            r1.a(r3)
        Lb0:
            return
        Lb1:
            if (r1 == 0) goto Lb9
            r0 = 0
            pw2.u r1 = (pw2.u) r1
            r1.a(r0)
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.r0.run():void");
    }
}
