package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f293052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2 f293053e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f293054f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h2 f293055g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f293056h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(v2 v2Var, j jVar, h2 h2Var, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f293053e = v2Var;
        this.f293054f = jVar;
        this.f293055g = h2Var;
        this.f293056h = obj;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t1(this.f293053e, this.f293054f, this.f293055g, this.f293056h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f293052d
            kotlinx.coroutines.flow.j r2 = r8.f293054f
            kotlinx.coroutines.flow.h2 r3 = r8.f293055g
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L27
            if (r1 == r7) goto L23
            if (r1 == r6) goto L1f
            if (r1 == r5) goto L23
            if (r1 != r4) goto L17
            goto L23
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1f:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5e
        L23:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L94
        L27:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.v2 r9 = kotlinx.coroutines.flow.u2.f293069a
            kotlinx.coroutines.flow.v2 r1 = r8.f293053e
            if (r1 != r9) goto L39
            r8.f293052d = r7
            java.lang.Object r9 = r2.a(r3, r8)
            if (r9 != r0) goto L94
            return r0
        L39:
            kotlinx.coroutines.flow.v2 r9 = kotlinx.coroutines.flow.u2.f293070b
            r7 = 0
            if (r1 != r9) goto L6a
            r9 = r3
            al5.b r9 = (al5.b) r9
            monitor-enter(r9)
            al5.s0 r1 = r9.f4184g     // Catch: java.lang.Throwable -> L67
            if (r1 != 0) goto L4f
            al5.s0 r1 = new al5.s0     // Catch: java.lang.Throwable -> L67
            int r4 = r9.f4182e     // Catch: java.lang.Throwable -> L67
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L67
            r9.f4184g = r1     // Catch: java.lang.Throwable -> L67
        L4f:
            monitor-exit(r9)
            kotlinx.coroutines.flow.r1 r9 = new kotlinx.coroutines.flow.r1
            r9.<init>(r7)
            r8.f293052d = r6
            java.lang.Object r9 = kotlinx.coroutines.flow.l.j(r1, r9, r8)
            if (r9 != r0) goto L5e
            return r0
        L5e:
            r8.f293052d = r5
            java.lang.Object r9 = r2.a(r3, r8)
            if (r9 != r0) goto L94
            return r0
        L67:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        L6a:
            r9 = r3
            al5.b r9 = (al5.b) r9
            monitor-enter(r9)
            al5.s0 r5 = r9.f4184g     // Catch: java.lang.Throwable -> L97
            if (r5 != 0) goto L7b
            al5.s0 r5 = new al5.s0     // Catch: java.lang.Throwable -> L97
            int r6 = r9.f4182e     // Catch: java.lang.Throwable -> L97
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L97
            r9.f4184g = r5     // Catch: java.lang.Throwable -> L97
        L7b:
            monitor-exit(r9)
            kotlinx.coroutines.flow.j r9 = r1.a(r5)
            kotlinx.coroutines.flow.j r9 = kotlinx.coroutines.flow.l.h(r9)
            kotlinx.coroutines.flow.s1 r1 = new kotlinx.coroutines.flow.s1
            java.lang.Object r5 = r8.f293056h
            r1.<init>(r2, r3, r5, r7)
            r8.f293052d = r4
            java.lang.Object r9 = kotlinx.coroutines.flow.l.e(r9, r1, r8)
            if (r9 != r0) goto L94
            return r0
        L94:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        L97:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.t1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
