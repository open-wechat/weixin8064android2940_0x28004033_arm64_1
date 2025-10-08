package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f352790d;

    /* renamed from: e */
    public int f352791e;

    /* renamed from: f */
    public final /* synthetic */ z7 f352792f;

    /* renamed from: g */
    public final /* synthetic */ long f352793g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(z7 z7Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f352792f = z7Var;
        this.f352793g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a7(this.f352792f, this.f352793g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0070  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f352791e
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            s72.z7 r7 = r8.f352792f
            if (r1 == 0) goto L2c
            if (r1 == r5) goto L24
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            kotlin.ResultKt.throwOnFailure(r9)
            goto L82
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L20:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4c
        L24:
            java.lang.Object r1 = r8.f352790d
            s72.z7 r1 = (s72.z7) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3b
        L2c:
            kotlin.ResultKt.throwOnFailure(r9)
            r8.f352790d = r7
            r8.f352791e = r5
            java.lang.Object r9 = s72.z7.O3(r7, r8)
            if (r9 != r0) goto L3a
            return r0
        L3a:
            r1 = r7
        L3b:
            wq4.bs0 r9 = (wq4.bs0) r9
            r1.f353528h = r9
            r8.f352790d = r6
            r8.f352791e = r4
            long r4 = r8.f352793g
            java.lang.Object r9 = kotlinx.coroutines.j1.b(r4, r8)
            if (r9 != r0) goto L4c
            return r0
        L4c:
            java.lang.Class<s72.e6> r9 = s72.e6.class
            u42.c r9 = r7.A3(r9)
            s72.e6 r9 = (s72.e6) r9
            if (r9 == 0) goto L59
            boolean r9 = r9.f352917m
            goto L5a
        L59:
            r9 = 0
        L5a:
            java.lang.String r1 = r7.f353525e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "[checkAndShowSatisfaction] isNotInterestedToastShown:"
            r4.<init>(r5)
            r4.append(r9)
            java.lang.String r4 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r6)
            if (r9 == 0) goto L70
            return r2
        L70:
            kotlinx.coroutines.o0 r9 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r9 = kotlinx.coroutines.internal.b0.f293133a
            s72.z6 r1 = new s72.z6
            r1.<init>(r7, r6)
            r8.f352791e = r3
            java.lang.Object r9 = kotlinx.coroutines.l.g(r9, r1, r8)
            if (r9 != r0) goto L82
            return r0
        L82:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.a7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
