package vl1;

import java.util.concurrent.ArrayBlockingQueue;

/* loaded from: classes10.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xl1.i f384238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayBlockingQueue f384239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayBlockingQueue f384240f;

    public h0(xl1.i iVar, ArrayBlockingQueue arrayBlockingQueue, ArrayBlockingQueue arrayBlockingQueue2) {
        this.f384238d = iVar;
        this.f384239e = arrayBlockingQueue;
        this.f384240f = arrayBlockingQueue2;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r20 = this;
            r1 = r20
            java.lang.String r0 = " written"
            java.lang.String r2 = "MicroMsg.CalcWxUpgraders"
            xl1.i r3 = r1.f384238d
            com.tencent.wcdb.database.SQLiteDatabase r4 = r3.K1()
            java.lang.String r5 = "UPDATE WxFileIndex3 SET flags = flags | 0x01 WHERE msgId = ? AND username = ?"
            r7 = 0
            r9 = 0
            r10 = 0
        L12:
            r11 = 0
            r12 = 7
            java.util.concurrent.ArrayBlockingQueue r13 = r1.f384239e     // Catch: java.lang.Throwable -> La5 java.lang.InterruptedException -> La7
            java.lang.Object r13 = r13.take()     // Catch: java.lang.Throwable -> La5 java.lang.InterruptedException -> La7
            vl1.g0 r13 = (vl1.g0) r13     // Catch: java.lang.Throwable -> La5 java.lang.InterruptedException -> La7
            java.lang.String r14 = r13.f384234a     // Catch: java.lang.InterruptedException -> La0 java.lang.Throwable -> La5
            int r14 = r14.length()     // Catch: java.lang.Throwable -> La5 java.lang.InterruptedException -> La7
            r15 = 1
            if (r14 != 0) goto L27
            r14 = r15
            goto L28
        L27:
            r14 = 0
        L28:
            r16 = r7
            if (r14 == 0) goto L67
            long r6 = r13.f384236c     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            r3.C3(r12, r6)     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            long r6 = r13.f384235b     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            r18 = 1
            int r6 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
            if (r6 != 0) goto L67
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            r5.<init>()     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            java.lang.String r6 = "Done write thread, "
            r5.append(r6)     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            r5.append(r9)     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            r5.append(r0)     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            java.lang.String r5 = r5.toString()     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r11)     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            if (r10 == 0) goto L5c
            r4.setTransactionSuccessful()     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            r4.endTransaction()     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
        L5c:
            boolean r0 = r4.inTransaction()
            if (r0 == 0) goto Lce
        L62:
            r4.endTransaction()
            goto Lce
        L67:
            int r9 = r9 + 1
            if (r10 != 0) goto L6f
            r4.beginTransaction()     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            r10 = r15
        L6f:
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            long r7 = r13.f384235b     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            r8 = 0
            r6[r8] = r7     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            java.lang.String r7 = r13.f384234a     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            r6[r15] = r7     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            r4.execSQL(r5, r6)     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            long r6 = r13.f384236c     // Catch: java.lang.InterruptedException -> La2 java.lang.Throwable -> La5
            java.util.concurrent.ArrayBlockingQueue r14 = r1.f384240f     // Catch: java.lang.InterruptedException -> L9e java.lang.Throwable -> La5
            r14.put(r13)     // Catch: java.lang.InterruptedException -> L9e java.lang.Throwable -> La5
            r13 = r9 & 31
            if (r13 != 0) goto L9b
            java.lang.Long r10 = java.lang.Long.valueOf(r6)     // Catch: java.lang.InterruptedException -> L9e java.lang.Throwable -> La5
            r3.C3(r12, r10)     // Catch: java.lang.InterruptedException -> L9e java.lang.Throwable -> La5
            r4.setTransactionSuccessful()     // Catch: java.lang.InterruptedException -> L9e java.lang.Throwable -> La5
            r4.endTransaction()     // Catch: java.lang.InterruptedException -> L9e java.lang.Throwable -> La5
            r10 = r8
        L9b:
            r7 = r6
            goto L12
        L9e:
            r7 = r6
            goto La9
        La0:
            r16 = r7
        La2:
            r7 = r16
            goto La9
        La5:
            r0 = move-exception
            goto Lcf
        La7:
            r16 = r7
        La9:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La5
            r5.<init>()     // Catch: java.lang.Throwable -> La5
            java.lang.String r6 = "Thread interrupted, "
            r5.append(r6)     // Catch: java.lang.Throwable -> La5
            r5.append(r9)     // Catch: java.lang.Throwable -> La5
            r5.append(r0)     // Catch: java.lang.Throwable -> La5
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> La5
            com.tencent.mm.sdk.platformtools.m2.s(r2, r0, r11)     // Catch: java.lang.Throwable -> La5
            java.lang.Long r0 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> La5
            r3.C3(r12, r0)     // Catch: java.lang.Throwable -> La5
            boolean r0 = r4.inTransaction()
            if (r0 == 0) goto Lce
            goto L62
        Lce:
            return
        Lcf:
            boolean r2 = r4.inTransaction()
            if (r2 == 0) goto Ld8
            r4.endTransaction()
        Ld8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vl1.h0.run():void");
    }
}
