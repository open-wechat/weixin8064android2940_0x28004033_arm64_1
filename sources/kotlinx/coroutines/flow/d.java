package kotlinx.coroutines.flow;

/* loaded from: classes12.dex */
public final class d extends f {

    /* renamed from: h, reason: collision with root package name */
    public final di5.p f292876h;

    public d(di5.p pVar, th5.l lVar, int i16, zk5.u uVar) {
        super(pVar, lVar, i16, uVar);
        this.f292876h = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, zk5.r0] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7, types: [zk5.r0] */
    @Override // al5.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object f(zk5.r0 r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.c
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.flow.c r0 = (kotlinx.coroutines.flow.c) r0
            int r1 = r0.f292865g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f292865g = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.c r0 = new kotlinx.coroutines.flow.c
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f292863e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f292865g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r6 = r0.f292862d
            zk5.r0 r6 = (zk5.r0) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.f292862d = r6
            r0.f292865g = r4
            di5.p r7 = r5.f292893g
            java.lang.Object r7 = r7.invoke(r6, r0)
            if (r7 != r1) goto L45
            goto L46
        L45:
            r7 = r3
        L46:
            if (r7 != r1) goto L49
            return r1
        L49:
            zk5.x r6 = (zk5.x) r6
            boolean r6 = r6.k()
            if (r6 == 0) goto L52
            return r3
        L52:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.d.f(zk5.r0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // al5.g
    public al5.g g(th5.l lVar, int i16, zk5.u uVar) {
        return new d(this.f292876h, lVar, i16, uVar);
    }
}
