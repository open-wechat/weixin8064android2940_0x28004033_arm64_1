package b02;

/* loaded from: classes9.dex */
public class f extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public int f10552n;

    /* renamed from: o, reason: collision with root package name */
    public final long f10553o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ i f10554p;

    public f(i iVar, long j16, b bVar) {
        this.f10554p = iVar;
        this.f10553o = j16;
    }

    @Override // fs2.c
    public String getName() {
        return "InsertFavItemTask";
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    @Override // fs2.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean i() throws java.lang.Exception {
        /*
            r8 = this;
            b02.i r0 = r8.f10554p
            ht4.i0 r1 = r0.f10561i
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L10
            java.lang.String r0 = "MicroMsg.FTS.FTS5SearchFavoriteLogic"
            java.lang.String r1 = "InsertFavItemTask: fav db is null"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r3)
            return r2
        L10:
            long r4 = r8.f10553o
            java.lang.String r6 = java.lang.String.valueOf(r4)
            java.lang.String[] r6 = new java.lang.String[]{r6}
            java.lang.String r7 = "SELECT localId, type, updateTime, fromUser, favProto, tagProto FROM FavItemInfo WHERE localId = ? AND flag <> -1;"
            android.database.Cursor r1 = xu4.b.c(r1, r7, r6)
            boolean r6 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            if (r6 == 0) goto L52
            b02.e r6 = new b02.e     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            r6.<init>(r0, r3)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            r6.a(r1)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            r1.close()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c
            boolean r1 = b02.i.j(r6)     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L5f
            if (r1 == 0) goto L38
            return r2
        L38:
            b02.a r1 = r0.f10560h     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L5f
            r1.h()     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L5f
            b02.a r1 = r0.f10560h     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L5f
            int[] r7 = es2.d.f223655b     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L5f
            r1.A(r7, r4)     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L5f
            int r1 = b02.i.k(r0, r6)     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L5f
            r8.f10552n = r1     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L5f
            b02.a r0 = r0.f10560h     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L5f
            r0.j()     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L5f
            goto L53
        L50:
            r0 = move-exception
            goto L5e
        L52:
            r3 = r1
        L53:
            if (r3 == 0) goto L58
            r3.close()
        L58:
            return r2
        L59:
            r0 = move-exception
            r3 = r1
            goto L60
        L5c:
            r0 = move-exception
            r3 = r1
        L5e:
            throw r0     // Catch: java.lang.Throwable -> L5f
        L5f:
            r0 = move-exception
        L60:
            if (r3 == 0) goto L65
            r3.close()
        L65:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b02.f.i():boolean");
    }

    @Override // fs2.c
    public String j() {
        return String.format("{favItemId: %d transactionCount: %d}", Long.valueOf(this.f10553o), Integer.valueOf(this.f10552n));
    }
}
