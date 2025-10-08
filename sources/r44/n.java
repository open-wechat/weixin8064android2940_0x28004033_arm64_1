package r44;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class n extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f342012d;

    public n(Continuation continuation) {
        super(1, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new n(continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return new n((Continuation) obj).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f342012d
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lc7
        Le:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L16:
            kotlin.ResultKt.throwOnFailure(r13)
            r44.u r13 = r44.u.f342021a
            r12.f342012d = r2
            h54.o r13 = h54.o.f259209a
            r1 = 0
            j54.a r13 = r13.d(r1)
            rg0.m r2 = rg0.j1.b()
            java.lang.String r2 = r2.k()
            java.util.List r13 = r13.n(r2)
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L65
            java.util.Iterator r2 = r13.iterator()     // Catch: java.lang.Throwable -> L65
            r3 = r1
        L37:
            boolean r4 = r2.hasNext()     // Catch: java.lang.Throwable -> L63
            if (r4 == 0) goto L5c
            java.lang.Object r4 = r2.next()     // Catch: java.lang.Throwable -> L63
            b64.f r4 = (b64.f) r4     // Catch: java.lang.Throwable -> L63
            r44.f r5 = r44.f.f341984a     // Catch: java.lang.Throwable -> L63
            gf5.k90 r4 = r5.h(r4)     // Catch: java.lang.Throwable -> L63
            com.tencent.wechat.aff.status.StatusStorageManager r5 = com.tencent.wechat.aff.status.StatusStorageManager.getInstance()     // Catch: java.lang.Throwable -> L63
            gf5.m90 r4 = r5.insertOrReplaceInfo(r4)     // Catch: java.lang.Throwable -> L63
            if (r4 == 0) goto L56
            boolean r4 = r4.f242259d     // Catch: java.lang.Throwable -> L63
            goto L57
        L56:
            r4 = r1
        L57:
            if (r4 == 0) goto L37
            int r3 = r3 + 1
            goto L37
        L5c:
            oh5.f0 r1 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L63
            java.lang.Object r1 = kotlin.Result.m311constructorimpl(r1)     // Catch: java.lang.Throwable -> L63
            goto L72
        L63:
            r1 = move-exception
            goto L68
        L65:
            r2 = move-exception
            r3 = r1
            r1 = r2
        L68:
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m311constructorimpl(r1)
        L72:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "transferSelfStatusDataToAffDB: oldCount="
            r2.<init>(r4)
            int r4 = r13.size()
            r2.append(r4)
            java.lang.String r4 = ", successCount="
            r2.append(r4)
            r2.append(r3)
            java.lang.String r4 = ", result="
            r2.append(r4)
            boolean r4 = kotlin.Result.m318isSuccessimpl(r1)
            r2.append(r4)
            java.lang.String r4 = ", err="
            r2.append(r4)
            java.lang.Throwable r4 = kotlin.Result.m314exceptionOrNullimpl(r1)
            r5 = 0
            if (r4 == 0) goto La6
            java.lang.String r4 = oh5.a.b(r4)
            goto La7
        La6:
            r4 = r5
        La7:
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = "MicroMsg.StatusAffDBTransfer"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r5)
            r44.c0 r2 = new r44.c0
            boolean r7 = kotlin.Result.m318isSuccessimpl(r1)
            int r13 = r13.size()
            long r8 = (long) r13
            long r10 = (long) r3
            r6 = r2
            r6.<init>(r7, r8, r10)
            if (r2 != r0) goto Lc6
            return r0
        Lc6:
            r13 = r2
        Lc7:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: r44.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
