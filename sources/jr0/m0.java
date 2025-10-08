package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f282701d;

    /* renamed from: e, reason: collision with root package name */
    public int f282702e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f282703f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f282704g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(z7 z7Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f282703f = z7Var;
        this.f282704g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f282703f, this.f282704g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f282702e
            oh5.f0 r2 = oh5.f0.f319900a
            java.lang.String r3 = "MicroMsg.ShootComposingCorePlugin"
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L26
            if (r1 == r5) goto L22
            if (r1 != r4) goto L1a
            java.lang.Object r0 = r7.f282701d
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L91
        L1a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L71
        L26:
            kotlin.ResultKt.throwOnFailure(r8)
            jr0.z7 r8 = r7.f282703f
            jr0.v r8 = r8.f283111s
            jr0.v r1 = jr0.v.f282949n
            if (r8 != r1) goto L3b
            jr0.l0 r8 = new jr0.l0
            jr0.z7 r1 = r7.f282703f
            r8.<init>(r1, r6)
            kotlinx.coroutines.l.f(r6, r8, r5, r6)
        L3b:
            jr0.z7 r8 = r7.f282703f
            jr0.v r8 = r8.f283111s
            jr0.v r1 = jr0.v.f282944f
            if (r8 == r1) goto L62
            jr0.z7 r8 = r7.f282703f
            jr0.v r8 = r8.f283111s
            jr0.v r1 = jr0.v.f282948m
            if (r8 != r1) goto L4c
            goto L62
        L4c:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "clearMusic >> but state is "
            r8.<init>(r0)
            jr0.z7 r0 = r7.f282703f
            jr0.v r0 = r0.f283111s
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r6)
            return r2
        L62:
            jr0.z7 r8 = r7.f282703f
            zj0.p0 r8 = r8.H
            if (r8 == 0) goto L74
            r7.f282702e = r5
            java.lang.Object r8 = r8.O(r7)
            if (r8 != r0) goto L71
            return r0
        L71:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            goto L75
        L74:
            r8 = r6
        L75:
            jr0.z7 r1 = r7.f282703f
            r1.Q = r6
            jr0.z7 r1 = r7.f282703f
            jr0.t r5 = jr0.t.f282907a
            r1.R = r5
            boolean r1 = r7.f282704g
            if (r1 == 0) goto L92
            jr0.z7 r1 = r7.f282703f
            r7.f282701d = r8
            r7.f282702e = r4
            java.lang.Object r1 = jr0.z7.m(r1, r7)
            if (r1 != r0) goto L90
            return r0
        L90:
            r0 = r8
        L91:
            r8 = r0
        L92:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "clearMusic >> "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.m0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
