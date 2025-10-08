package al5;

import kotlinx.coroutines.q2;

/* loaded from: classes12.dex */
public final class k implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f4214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.sync.m f4215e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zk5.r0 f4216f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q0 f4217g;

    public k(q2 q2Var, kotlinx.coroutines.sync.m mVar, zk5.r0 r0Var, q0 q0Var) {
        this.f4214d = q2Var;
        this.f4215e = mVar;
        this.f4216f = r0Var;
        this.f4217g = q0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(kotlinx.coroutines.flow.j r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof al5.j
            if (r0 == 0) goto L13
            r0 = r9
            al5.j r0 = (al5.j) r0
            int r1 = r0.f4212h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4212h = r1
            goto L18
        L13:
            al5.j r0 = new al5.j
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f4210f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f4212h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r8 = r0.f4209e
            kotlinx.coroutines.flow.j r8 = (kotlinx.coroutines.flow.j) r8
            java.lang.Object r0 = r0.f4208d
            al5.k r0 = (al5.k) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L53
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.q2 r9 = r7.f4214d
            if (r9 == 0) goto L41
            kotlinx.coroutines.u2.f(r9)
        L41:
            r0.f4208d = r7
            r0.f4209e = r8
            r0.f4212h = r3
            kotlinx.coroutines.sync.m r9 = r7.f4215e
            kotlinx.coroutines.sync.o r9 = (kotlinx.coroutines.sync.o) r9
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r1) goto L52
            return r1
        L52:
            r0 = r7
        L53:
            zk5.r0 r1 = r0.f4216f
            r2 = 0
            r3 = 0
            al5.i r4 = new al5.i
            kotlinx.coroutines.sync.m r9 = r0.f4215e
            r5 = 0
            al5.q0 r0 = r0.f4217g
            r4.<init>(r8, r0, r9, r5)
            r5 = 3
            r6 = 0
            kotlinx.coroutines.l.d(r1, r2, r3, r4, r5, r6)
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: al5.k.emit(kotlinx.coroutines.flow.j, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
