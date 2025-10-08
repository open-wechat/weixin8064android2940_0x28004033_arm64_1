package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f418835d;

    /* renamed from: e */
    public /* synthetic */ Object f418836e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f418837f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f418838g;

    /* renamed from: h */
    public final /* synthetic */ di5.a f418839h;

    /* renamed from: i */
    public final /* synthetic */ di5.p f418840i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(di5.l lVar, di5.a aVar, di5.a aVar2, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f418837f = lVar;
        this.f418838g = aVar;
        this.f418839h = aVar2;
        this.f418840i = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l0 l0Var = new l0(this.f418837f, this.f418838g, this.f418839h, this.f418840i, continuation);
        l0Var.f418836e = obj;
        return l0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x005e A[Catch: CancellationException -> 0x0015, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0015, blocks: (B:42:0x0010, B:49:0x0024, B:60:0x0059, B:62:0x005e, B:57:0x004e), top: B:69:0x0008 }] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f418835d
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L30
            if (r1 == r5) goto L28
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.util.concurrent.CancellationException -> L15
            goto L84
        L15:
            r12 = move-exception
            goto L87
        L18:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L20:
            java.lang.Object r1 = r11.f418836e
            l2.a0 r1 = (l2.a0) r1
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.util.concurrent.CancellationException -> L15
            goto L59
        L28:
            java.lang.Object r1 = r11.f418836e
            l2.a0 r1 = (l2.a0) r1
            kotlin.ResultKt.throwOnFailure(r12)
            goto L4c
        L30:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.f418836e
            l2.a0 r12 = (l2.a0) r12
            x0.k0 r1 = new x0.k0
            r1.<init>(r2)
            r11.f418836e = r12
            r11.f418835d = r5
            l2.q0 r12 = (l2.q0) r12
            java.lang.Object r1 = r12.v(r1, r11)
            if (r1 != r0) goto L49
            return r0
        L49:
            r10 = r1
            r1 = r12
            r12 = r10
        L4c:
            l2.s r12 = (l2.s) r12
            r11.f418836e = r1     // Catch: java.util.concurrent.CancellationException -> L15
            r11.f418835d = r4     // Catch: java.util.concurrent.CancellationException -> L15
            java.lang.Object r12 = x0.p0.a(r1, r12, r11)     // Catch: java.util.concurrent.CancellationException -> L15
            if (r12 != r0) goto L59
            return r0
        L59:
            r5 = r12
            l2.s r5 = (l2.s) r5     // Catch: java.util.concurrent.CancellationException -> L15
            if (r5 == 0) goto L84
            di5.l r12 = r11.f418837f     // Catch: java.util.concurrent.CancellationException -> L15
            long r6 = r5.f295239c     // Catch: java.util.concurrent.CancellationException -> L15
            z1.e r4 = new z1.e     // Catch: java.util.concurrent.CancellationException -> L15
            r4.<init>(r6)     // Catch: java.util.concurrent.CancellationException -> L15
            r12.invoke(r4)     // Catch: java.util.concurrent.CancellationException -> L15
            x0.j0 r12 = new x0.j0     // Catch: java.util.concurrent.CancellationException -> L15
            di5.a r6 = r11.f418839h     // Catch: java.util.concurrent.CancellationException -> L15
            di5.a r7 = r11.f418838g     // Catch: java.util.concurrent.CancellationException -> L15
            di5.p r8 = r11.f418840i     // Catch: java.util.concurrent.CancellationException -> L15
            r9 = 0
            r4 = r12
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.util.concurrent.CancellationException -> L15
            r11.f418836e = r2     // Catch: java.util.concurrent.CancellationException -> L15
            r11.f418835d = r3     // Catch: java.util.concurrent.CancellationException -> L15
            l2.q0 r1 = (l2.q0) r1     // Catch: java.util.concurrent.CancellationException -> L15
            java.lang.Object r12 = r1.v(r12, r11)     // Catch: java.util.concurrent.CancellationException -> L15
            if (r12 != r0) goto L84
            return r0
        L84:
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        L87:
            di5.a r0 = r11.f418838g
            r0.invoke()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.l0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
