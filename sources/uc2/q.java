package uc2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.kf1;

/* loaded from: classes.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f372107d;

    /* renamed from: e, reason: collision with root package name */
    public int f372108e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kf1 f372109f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f372110g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(kf1 kf1Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f372109f = kf1Var;
        this.f372110g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f372109f, this.f372110g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0093  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f372108e
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2d
            if (r1 == r5) goto L29
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r0 = r9.f372107d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lab
        L19:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L21:
            java.lang.Object r1 = r9.f372107d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L8f
        L29:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6e
        L2d:
            kotlin.ResultKt.throwOnFailure(r10)
            wq4.et1 r10 = new wq4.et1
            r10.<init>()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r10.set(r4, r1)
            wq4.kf1 r1 = new wq4.kf1
            r1.<init>()
            wq4.kf1 r6 = r9.f372109f
            r7 = 0
            int r8 = r6.getInteger(r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r1.set(r7, r8)
            long r6 = r6.getLong(r5)
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r1.set(r5, r6)
            r10.set(r3, r1)
            com.tencent.mm.modelbase.i r10 = r10.d()
            kotlinx.coroutines.o0 r1 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r1 = kotlinx.coroutines.internal.b0.f293133a
            r9.f372108e = r5
            java.lang.Object r10 = m82.g.a(r10, r1, r9)
            if (r10 != r0) goto L6e
            return r0
        L6e:
            r1 = r10
            m82.h r1 = (m82.h) r1
            boolean r10 = r1 instanceof m82.i
            if (r10 == 0) goto L8f
            th5.l r10 = r1.f303344a
            if (r10 != 0) goto L7d
            th5.l r10 = r9.getContext()
        L7d:
            uc2.p r5 = new uc2.p
            boolean r6 = r9.f372110g
            r5.<init>(r1, r2, r6)
            r9.f372107d = r1
            r9.f372108e = r4
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r5, r9)
            if (r10 != r0) goto L8f
            return r0
        L8f:
            boolean r10 = r1 instanceof m82.b
            if (r10 == 0) goto Lab
            th5.l r10 = r1.f303344a
            if (r10 != 0) goto L9b
            th5.l r10 = r9.getContext()
        L9b:
            uc2.o r4 = new uc2.o
            r4.<init>(r1, r2)
            r9.f372107d = r1
            r9.f372108e = r3
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r4, r9)
            if (r10 != r0) goto Lab
            return r0
        Lab:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: uc2.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
