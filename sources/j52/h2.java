package j52;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class h2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f277022d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f277023e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s3 f277024f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(s3 s3Var, Continuation continuation) {
        super(2, continuation);
        this.f277024f = s3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h2 h2Var = new h2(this.f277024f, continuation);
        h2Var.f277023e = obj;
        return h2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            r24 = this;
            r0 = r24
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f277022d
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            j52.s3 r7 = r0.f277024f
            if (r2 == 0) goto L38
            if (r2 == r5) goto L2e
            if (r2 == r4) goto L25
            if (r2 != r3) goto L1d
            java.lang.Object r1 = r0.f277023e
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r25)
            goto Lcb
        L1d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L25:
            java.lang.Object r2 = r0.f277023e
            m82.h r2 = (m82.h) r2
            kotlin.ResultKt.throwOnFailure(r25)
            goto Lad
        L2e:
            java.lang.Object r2 = r0.f277023e
            kotlinx.coroutines.x0 r2 = (kotlinx.coroutines.x0) r2
            kotlin.ResultKt.throwOnFailure(r25)
            r5 = r25
            goto L8e
        L38:
            kotlin.ResultKt.throwOnFailure(r25)
            java.lang.Object r2 = r0.f277023e
            kotlinx.coroutines.x0 r2 = (kotlinx.coroutines.x0) r2
            rb2.p1 r14 = new rb2.p1
            g32.i4 r8 = g32.i4.f235504a
            r9 = 5874(0x16f2, float:8.231E-42)
            wq4.rq0 r9 = r8.a(r9)
            android.app.Activity r8 = r7.getContext()
            java.lang.String r10 = np2.c.e(r8)
            r11 = 0
            r12 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r20 = 2
            r21 = 0
            r22 = 120(0x78, float:1.68E-43)
            r23 = 0
            r8 = r14
            r25 = r14
            r14 = r15
            r16 = r17
            r17 = r18
            r19 = r20
            r20 = r21
            r21 = r22
            r22 = r23
            r8.<init>(r9, r10, r11, r12, r14, r16, r17, r19, r20, r21, r22)
            android.app.Activity r9 = r7.getContext()
            r10 = 0
            r11 = 0
            r13 = 6
            r14 = 0
            r8 = r25
            qp2.j.r(r8, r9, r10, r11, r13, r14)
            r0.f277023e = r2
            r0.f277022d = r5
            java.lang.Object r5 = m82.g.c(r8, r6, r0, r5, r6)
            if (r5 != r1) goto L8e
            return r1
        L8e:
            m82.h r5 = (m82.h) r5
            boolean r8 = r5 instanceof m82.i
            if (r8 == 0) goto Lae
            th5.l r8 = r5.f303344a
            if (r8 != 0) goto L9c
            th5.l r8 = r24.getContext()
        L9c:
            j52.g2 r9 = new j52.g2
            r9.<init>(r5, r6, r7, r2)
            r0.f277023e = r5
            r0.f277022d = r4
            java.lang.Object r2 = kotlinx.coroutines.l.g(r8, r9, r0)
            if (r2 != r1) goto Lac
            return r1
        Lac:
            r2 = r5
        Lad:
            r5 = r2
        Lae:
            boolean r2 = r5 instanceof m82.b
            if (r2 == 0) goto Lcb
            th5.l r2 = r5.f303344a
            if (r2 != 0) goto Lbb
            th5.l r2 = r24.getContext()
        Lbb:
            j52.f2 r4 = new j52.f2
            r4.<init>(r5, r6, r7)
            r0.f277023e = r5
            r0.f277022d = r3
            java.lang.Object r2 = kotlinx.coroutines.l.g(r2, r4, r0)
            if (r2 != r1) goto Lcb
            return r1
        Lcb:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j52.h2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
