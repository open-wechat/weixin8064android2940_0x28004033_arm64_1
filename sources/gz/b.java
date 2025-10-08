package gz;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f257062d;

    public b(d dVar, String str) {
        this.f257062d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.Class<com.tencent.mm.feature.emoji.b0> r0 = com.tencent.mm.feature.emoji.b0.class
            bv4.m r1 = bv4.n0.c(r0)
            com.tencent.mm.feature.emoji.b0 r1 = (com.tencent.mm.feature.emoji.b0) r1
            r1.getClass()
            com.tencent.mm.storage.r4 r1 = com.tencent.mm.storage.r4.f()
            uu4.k r1 = r1.a()
            r1.getClass()
            java.lang.String r2 = r12.f257062d
            boolean r3 = ru1.m.p(r2)
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L9e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "274544"
            r3.<init>(r6)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            r6 = 0
            android.content.SharedPreferences r8 = r1.f376135e
            long r6 = r8.getLong(r3, r6)
            long r8 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r6
            r6 = 86400000(0x5265c00, double:4.2687272E-316)
            int r3 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            r6 = 1
            if (r3 < 0) goto L45
        L43:
            r5 = r6
            goto L9e
        L45:
            boolean r3 = ru1.m.p(r2)
            if (r3 == 0) goto L93
            java.lang.String r3 = "desc"
            java.lang.String r7 = "EmojiInfoDesc"
            java.lang.String r10 = "groupId"
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r7, r10}
            java.lang.String r7 = "select %s from %s where %s=?"
            java.lang.String r3 = java.lang.String.format(r7, r3)
            java.lang.String[] r7 = new java.lang.String[]{r2}
            ht4.i0 r1 = r1.f376134d     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            r10 = 2
            android.database.Cursor r1 = r1.a(r3, r7, r10)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            if (r1 == 0) goto L72
            boolean r3 = r1.moveToFirst()     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L8b
            if (r3 == 0) goto L72
            r3 = r6
            goto L73
        L70:
            r3 = move-exception
            goto L7b
        L72:
            r3 = r5
        L73:
            if (r1 == 0) goto L94
            goto L87
        L76:
            r0 = move-exception
            goto L8d
        L78:
            r1 = move-exception
            r3 = r1
            r1 = r4
        L7b:
            java.lang.String r7 = "MicroMsg.emoji.EmojiInfoDescStorage"
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L8b
            com.tencent.mm.sdk.platformtools.m2.s(r7, r3, r4)     // Catch: java.lang.Throwable -> L8b
            if (r1 == 0) goto L93
            r3 = r5
        L87:
            r1.close()
            goto L94
        L8b:
            r0 = move-exception
            r4 = r1
        L8d:
            if (r4 == 0) goto L92
            r4.close()
        L92:
            throw r0
        L93:
            r3 = r5
        L94:
            if (r3 != 0) goto L9e
            r10 = 3600000(0x36ee80, double:1.7786363E-317)
            int r1 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r1 < 0) goto L9e
            goto L43
        L9e:
            if (r5 == 0) goto Lc9
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.feature.emoji.b0 r0 = (com.tencent.mm.feature.emoji.b0) r0
            cu1.h r0 = r0.ma()
            r0.getClass()
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r0 == 0) goto Lbb
            java.lang.String r0 = "MicroMsg.emoji.EmojiMgrImpl"
            java.lang.String r1 = "doSceneGetEmotionDesc get emotion desc faild."
            com.tencent.mm.sdk.platformtools.m2.s(r0, r1, r4)
            goto Lc9
        Lbb:
            du1.p r0 = new du1.p
            r0.<init>(r2)
            rg0.y r1 = rg0.j1.n()
            com.tencent.mm.modelbase.s1 r1 = r1.f345592b
            r1.g(r0)
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gz.b.run():void");
    }
}
