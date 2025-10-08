package kotlinx.coroutines.flow;

/* loaded from: classes12.dex */
public final class a1 implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f292843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f292844e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f292845f;

    public a1(kotlin.jvm.internal.f0 f0Var, int i16, k kVar) {
        this.f292843d = f0Var;
        this.f292844e = i16;
        this.f292845f = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.z0
            if (r0 == 0) goto L13
            r0 = r9
            kotlinx.coroutines.flow.z0 r0 = (kotlinx.coroutines.flow.z0) r0
            int r1 = r0.f293113f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293113f = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.z0 r0 = new kotlinx.coroutines.flow.z0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f293111d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293113f
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L38
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)
            return r3
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L51
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.jvm.internal.f0 r9 = r7.f292843d
            int r2 = r9.f292775d
            int r2 = r2 + r5
            r9.f292775d = r2
            int r9 = r7.f292844e
            kotlinx.coroutines.flow.k r6 = r7.f292845f
            if (r2 >= r9) goto L52
            r0.f293113f = r5
            java.lang.Object r8 = r6.emit(r8, r0)
            if (r8 != r1) goto L51
            return r1
        L51:
            return r3
        L52:
            r0.f293113f = r4
            kotlinx.coroutines.flow.b1.a(r6, r8, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.a1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
