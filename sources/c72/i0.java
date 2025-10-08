package c72;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f20074d;

    /* renamed from: e */
    public final /* synthetic */ l0 f20075e;

    /* renamed from: f */
    public final /* synthetic */ us4.n f20076f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(l0 l0Var, us4.n nVar, Continuation continuation) {
        super(2, continuation);
        this.f20075e = l0Var;
        this.f20076f = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f20075e, this.f20076f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0097  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f20074d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 2
            c72.l0 r4 = r12.f20075e
            r5 = 1
            if (r1 == 0) goto L20
            if (r1 == r5) goto L1c
            if (r1 != r3) goto L14
            kotlin.ResultKt.throwOnFailure(r13)
            goto L77
        L14:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1c:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L5f
        L20:
            kotlin.ResultKt.throwOnFailure(r13)
            r12.f20074d = r5
            r4.getClass()
            kotlinx.coroutines.r r13 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r1 = uh5.f.b(r12)
            r13.<init>(r1, r5)
            r13.j()
            us4.n r1 = new us4.n
            r1.<init>(r13)
            java.lang.Class<zj0.q0> r5 = zj0.q0.class
            bv4.m r5 = bv4.n0.c(r5)
            java.lang.String r6 = "getService(...)"
            kotlin.jvm.internal.o.f(r5, r6)
            zj0.q0 r5 = (zj0.q0) r5
            c72.j0 r8 = new c72.j0
            r8.<init>(r1)
            r7 = 0
            ls0.g5 r6 = ls0.g5.f299614a
            r9 = 0
            r10 = 4
            r11 = 0
            ls0.g5.s(r6, r7, r8, r9, r10, r11)
            java.lang.Object r13 = r13.i()
            if (r13 != r0) goto L5b
            goto L5c
        L5b:
            r13 = r2
        L5c:
            if (r13 != r0) goto L5f
            return r0
        L5f:
            java.lang.Class<zj0.n0> r13 = zj0.n0.class
            bv4.m r13 = bv4.n0.c(r13)
            zj0.n0 r13 = (zj0.n0) r13
            r12.f20074d = r3
            js0.q7 r13 = (js0.q7) r13
            r13.getClass()
            ls0.l2 r13 = ls0.l2.f299782a
            java.lang.Object r13 = r13.a(r12)
            if (r13 != r0) goto L77
            return r0
        L77:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            us4.n r0 = r12.f20076f
            r1 = 0
            if (r13 == 0) goto L97
            com.tencent.maas.lowerthird.MJLowerThirdImageGenerator r13 = r4.f20091a
            if (r13 != 0) goto L91
            android.os.Handler r13 = r4.f20093c
            if (r13 == 0) goto L8f
            com.tencent.maas.lowerthird.MJLowerThirdImageGenerator r1 = new com.tencent.maas.lowerthird.MJLowerThirdImageGenerator
            r1.<init>(r13)
        L8f:
            r4.f20091a = r1
        L91:
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            r0.a(r13)
            goto Laa
        L97:
            java.lang.String r13 = "Finder.LiveAnchorStickerMaasLogic"
            java.lang.String r3 = "load maas so error"
            com.tencent.mm.sdk.platformtools.m2.e(r13, r3, r1)
            android.os.HandlerThread r13 = r4.f20092b
            if (r13 == 0) goto La5
            r13.quitSafely()
        La5:
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r0.a(r13)
        Laa:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: c72.i0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
