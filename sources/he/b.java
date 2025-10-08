package he;

import java.util.concurrent.FutureTask;

/* loaded from: classes8.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public FutureTask f260734a;

    /* renamed from: b, reason: collision with root package name */
    public long f260735b;

    /* renamed from: c, reason: collision with root package name */
    public long f260736c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f260737d;

    /* renamed from: e, reason: collision with root package name */
    public long f260738e;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(int r10) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        /*
            r9 = this;
            java.lang.String r0 = "Luggage.AppBrandBasePreFetchTask"
            java.util.concurrent.FutureTask r1 = r9.f260734a
            if (r1 == 0) goto L89
            java.lang.String r2 = "futureTask"
            boolean r1 = r1.isDone()
            r3 = 0
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L28
            java.util.concurrent.FutureTask r6 = r9.f260734a     // Catch: java.lang.Exception -> L28
            if (r6 == 0) goto L24
            long r7 = (long) r10     // Catch: java.lang.Exception -> L28
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L28
            java.lang.Object r10 = r6.get(r7, r10)     // Catch: java.lang.Exception -> L28
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L22
            long r2 = r2 - r4
            goto L42
        L22:
            r2 = move-exception
            goto L2b
        L24:
            kotlin.jvm.internal.o.o(r2)     // Catch: java.lang.Exception -> L28
            throw r3     // Catch: java.lang.Exception -> L28
        L28:
            r10 = move-exception
            r2 = r10
            r10 = r3
        L2b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "getPreFetchResult: "
            r4.<init>(r5)
            java.lang.String r2 = r2.getMessage()
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r3)
            r2 = 0
        L42:
            r4 = 0
            if (r10 != 0) goto L53
            java.util.concurrent.FutureTask r5 = r9.f260734a
            if (r5 == 0) goto L4d
            r5.cancel(r4)
            goto L53
        L4d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>()
            throw r10
        L53:
            r5 = 5
            java.lang.Object[] r5 = new java.lang.Object[r5]
            int r6 = r9.b()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5[r4] = r6
            r6 = 1
            if (r10 == 0) goto L64
            r4 = r6
        L64:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r5[r6] = r4
            r4 = 2
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r5[r4] = r1
            long r7 = r9.f260738e
            java.lang.Long r1 = java.lang.Long.valueOf(r7)
            r4 = 3
            r5[r4] = r1
            r1 = 4
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r5[r1] = r2
            java.lang.String r1 = "getPreFetchResult: #%d task hit preFetch, isPreFetchSuccess = [%b], is done before invoke = [%b], cost = [%dms], wait = [%dms]"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r5)
            r9.f260737d = r6
            return r10
        L89:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: he.b.a(int):java.lang.Object");
    }

    public abstract int b();

    public abstract Object c();
}
