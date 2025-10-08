package a5;

/* loaded from: classes12.dex */
public final class d0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f1026d;

    public d0(e0 e0Var) {
        this.f1026d = e0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof a5.c0
            if (r0 == 0) goto L13
            r0 = r9
            a5.c0 r0 = (a5.c0) r0
            int r1 = r0.f1019e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1019e = r1
            goto L18
        L13:
            a5.c0 r0 = new a5.c0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f1018d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f1019e
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            kotlin.ResultKt.throwOnFailure(r9)
            goto L67
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            java.lang.Object r8 = r0.f1021g
            kotlinx.coroutines.z r8 = (kotlinx.coroutines.z) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5a
        L3b:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.a0 r9 = new kotlinx.coroutines.a0
            r9.<init>(r3)
            a5.e0 r2 = r7.f1026d
            a5.g0 r2 = r2.f1033e
            di5.p r2 = r2.f1046d
            a5.n r6 = new a5.n
            r6.<init>(r8, r9)
            r0.f1021g = r9
            r0.f1019e = r5
            java.lang.Object r8 = r2.invoke(r6, r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            r8 = r9
        L5a:
            r0.f1021g = r3
            r0.f1019e = r4
            kotlinx.coroutines.a0 r8 = (kotlinx.coroutines.a0) r8
            java.lang.Object r8 = r8.f(r0)
            if (r8 != r1) goto L67
            return r1
        L67:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.d0.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
