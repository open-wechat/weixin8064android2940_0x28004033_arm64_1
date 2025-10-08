package oe2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f319118d;

    /* renamed from: e, reason: collision with root package name */
    public Object f319119e;

    /* renamed from: f, reason: collision with root package name */
    public Object f319120f;

    /* renamed from: g, reason: collision with root package name */
    public int f319121g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v3 f319122h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(v3 v3Var, Continuation continuation) {
        super(2, continuation);
        this.f319122h = v3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u3(this.f319122h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f319121g
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L31
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            java.lang.Object r0 = r5.f319120f
            oe2.u3 r0 = (oe2.u3) r0
            java.lang.Object r0 = r5.f319119e
            pj0.r r0 = (pj0.r) r0
            java.lang.Object r0 = r5.f319118d
            oe2.v3 r0 = (oe2.v3) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L95
        L1d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L25:
            java.lang.Object r1 = r5.f319119e
            pj0.r r1 = (pj0.r) r1
            java.lang.Object r3 = r5.f319118d
            oe2.v3 r3 = (oe2.v3) r3
            kotlin.ResultKt.throwOnFailure(r6)
            goto L6a
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            oe2.v3 r6 = r5.f319122h
            java.util.concurrent.ConcurrentLinkedDeque r1 = r6.f319130b
            java.lang.Object r1 = r1.poll()
            pj0.r r1 = (pj0.r) r1
            if (r1 == 0) goto L9b
            r6.f319131c = r3
            com.tencent.mm.plugin.finder.storage.a20 r4 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r4 = com.tencent.mm.plugin.finder.storage.a20.f119056hc
            oh5.n r4 = (oh5.n) r4
            java.lang.Object r4 = r4.getValue()
            o32.g r4 = (o32.g) r4
            java.lang.Object r4 = r4.p()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L6b
            r5.f319118d = r6
            r5.f319119e = r1
            r5.f319121g = r3
            r3 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r3 = kotlinx.coroutines.j1.b(r3, r5)
            if (r3 != r0) goto L69
            return r0
        L69:
            r3 = r6
        L6a:
            r6 = r3
        L6b:
            r5.f319118d = r6
            r5.f319119e = r1
            r5.f319120f = r5
            r5.f319121g = r2
            th5.n r2 = new th5.n
            kotlin.coroutines.Continuation r3 = uh5.f.b(r5)
            r2.<init>(r3)
            boolean r3 = r1 instanceof oe2.t3
            if (r3 == 0) goto L84
            r3 = r1
            oe2.t3 r3 = (oe2.t3) r3
            goto L85
        L84:
            r3 = 0
        L85:
            if (r3 != 0) goto L88
            goto L8a
        L88:
            r3.f319110i = r2
        L8a:
            r1.a()
            java.lang.Object r1 = r2.a()
            if (r1 != r0) goto L94
            return r0
        L94:
            r0 = r6
        L95:
            r6 = 0
            r0.f319131c = r6
            r0.c()
        L9b:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oe2.u3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
