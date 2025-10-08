package r44;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class r extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f342016d;

    public r(Continuation continuation) {
        super(1, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new r(continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return new r((Continuation) obj).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f342016d
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lc5
        Le:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L16:
            kotlin.ResultKt.throwOnFailure(r13)
            r44.u r13 = r44.u.f342021a
            r12.f342016d = r2
            h54.o r13 = h54.o.f259209a
            oh5.g r13 = h54.o.f259213e
            oh5.n r13 = (oh5.n) r13
            java.lang.Object r13 = r13.getValue()
            k54.d r13 = (k54.d) r13
            java.util.List r13 = r13.x()
            r1 = 0
            kotlin.Result$Companion r3 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L63
            com.tencent.wechat.aff.status.StatusLogicCommentManager r3 = com.tencent.wechat.aff.status.StatusLogicCommentManager.getInstance()     // Catch: java.lang.Throwable -> L63
            java.util.Iterator r4 = r13.iterator()     // Catch: java.lang.Throwable -> L63
            r5 = r1
        L39:
            boolean r6 = r4.hasNext()     // Catch: java.lang.Throwable -> L61
            if (r6 == 0) goto L5a
            java.lang.Object r6 = r4.next()     // Catch: java.lang.Throwable -> L61
            b64.g r6 = (b64.g) r6     // Catch: java.lang.Throwable -> L61
            java.lang.String r6 = r6.field_TextStatusId     // Catch: java.lang.Throwable -> L61
            if (r6 != 0) goto L4b
            java.lang.String r6 = ""
        L4b:
            gf5.k80 r6 = r3.performSelfDoLike(r6, r2)     // Catch: java.lang.Throwable -> L61
            if (r6 == 0) goto L54
            boolean r6 = r6.f241563d     // Catch: java.lang.Throwable -> L61
            goto L55
        L54:
            r6 = r1
        L55:
            if (r6 == 0) goto L39
            int r5 = r5 + 1
            goto L39
        L5a:
            oh5.f0 r1 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L61
            java.lang.Object r1 = kotlin.Result.m311constructorimpl(r1)     // Catch: java.lang.Throwable -> L61
            goto L70
        L61:
            r1 = move-exception
            goto L66
        L63:
            r2 = move-exception
            r5 = r1
            r1 = r2
        L66:
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m311constructorimpl(r1)
        L70:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "transferSelfLikeDataToAffDB: oldCount="
            r2.<init>(r3)
            int r3 = r13.size()
            r2.append(r3)
            java.lang.String r3 = ", successCount="
            r2.append(r3)
            r2.append(r5)
            java.lang.String r3 = ", result="
            r2.append(r3)
            boolean r3 = kotlin.Result.m318isSuccessimpl(r1)
            r2.append(r3)
            java.lang.String r3 = ", err="
            r2.append(r3)
            java.lang.Throwable r3 = kotlin.Result.m314exceptionOrNullimpl(r1)
            r4 = 0
            if (r3 == 0) goto La4
            java.lang.String r3 = oh5.a.b(r3)
            goto La5
        La4:
            r3 = r4
        La5:
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MicroMsg.StatusAffDBTransfer"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r4)
            r44.c0 r2 = new r44.c0
            boolean r7 = kotlin.Result.m318isSuccessimpl(r1)
            int r13 = r13.size()
            long r8 = (long) r13
            long r10 = (long) r5
            r6 = r2
            r6.<init>(r7, r8, r10)
            if (r2 != r0) goto Lc4
            return r0
        Lc4:
            r13 = r2
        Lc5:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: r44.r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
