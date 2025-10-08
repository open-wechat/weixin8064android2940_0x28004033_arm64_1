package te2;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f363984d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f363985e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x0 f363986f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(x0 x0Var, Continuation continuation) {
        super(2, continuation);
        this.f363986f = x0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n0 n0Var = new n0(this.f363986f, continuation);
        n0Var.f363985e = obj;
        return n0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f363984d
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r0 = r5.f363985e
            kotlinx.coroutines.x0 r0 = (kotlinx.coroutines.x0) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L39
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L19:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.f363985e
            kotlinx.coroutines.x0 r6 = (kotlinx.coroutines.x0) r6
            tb2.e r1 = tb2.e.f363001m
            if (r1 == 0) goto L3c
            java.lang.Class<qe2.z2> r3 = qe2.z2.class
            androidx.lifecycle.c1 r1 = r1.a(r3)
            qe2.z2 r1 = (qe2.z2) r1
            r5.f363985e = r6
            r5.f363984d = r2
            java.lang.Object r1 = r1.M3(r2, r5)
            if (r1 != r0) goto L37
            return r0
        L37:
            r0 = r6
            r6 = r1
        L39:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            goto L40
        L3c:
            r0 = 0
            r4 = r0
            r0 = r6
            r6 = r4
        L40:
            kotlinx.coroutines.y0.g(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.o.b(r6, r0)
            if (r6 == 0) goto L55
            te2.m0 r6 = new te2.m0
            te2.x0 r0 = r5.f363986f
            r6.<init>(r0)
            ah0.v.V(r6)
        L55:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.n0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
