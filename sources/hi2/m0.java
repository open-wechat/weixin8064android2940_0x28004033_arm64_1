package hi2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261845d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f261846e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(a1 a1Var, Continuation continuation) {
        super(2, continuation);
        this.f261846e = a1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f261846e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f261845d
            hi2.a1 r2 = r5.f261846e
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L40
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L2e
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            hi2.a0 r6 = r2.f261757f
            if (r6 == 0) goto L40
            r5.f261845d = r4
            java.lang.Object r6 = r6.d(r5)
            if (r6 != r0) goto L2e
            return r0
        L2e:
            hi2.e1 r6 = (hi2.e1) r6
            if (r6 == 0) goto L40
            hi2.r r1 = new hi2.r
            r1.<init>(r6)
            r5.f261845d = r3
            java.lang.Object r6 = r2.G3(r1, r5)
            if (r6 != r0) goto L40
            return r0
        L40:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: hi2.m0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
