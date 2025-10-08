package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f282970e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(z7 z7Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f282969d = z7Var;
        this.f282970e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v3(this.f282969d, this.f282970e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r7)
            jr0.z7 r7 = r6.f282969d
            jr0.v r7 = r7.f283111s
            int r7 = r7.ordinal()
            java.lang.String r0 = "notifySwitchCamera >> but state is "
            java.lang.String r1 = "MicroMsg.ShootComposingCorePlugin"
            r2 = 1
            r3 = 0
            if (r7 == r2) goto L2f
            r4 = 2
            if (r7 == r4) goto L2f
            switch(r7) {
                case 6: goto L2f;
                case 7: goto L2f;
                case 8: goto L2f;
                case 9: goto L2f;
                case 10: goto L2f;
                case 11: goto L2f;
                default: goto L1b;
            }
        L1b:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r0)
            jr0.z7 r4 = r6.f282969d
            jr0.v r4 = r4.f283111s
            r7.append(r4)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r3)
            goto L3c
        L2f:
            jr0.t3 r7 = new jr0.t3
            jr0.z7 r4 = r6.f282969d
            r7.<init>(r4, r3)
            java.lang.Object r7 = kotlinx.coroutines.l.f(r3, r7, r2, r3)
            oh5.f0 r7 = (oh5.f0) r7
        L3c:
            jr0.z7 r7 = r6.f282969d
            jr0.v r7 = r7.f283111s
            jr0.v r4 = jr0.v.f282944f
            oh5.f0 r5 = oh5.f0.f319900a
            if (r7 != r4) goto L53
            jr0.u3 r7 = new jr0.u3
            jr0.z7 r0 = r6.f282969d
            boolean r1 = r6.f282970e
            r7.<init>(r0, r1, r3)
            kotlinx.coroutines.l.f(r3, r7, r2, r3)
            return r5
        L53:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r0)
            jr0.z7 r0 = r6.f282969d
            jr0.v r0 = r0.f283111s
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.v3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
