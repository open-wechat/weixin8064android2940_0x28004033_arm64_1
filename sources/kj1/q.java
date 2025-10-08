package kj1;

/* loaded from: classes7.dex */
public class q implements Runnable {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0032 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0038 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r7 = this;
            java.lang.String r0 = "MicroMsg.HotWordSearchUtil"
            r1 = 0
            java.lang.String r2 = kj1.v.e(r1)     // Catch: java.lang.Exception -> L3b
            r3 = r1
        L8:
            r4 = 3
            if (r3 >= r4) goto L43
            int r4 = kj1.v.g(r2)     // Catch: java.lang.Exception -> L3b
            if (r4 != 0) goto L12
            return
        L12:
            r5 = -4
            r6 = 0
            if (r4 == r5) goto L1d
            r5 = -3
            if (r4 == r5) goto L22
            r5 = -2
            if (r4 == r5) goto L2a
            goto L38
        L1d:
            java.lang.String r4 = "[loadTask] wordBank file empty"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r6)     // Catch: java.lang.Exception -> L3b
        L22:
            com.tencent.mm.vfs.w6.h(r2)     // Catch: java.lang.Exception -> L3b
            java.lang.String r4 = "[loadTask] wordBank file broken, reCreate Model"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r6)     // Catch: java.lang.Exception -> L3b
        L2a:
            r4 = 1
            int r4 = kj1.v.b(r4)     // Catch: java.lang.Exception -> L3b
            r5 = -1
            if (r5 != r4) goto L38
            java.lang.String r2 = "[loadTask] wordBank file broken, and raw file not exist"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r6)     // Catch: java.lang.Exception -> L3b
            return
        L38:
            int r3 = r3 + 1
            goto L8
        L3b:
            r2 = move-exception
            java.lang.String r3 = "[loadTask]"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r2, r3, r1)
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kj1.q.run():void");
    }
}
