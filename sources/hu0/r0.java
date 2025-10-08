package hu0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f265064d;

    /* renamed from: e, reason: collision with root package name */
    public Object f265065e;

    /* renamed from: f, reason: collision with root package name */
    public int f265066f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c1 f265067g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(c1 c1Var, Continuation continuation) {
        super(2, continuation);
        this.f265067g = c1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f265067g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f265066f
            r2 = 0
            hu0.c1 r3 = r8.f265067g
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L37
            if (r1 == r6) goto L33
            if (r1 == r5) goto L27
            if (r1 != r4) goto L1f
            java.lang.Object r0 = r8.f265065e
            hu0.c1 r0 = (hu0.c1) r0
            java.lang.Object r1 = r8.f265064d
            kotlinx.coroutines.sync.d r1 = (kotlinx.coroutines.sync.d) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8e
        L1f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L27:
            java.lang.Object r1 = r8.f265065e
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r8.f265064d
            hu0.c1 r3 = (hu0.c1) r3
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4e
        L33:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L47
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            us4.h r9 = r3.L3()
            r8.f265066f = r6
            java.lang.Object r9 = r9.a(r8)
            if (r9 != r0) goto L47
            return r0
        L47:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
            r1 = r9
        L4e:
            r9 = r8
        L4f:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L79
            java.lang.Object r6 = r1.next()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Class<xv.x> r7 = xv.x.class
            bv4.m r7 = bv4.n0.c(r7)
            xv.x r7 = (xv.x) r7
            wv.f r7 = (wv.f) r7
            r7.da(r6)
            us4.h r7 = r3.L3()
            r9.f265064d = r3
            r9.f265065e = r1
            r9.f265066f = r5
            java.lang.Object r6 = r7.d(r6, r9)
            if (r6 != r0) goto L4f
            return r0
        L79:
            hu0.c1 r1 = r9.f265067g
            kotlinx.coroutines.sync.d r3 = r1.f264876m
            r9.f265064d = r3
            r9.f265065e = r1
            r9.f265066f = r4
            kotlinx.coroutines.sync.k r3 = (kotlinx.coroutines.sync.k) r3
            java.lang.Object r9 = r3.b(r2, r9)
            if (r9 != r0) goto L8c
            return r0
        L8c:
            r0 = r1
            r1 = r3
        L8e:
            java.util.concurrent.ConcurrentLinkedQueue r9 = r0.N3()     // Catch: java.lang.Throwable -> L9d
            r9.clear()     // Catch: java.lang.Throwable -> L9d
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r2)
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        L9d:
            r9 = move-exception
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r2)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: hu0.r0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
