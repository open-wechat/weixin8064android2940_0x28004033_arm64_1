package kotlinx.coroutines.flow;

/* loaded from: classes12.dex */
public final class z implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk5.r0 f293110d;

    public z(zk5.r0 r0Var) {
        this.f293110d = r0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.y
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.y r0 = (kotlinx.coroutines.flow.y) r0
            int r1 = r0.f293103f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293103f = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.y r0 = new kotlinx.coroutines.flow.y
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f293101d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293103f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            if (r5 != 0) goto L36
            kotlinx.coroutines.internal.l0 r5 = al5.k0.f4218a
        L36:
            r0.f293103f = r3
            zk5.r0 r6 = r4.f293110d
            zk5.x r6 = (zk5.x) r6
            java.lang.Object r5 = r6.p(r5, r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.z.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
