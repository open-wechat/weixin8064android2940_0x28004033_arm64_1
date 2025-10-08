package al5;

/* loaded from: classes12.dex */
public final class y implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk5.w f4271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4272e;

    public y(zk5.w wVar, int i16) {
        this.f4271d = wVar;
        this.f4272e = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof al5.x
            if (r0 == 0) goto L13
            r0 = r7
            al5.x r0 = (al5.x) r0
            int r1 = r0.f4270f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4270f = r1
            goto L18
        L13:
            al5.x r0 = new al5.x
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f4268d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f4270f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L54
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4b
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            ph5.u0 r7 = new ph5.u0
            int r2 = r5.f4272e
            r7.<init>(r2, r6)
            r0.f4270f = r4
            zk5.w r6 = r5.f4271d
            java.lang.Object r6 = r6.p(r7, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            r0.f4270f = r3
            java.lang.Object r6 = kotlinx.coroutines.e4.a(r0)
            if (r6 != r1) goto L54
            return r1
        L54:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: al5.y.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
