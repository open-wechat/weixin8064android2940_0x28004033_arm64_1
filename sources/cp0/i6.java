package cp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f204857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q6 f204858e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(q6 q6Var, Continuation continuation) {
        super(2, continuation);
        this.f204858e = q6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i6(this.f204858e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f204857d
            r2 = 3
            r3 = 2
            r4 = 1
            cp0.q6 r5 = r13.f204858e
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r14)
            goto L58
        L15:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1d:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L4d
        L21:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L35
        L25:
            kotlin.ResultKt.throwOnFailure(r14)
            rq0.y8 r14 = r5.G3()
            r13.f204857d = r4
            java.lang.Object r14 = r14.U3(r13)
            if (r14 != r0) goto L35
            return r0
        L35:
            rq0.y8 r6 = r5.G3()
            java.lang.String r14 = "<get-playbackControlUIC>(...)"
            kotlin.jvm.internal.o.f(r6, r14)
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 7
            r12 = 0
            r13.f204857d = r3
            r10 = r13
            java.lang.Object r14 = rq0.y8.T3(r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L4d
            return r0
        L4d:
            cp0.t6 r14 = cp0.t6.f205049e
            r13.f204857d = r2
            java.lang.Object r14 = cp0.q6.g4(r5, r14, r13)
            if (r14 != r0) goto L58
            return r0
        L58:
            rq0.y8 r14 = r5.G3()
            r0 = 0
            com.tencent.maas.model.time.MJTime r0 = r5.l4(r0)
            r14.R3(r0, r4)
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.i6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
