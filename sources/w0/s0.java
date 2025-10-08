package w0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f388037d;

    /* renamed from: e, reason: collision with root package name */
    public int f388038e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f388039f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0.o f388040g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(j1.u2 u2Var, y0.o oVar, Continuation continuation) {
        super(2, continuation);
        this.f388039f = u2Var;
        this.f388040g = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f388039f, this.f388040g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f388038e
            y0.o r2 = r6.f388040g
            r3 = 2
            r4 = 1
            j1.u2 r5 = r6.f388039f
            if (r1 == 0) goto L28
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            java.lang.Object r0 = r6.f388037d
            y0.d r0 = (y0.d) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L62
        L18:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L20:
            java.lang.Object r1 = r6.f388037d
            j1.u2 r1 = (j1.u2) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L28:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r5.getValue()
            y0.d r7 = (y0.d) r7
            if (r7 == 0) goto L4d
            y0.e r1 = new y0.e
            r1.<init>(r7)
            if (r2 == 0) goto L48
            r6.f388037d = r5
            r6.f388038e = r4
            r7 = r2
            y0.p r7 = (y0.p) r7
            java.lang.Object r7 = r7.a(r1, r6)
            if (r7 != r0) goto L48
            return r0
        L48:
            r1 = r5
        L49:
            r7 = 0
            r1.setValue(r7)
        L4d:
            y0.d r7 = new y0.d
            r7.<init>()
            if (r2 == 0) goto L63
            r6.f388037d = r7
            r6.f388038e = r3
            y0.p r2 = (y0.p) r2
            java.lang.Object r1 = r2.a(r7, r6)
            if (r1 != r0) goto L61
            return r0
        L61:
            r0 = r7
        L62:
            r7 = r0
        L63:
            r5.setValue(r7)
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.s0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
