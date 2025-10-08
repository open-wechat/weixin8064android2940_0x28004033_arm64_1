package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ z7 f283006d;

    /* renamed from: e */
    public final /* synthetic */ boolean f283007e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(z7 z7Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f283006d = z7Var;
        this.f283007e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w7(this.f283006d, this.f283007e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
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
            jr0.z7 r7 = r6.f283006d
            jr0.v r7 = r7.f283111s
            int r7 = r7.ordinal()
            r0 = 2
            java.lang.String r1 = "toggleSubtitle >> but state is "
            java.lang.String r2 = "MicroMsg.ShootComposingCorePlugin"
            r3 = 1
            r4 = 0
            if (r7 == r0) goto L2e
            switch(r7) {
                case 6: goto L2e;
                case 7: goto L2e;
                case 8: goto L2e;
                case 9: goto L2e;
                case 10: goto L2e;
                case 11: goto L2e;
                default: goto L1a;
            }
        L1a:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r1)
            jr0.z7 r0 = r6.f283006d
            jr0.v r0 = r0.f283111s
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r4)
            goto L3b
        L2e:
            jr0.u7 r7 = new jr0.u7
            jr0.z7 r0 = r6.f283006d
            r7.<init>(r0, r4)
            java.lang.Object r7 = kotlinx.coroutines.l.f(r4, r7, r3, r4)
            oh5.f0 r7 = (oh5.f0) r7
        L3b:
            jr0.z7 r7 = r6.f283006d
            jr0.v r7 = r7.f283111s
            jr0.v r0 = jr0.v.f282944f
            oh5.f0 r5 = oh5.f0.f319900a
            if (r7 != r0) goto L52
            jr0.v7 r7 = new jr0.v7
            jr0.z7 r0 = r6.f283006d
            boolean r1 = r6.f283007e
            r7.<init>(r0, r1, r4)
            kotlinx.coroutines.l.f(r4, r7, r3, r4)
            return r5
        L52:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r1)
            jr0.z7 r0 = r6.f283006d
            jr0.v r0 = r0.f283111s
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.w7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
