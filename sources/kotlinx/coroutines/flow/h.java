package kotlinx.coroutines.flow;

/* loaded from: classes12.dex */
public final class h implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f292923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f292924e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f292925f;

    public h(i iVar, kotlin.jvm.internal.h0 h0Var, k kVar) {
        this.f292923d = iVar;
        this.f292924e = h0Var;
        this.f292925f = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof kotlinx.coroutines.flow.g
            if (r0 == 0) goto L13
            r0 = r10
            kotlinx.coroutines.flow.g r0 = (kotlinx.coroutines.flow.g) r0
            int r1 = r0.f292912f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f292912f = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.g r0 = new kotlinx.coroutines.flow.g
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f292910d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f292912f
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L31
            if (r2 != r4) goto L29
            kotlin.ResultKt.throwOnFailure(r10)
            goto L61
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.flow.i r10 = r8.f292923d
            di5.l r2 = r10.f292932e
            java.lang.Object r2 = r2.invoke(r9)
            kotlin.jvm.internal.h0 r5 = r8.f292924e
            java.lang.Object r6 = r5.f292782d
            kotlinx.coroutines.internal.l0 r7 = al5.k0.f4218a
            if (r6 == r7) goto L54
            di5.p r10 = r10.f292933f
            java.lang.Object r10 = r10.invoke(r6, r2)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 != 0) goto L53
            goto L54
        L53:
            return r3
        L54:
            r5.f292782d = r2
            r0.f292912f = r4
            kotlinx.coroutines.flow.k r10 = r8.f292925f
            java.lang.Object r9 = r10.emit(r9, r0)
            if (r9 != r1) goto L61
            return r1
        L61:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.h.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
