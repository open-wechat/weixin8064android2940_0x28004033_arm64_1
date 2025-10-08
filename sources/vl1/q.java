package vl1;

import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class q implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g73.a f384266d;

    public q(g73.a aVar) {
        this.f384266d = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call() {
        /*
            r12 = this;
            java.lang.String r0 = "MicroMsg.CalcWxNewService"
            ph5.p0 r1 = ph5.p0.f327427d
            g73.a r2 = r12.f384266d
            r3 = 0
            xu4.f.p()     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            sn0.f0 r4 = sn0.g0.U0     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            java.lang.String r5 = r2.a()     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            long r6 = r2.f236580a
            com.tencent.mm.storage.i8 r4 = r4.n(r5, r6)     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            if (r4 == 0) goto L4f
            long r8 = r4.getMsgId()     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            r10 = 0
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 != 0) goto L23
            goto L4f
        L23:
            java.util.Map r5 = vl1.a0.f384209a     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            int r8 = r4.getType()     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            java.lang.Object r8 = r5.get(r8)     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            wl1.c r8 = (wl1.c) r8     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            if (r8 != 0) goto L48
            int r8 = r4.getType()     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            int r8 = com.tencent.mm.pluginsdk.model.app.t0.c(r8)     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            java.lang.Object r5 = r5.get(r8)     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            r8 = r5
            wl1.c r8 = (wl1.c) r8     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
        L48:
            if (r8 == 0) goto L4f
            java.util.List r4 = r8.b(r4)     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            goto L50
        L4f:
            r4 = r3
        L50:
            oh5.l r5 = new oh5.l     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            if (r4 != 0) goto L59
            r4 = r1
        L59:
            r5.<init>(r6, r4)     // Catch: java.lang.Throwable -> L5d com.tencent.wcdb.database.SQLiteDatabaseCorruptException -> L93
            goto La3
        L5d:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Cannot scan talker: "
            r5.<init>(r6)
            java.lang.String r6 = r2.a()
            r5.append(r6)
            java.lang.String r6 = " msgId "
            r5.append(r6)
            long r6 = r2.f236580a
            r5.append(r6)
            java.lang.String r2 = ": "
            r5.append(r2)
            java.lang.String r2 = r4.getMessage()
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r3)
            oh5.l r5 = new oh5.l
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            r5.<init>(r0, r1)
            goto La3
        L93:
            java.lang.String r4 = "getIndicesByMsgInfo Dirty, DB Corrupt"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r3)
            oh5.l r5 = new oh5.l
            long r2 = r2.f236580a
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r5.<init>(r0, r1)
        La3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vl1.q.call():java.lang.Object");
    }
}
