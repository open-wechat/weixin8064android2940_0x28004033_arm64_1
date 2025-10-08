package gt0;

/* loaded from: classes12.dex */
public final class j implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.flow.k f255673d;

    public j(kotlinx.coroutines.flow.k kVar) {
        this.f255673d = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof gt0.i
            if (r0 == 0) goto L13
            r0 = r6
            gt0.i r0 = (gt0.i) r0
            int r1 = r0.f255671e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f255671e = r1
            goto L18
        L13:
            gt0.i r0 = new gt0.i
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f255670d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f255671e
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r5
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r6 = r6 ^ r3
            if (r6 == 0) goto L47
            r0.f255671e = r3
            kotlinx.coroutines.flow.k r6 = r4.f255673d
            java.lang.Object r5 = r6.emit(r5, r0)
            if (r5 != r1) goto L47
            return r1
        L47:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gt0.j.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
