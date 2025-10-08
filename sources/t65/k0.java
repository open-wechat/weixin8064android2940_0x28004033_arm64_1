package t65;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f361865d;

    /* renamed from: e */
    public final /* synthetic */ r0 f361866e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f361866e = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f361866e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x00d7 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f361865d
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r8)
            goto Ld8
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lc2
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            v55.j0 r8 = v55.j0.f378925a
            boolean r1 = r8.a()
            if (r1 == 0) goto L42
            boolean r8 = r8.b()
            if (r8 != 0) goto L31
            goto L42
        L31:
            yo.n r8 = yo.o.f438025c
            if (r8 != 0) goto L49
            yo.n r8 = new yo.n
            r8.<init>()
            yo.o.f438025c = r8
            com.tencent.mm.storage.v7 r8 = com.tencent.mm.storage.v7.f183842a
            r8.a()
            goto L49
        L42:
            java.lang.String r8 = "MicroMsg.ImageQueryDataModel"
            java.lang.String r1 = "checkInitDB >> entrance is close"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r1, r4)
        L49:
            yo.r0 r8 = yo.r0.f438043a
            r8.d()
            java.lang.String r8 = yo.o.f438024b
            vj.t7 r1 = yo.p.f438033b
            if (r1 == 0) goto L5b
            yx4.a r1 = yx4.a.f440275a
            android.util.Pair r8 = r1.g(r8, r3)
            goto L5c
        L5b:
            r8 = r4
        L5c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "initFirstTime >> new Data: "
            r1.<init>(r5)
            if (r8 == 0) goto L75
            java.lang.Object r5 = r8.first
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            if (r5 == 0) goto L75
            int r5 = r5.size()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            goto L76
        L75:
            r6 = r4
        L76:
            r1.append(r6)
            java.lang.String r5 = ". old data: "
            r1.append(r5)
            if (r8 == 0) goto L90
            java.lang.Object r5 = r8.second
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            if (r5 == 0) goto L90
            int r5 = r5.size()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            goto L91
        L90:
            r6 = r4
        L91:
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.String r5 = "MicroMsg.ImageQueryMainUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r4)
            if (r8 == 0) goto Lc4
            java.lang.Object r1 = r8.first
            java.lang.String r5 = "first"
            kotlin.jvm.internal.o.f(r1, r5)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r8 = r8.second
            java.lang.String r5 = "second"
            kotlin.jvm.internal.o.f(r8, r5)
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            r7.f361865d = r3
            kotlinx.coroutines.o0 r3 = kotlinx.coroutines.p1.f293216c
            com.tencent.mm.storage.u7 r5 = new com.tencent.mm.storage.u7
            r5.<init>(r1, r8, r4)
            java.lang.Object r8 = kotlinx.coroutines.l.g(r3, r5, r7)
            if (r8 != r0) goto Lc2
            return r0
        Lc2:
            oh5.f0 r8 = (oh5.f0) r8
        Lc4:
            kotlinx.coroutines.o0 r8 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r8 = kotlinx.coroutines.internal.b0.f293133a
            t65.j0 r1 = new t65.j0
            t65.r0 r3 = r7.f361866e
            r1.<init>(r3, r4)
            r7.f361865d = r2
            java.lang.Object r8 = kotlinx.coroutines.l.g(r8, r1, r7)
            if (r8 != r0) goto Ld8
            return r0
        Ld8:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: t65.k0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
