package com.tencent.mm.plugin.appbrand.launching.precondition;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f80074d;

    /* renamed from: e */
    public final /* synthetic */ d0 f80075e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f80075e = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f80075e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f80074d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 1
            com.tencent.mm.plugin.appbrand.launching.precondition.d0 r4 = r13.f80075e
            if (r1 == 0) goto L19
            if (r1 != r3) goto L11
            kotlin.ResultKt.throwOnFailure(r14)
            goto L2d
        L11:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L19:
            kotlin.ResultKt.throwOnFailure(r14)
            boolean r14 = r4.f80083i
            if (r14 == 0) goto L41
            com.tencent.mm.plugin.appbrand.n1 r14 = com.tencent.mm.plugin.appbrand.n1.f81055a
            com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel r1 = r4.f80079e
            r13.f80074d = r3
            java.lang.Object r14 = r14.b(r1, r13)
            if (r14 != r0) goto L2d
            return r0
        L2d:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L41
            j11.v0 r14 = r4.f80082h
            if (r14 == 0) goto L40
            r0 = -10
            r1 = 2
            r3 = 0
            j11.v0.b(r14, r0, r3, r1, r3)
        L40:
            return r2
        L41:
            com.tencent.mm.plugin.appbrand.launching.w0 r14 = new com.tencent.mm.plugin.appbrand.launching.w0
            com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel r6 = r4.f80079e
            java.lang.String r7 = r4.f80080f
            r8 = 0
            com.tencent.mm.plugin.appbrand.launching.precondition.a0 r9 = new com.tencent.mm.plugin.appbrand.launching.precondition.a0
            r9.<init>(r4)
            com.tencent.mm.plugin.appbrand.launching.precondition.b0 r10 = new com.tencent.mm.plugin.appbrand.launching.precondition.b0
            r10.<init>(r4)
            r11 = 4
            r12 = 0
            r5 = r14
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            com.tencent.luggage.sdk.launching.p r0 = r4.f80084m
            if (r0 != 0) goto L5e
            com.tencent.luggage.sdk.launching.p r0 = com.tencent.luggage.sdk.launching.p.LEGACY
        L5e:
            r14.f80407m = r0
            r14.run()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.precondition.c0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
