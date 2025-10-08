package pi3;

/* loaded from: classes3.dex */
public final class b1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f327535d;

    public b1(e1 e1Var) {
        this.f327535d = e1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.util.ArrayList r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof pi3.a1
            if (r0 == 0) goto L13
            r0 = r8
            pi3.a1 r0 = (pi3.a1) r0
            int r1 = r0.f327530h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f327530h = r1
            goto L18
        L13:
            pi3.a1 r0 = new pi3.a1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f327528f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f327530h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r7 = r0.f327527e
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r2 = r0.f327526d
            pi3.e1 r2 = (pi3.e1) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L41
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.Iterator r7 = r7.iterator()
            pi3.e1 r8 = r6.f327535d
            r2 = r8
        L41:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L6c
            java.lang.Object r8 = r7.next()
            qe0.j r8 = (qe0.j) r8
            int r8 = r8.f335891a
            r4 = 4
            if (r8 == r4) goto L55
            r4 = 7
            if (r8 != r4) goto L41
        L55:
            kotlinx.coroutines.o0 r8 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r8 = kotlinx.coroutines.internal.b0.f293133a
            pi3.z0 r4 = new pi3.z0
            r5 = 0
            r4.<init>(r2, r5)
            r0.f327526d = r2
            r0.f327527e = r7
            r0.f327530h = r3
            java.lang.Object r8 = kotlinx.coroutines.l.g(r8, r4, r0)
            if (r8 != r1) goto L41
            return r1
        L6c:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: pi3.b1.emit(java.util.ArrayList, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
