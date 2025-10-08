package a5;

/* loaded from: classes12.dex */
public final class u implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f1086d;

    public u(v vVar, kotlinx.coroutines.flow.k kVar) {
        this.f1086d = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof a5.t
            if (r0 == 0) goto L13
            r0 = r6
            a5.t r0 = (a5.t) r0
            int r1 = r0.f1083e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1083e = r1
            goto L18
        L13:
            a5.t r0 = new a5.t
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f1082d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f1083e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.f1085g
            a5.n r5 = (a5.n) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            a5.n r5 = (a5.n) r5
            java.lang.Object r6 = r5.f1070a
            r0.f1085g = r5
            r0.f1083e = r3
            kotlinx.coroutines.flow.k r2 = r4.f1086d
            java.lang.Object r6 = r2.emit(r6, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            kotlinx.coroutines.z r5 = r5.f1071b
            oh5.f0 r6 = oh5.f0.f319900a
            kotlinx.coroutines.a0 r5 = (kotlinx.coroutines.a0) r5
            r5.T(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.u.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
