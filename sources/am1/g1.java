package am1;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f4350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4351e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p1 f4352f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(String str, p1 p1Var, Continuation continuation) {
        super(2, continuation);
        this.f4351e = str;
        this.f4352f = p1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f4351e, this.f4352f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f4350d
            java.lang.String r2 = r9.f4351e
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            am1.p1 r8 = r9.f4352f
            if (r1 == 0) goto L32
            if (r1 == r7) goto L2e
            if (r1 == r6) goto L28
            if (r1 == r5) goto L24
            if (r1 != r4) goto L1c
            kotlin.ResultKt.throwOnFailure(r10)
            goto L74
        L1c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L24:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L65
        L28:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: zl1.f -> L2c
            goto L66
        L2c:
            r10 = move-exception
            goto L51
        L2e:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L43
        L32:
            kotlin.ResultKt.throwOnFailure(r10)
            am1.d1 r10 = new am1.d1
            r10.<init>(r8)
            r9.f4350d = r7
            java.lang.Object r10 = bm1.g.d(r10, r9)
            if (r10 != r0) goto L43
            return r0
        L43:
            zl1.e r10 = new zl1.e     // Catch: zl1.f -> L2c
            r10.<init>(r2)     // Catch: zl1.f -> L2c
            r9.f4350d = r6     // Catch: zl1.f -> L2c
            java.lang.Object r10 = r10.e(r9)     // Catch: zl1.f -> L2c
            if (r10 != r0) goto L66
            return r0
        L51:
            r1 = -17501(0xffffffffffffbba3, float:NaN)
            int r6 = r10.f446021e
            if (r6 == r1) goto L66
            am1.e1 r1 = new am1.e1
            r1.<init>(r8, r10)
            r9.f4350d = r5
            java.lang.Object r10 = bm1.g.d(r1, r9)
            if (r10 != r0) goto L65
            return r0
        L65:
            return r3
        L66:
            am1.f1 r10 = new am1.f1
            r10.<init>(r8, r2)
            r9.f4350d = r4
            java.lang.Object r10 = bm1.g.d(r10, r9)
            if (r10 != r0) goto L74
            return r0
        L74:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: am1.g1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
