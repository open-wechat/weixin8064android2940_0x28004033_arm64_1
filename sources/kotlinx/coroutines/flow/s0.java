package kotlinx.coroutines.flow;

/* loaded from: classes12.dex */
public final class s0 implements k {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.f0 f293038d;

    /* renamed from: e */
    public final /* synthetic */ int f293039e;

    /* renamed from: f */
    public final /* synthetic */ k f293040f;

    public s0(kotlin.jvm.internal.f0 f0Var, int i16, k kVar) {
        this.f293038d = f0Var;
        this.f293039e = i16;
        this.f293040f = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof kotlinx.coroutines.flow.r0
            if (r0 == 0) goto L13
            r0 = r8
            kotlinx.coroutines.flow.r0 r0 = (kotlinx.coroutines.flow.r0) r0
            int r1 = r0.f293029f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293029f = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.r0 r0 = new kotlinx.coroutines.flow.r0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f293027d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293029f
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L31
            if (r2 != r4) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L47
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.internal.f0 r8 = r6.f293038d
            int r2 = r8.f292775d
            int r5 = r6.f293039e
            if (r2 < r5) goto L48
            r0.f293029f = r4
            kotlinx.coroutines.flow.k r8 = r6.f293040f
            java.lang.Object r7 = r8.emit(r7, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            return r3
        L48:
            int r2 = r2 + r4
            r8.f292775d = r2
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.s0.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
