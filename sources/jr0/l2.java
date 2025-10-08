package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f282687d;

    /* renamed from: e, reason: collision with root package name */
    public int f282688e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f282689f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282689f = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l2(this.f282689f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f282688e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r0 = r9.f282687d
            oh5.l r0 = (oh5.l) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L59
        L14:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1c:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L2e
        L20:
            kotlin.ResultKt.throwOnFailure(r10)
            jr0.z7 r10 = r9.f282689f
            r9.f282688e = r3
            java.lang.Object r10 = jr0.z7.h(r10, r9)
            if (r10 != r0) goto L2e
            return r0
        L2e:
            oh5.l r10 = (oh5.l) r10
            java.lang.Class<iw1.e0> r1 = iw1.e0.class
            bv4.m r1 = bv4.n0.c(r1)
            iw1.e0 r1 = (iw1.e0) r1
            com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigSimLoadingTemplateListBadNetEnable r4 = new com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigSimLoadingTemplateListBadNetEnable
            r4.<init>()
            oy1.e r1 = (oy1.e) r1
            int r1 = r1.Ta(r4)
            if (r1 != r3) goto L5a
            int r1 = xk5.a.f424571f
            xk5.d r1 = xk5.d.f424576h
            long r3 = xk5.c.d(r3, r1)
            r9.f282687d = r10
            r9.f282688e = r2
            java.lang.Object r1 = kotlinx.coroutines.j1.c(r3, r9)
            if (r1 != r0) goto L58
            return r0
        L58:
            r0 = r10
        L59:
            r10 = r0
        L5a:
            jr0.z7 r0 = r9.f282689f
            ir0.i r7 = new ir0.i
            java.util.concurrent.locks.ReentrantLock r1 = jr0.z7.P1
            int r2 = r0.L()
            hi3.m r3 = new hi3.m
            jr0.z7 r1 = r9.f282689f
            wq4.vt2 r1 = r1.C1
            r8 = 0
            if (r1 == 0) goto L70
            java.lang.String r1 = r1.f412819d
            goto L71
        L70:
            r1 = r8
        L71:
            jr0.z7 r4 = r9.f282689f
            java.lang.Long r5 = r4.B1
            xq0.a4 r4 = r4.E1
            if (r4 == 0) goto L7c
            java.lang.String r4 = r4.f426217h
            goto L7d
        L7c:
            r4 = r8
        L7d:
            r3.<init>(r1, r5, r4)
            java.lang.Object r1 = r10.f319907d
            r4 = r1
            hi3.q r4 = (hi3.q) r4
            java.lang.Object r10 = r10.f319908e
            r5 = r10
            java.util.List r5 = (java.util.List) r5
            jr0.z7 r10 = r9.f282689f
            xq0.z3 r6 = r10.f283095e
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r0.f283128z1 = r7
            java.lang.Class<zj0.q0> r10 = zj0.q0.class
            bv4.m r10 = bv4.n0.c(r10)
            zj0.q0 r10 = (zj0.q0) r10
            js0.k8 r10 = (js0.k8) r10
            r10.getClass()
            ls0.g5 r10 = ls0.g5.f299614a
            ls0.g5.f299630q = r7
            java.lang.String r10 = "MicroMsg.ShootComposingCorePlugin"
            java.lang.String r0 = "reportLoadTemplateListFinished"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r0, r8)
            java.lang.Class<w00.e> r10 = w00.e.class
            bv4.m r10 = bv4.n0.c(r10)
            w00.e r10 = (w00.e) r10
            rj2.p r10 = (rj2.p) r10
            java.lang.String r0 = "SCLoadTemplateList"
            r1 = 0
            java.lang.String r2 = "MJShootComposing"
            java.lang.String r3 = ""
            r10.cb(r0, r2, r3, r1)
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.l2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
