package com.tencent.mm.plugin.ringtone.uic;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f149189d;

    /* renamed from: e, reason: collision with root package name */
    public int f149190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yq4.l0 f149191f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f149192g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Continuation f149193h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(yq4.l0 l0Var, String str, Continuation continuation, Continuation continuation2) {
        super(2, continuation2);
        this.f149191f = l0Var;
        this.f149192g = str;
        this.f149193h = continuation;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f149191f, this.f149192g, this.f149193h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f149190e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r0 = r12.f149189d
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L5a
        L14:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1c:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L3c
        L20:
            kotlin.ResultKt.throwOnFailure(r13)
            tl3.s r13 = tl3.u.f365573f
            r4 = 1
            r5 = 3
            yq4.l0 r6 = r12.f149191f
            int r7 = r6.f438771e
            int r8 = r6.f438772f
            java.lang.String r9 = r12.f149192g
            r12.f149190e = r3
            java.lang.String r10 = ""
            r3 = r13
            r11 = r12
            java.lang.Object r13 = r3.c(r4, r5, r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L3c
            return r0
        L3c:
            ch0.i r13 = (ch0.i) r13
            boolean r13 = r13.f23794a
            kotlin.coroutines.Continuation r1 = r12.f149193h
            if (r13 == 0) goto L6a
            r12.f149189d = r1
            r12.f149190e = r2
            kotlinx.coroutines.o0 r13 = kotlinx.coroutines.p1.f293216c
            cm3.j r2 = new cm3.j
            r3 = 0
            yq4.l0 r4 = r12.f149191f
            r2.<init>(r4, r3)
            java.lang.Object r13 = kotlinx.coroutines.l.g(r13, r2, r12)
            if (r13 != r0) goto L59
            return r0
        L59:
            r0 = r1
        L5a:
            cm3.i r13 = (cm3.i) r13
            if (r13 == 0) goto L75
            kotlin.Result$Companion r13 = kotlin.Result.INSTANCE
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            java.lang.Object r13 = kotlin.Result.m311constructorimpl(r13)
            r0.resumeWith(r13)
            goto L75
        L6a:
            kotlin.Result$Companion r13 = kotlin.Result.INSTANCE
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            java.lang.Object r13 = kotlin.Result.m311constructorimpl(r13)
            r1.resumeWith(r13)
        L75:
            oh5.f0 r13 = oh5.f0.f319900a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ringtone.uic.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
