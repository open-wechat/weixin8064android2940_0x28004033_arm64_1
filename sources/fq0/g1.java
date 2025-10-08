package fq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f232734d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(s1 s1Var, Continuation continuation) {
        super(2, continuation);
        this.f232734d = s1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f232734d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g1 g1Var = (g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r5)
            fq0.s1 r5 = r4.f232734d
            rq0.pb r0 = r5.L3()
            pq0.a0 r0 = r0.f348262w
            r1 = 0
            if (r0 == 0) goto L3e
            pq0.v r0 = r0.f329777g
            java.util.List r0 = r0.f329860h
            if (r0 == 0) goto L3e
            boolean r2 = r0.isEmpty()
            r3 = 1
            if (r2 == 0) goto L1f
        L1d:
            r0 = r1
            goto L3b
        L1f:
            java.util.Iterator r0 = r0.iterator()
        L23:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1d
            java.lang.Object r2 = r0.next()
            pq0.b r2 = (pq0.b) r2
            java.lang.String r2 = r2.B()
            if (r2 == 0) goto L37
            r2 = r3
            goto L38
        L37:
            r2 = r1
        L38:
            if (r2 == 0) goto L23
            r0 = r3
        L3b:
            if (r0 != r3) goto L3e
            r1 = r3
        L3e:
            r5.K = r1
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.g1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
