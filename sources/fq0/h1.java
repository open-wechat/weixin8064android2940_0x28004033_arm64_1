package fq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f232737d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f232738e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s1 f232739f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(s1 s1Var, Continuation continuation) {
        super(2, continuation);
        this.f232739f = s1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h1 h1Var = new h1(this.f232739f, continuation);
        h1Var.f232738e = obj;
        return h1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f232737d
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            fq0.s1 r6 = r13.f232739f
            if (r1 == 0) goto L27
            if (r1 == r4) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.throwOnFailure(r14)
            goto L88
        L17:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1f:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L75
        L23:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L48
        L27:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.f232738e
            r7 = r14
            kotlinx.coroutines.x0 r7 = (kotlinx.coroutines.x0) r7
            kotlinx.coroutines.o0 r8 = kotlinx.coroutines.p1.f293216c
            r9 = 0
            fq0.g1 r10 = new fq0.g1
            r10.<init>(r6, r5)
            r11 = 2
            r12 = 0
            kotlinx.coroutines.q2 r14 = kotlinx.coroutines.l.d(r7, r8, r9, r10, r11, r12)
            r13.f232737d = r4
            kotlinx.coroutines.b3 r14 = (kotlinx.coroutines.b3) r14
            java.lang.Object r14 = r14.S(r13)
            if (r14 != r0) goto L48
            return r0
        L48:
            iq0.r r14 = r6.o4()
            dq0.b r1 = r6.B
            if (r1 == 0) goto L53
            java.lang.String r4 = r1.f215421b
            goto L54
        L53:
            r4 = r5
        L54:
            if (r1 == 0) goto L5a
            java.lang.String r1 = r1.f215422c
            if (r1 != 0) goto L64
        L5a:
            iq0.r r1 = r6.o4()
            bg.m r7 = bg.m.Caption
            java.lang.String r1 = r1.f(r7)
        L64:
            iq0.r r7 = r6.o4()
            com.tencent.maas.material.MJMaterialInfo r7 = r7.f271976h
            java.lang.String r7 = r7.f29674b
            r13.f232737d = r3
            java.lang.Object r14 = r14.g(r4, r1, r7, r13)
            if (r14 != r0) goto L75
            return r0
        L75:
            iq0.r r14 = r6.o4()
            dq0.b r1 = r6.B
            if (r1 == 0) goto L7f
            java.lang.String r5 = r1.f215423d
        L7f:
            r13.f232737d = r2
            java.lang.Object r14 = r14.n(r5, r13)
            if (r14 != r0) goto L88
            return r0
        L88:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.h1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
