package f1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f225128d;

    /* renamed from: e, reason: collision with root package name */
    public int f225129e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f225130f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f225131g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0.o f225132h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(j1.u2 u2Var, long j16, y0.o oVar, Continuation continuation) {
        super(2, continuation);
        this.f225130f = u2Var;
        this.f225131g = j16;
        this.f225132h = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j4(this.f225130f, this.f225131g, this.f225132h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f225129e
            r2 = 0
            y0.o r3 = r9.f225132h
            r4 = 2
            r5 = 1
            j1.u2 r6 = r9.f225130f
            if (r1 == 0) goto L29
            if (r1 == r5) goto L21
            if (r1 != r4) goto L19
            java.lang.Object r0 = r9.f225128d
            y0.r r0 = (y0.r) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L64
        L19:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L21:
            java.lang.Object r1 = r9.f225128d
            j1.u2 r1 = (j1.u2) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L4a
        L29:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r6.getValue()
            y0.r r10 = (y0.r) r10
            if (r10 == 0) goto L4d
            y0.q r1 = new y0.q
            r1.<init>(r10)
            if (r3 == 0) goto L49
            r9.f225128d = r6
            r9.f225129e = r5
            r10 = r3
            y0.p r10 = (y0.p) r10
            java.lang.Object r10 = r10.a(r1, r9)
            if (r10 != r0) goto L49
            return r0
        L49:
            r1 = r6
        L4a:
            r1.setValue(r2)
        L4d:
            y0.r r10 = new y0.r
            long r7 = r9.f225131g
            r10.<init>(r7, r2)
            if (r3 == 0) goto L65
            r9.f225128d = r10
            r9.f225129e = r4
            y0.p r3 = (y0.p) r3
            java.lang.Object r1 = r3.a(r10, r9)
            if (r1 != r0) goto L63
            return r0
        L63:
            r0 = r10
        L64:
            r10 = r0
        L65:
            r6.setValue(r10)
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.j4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
