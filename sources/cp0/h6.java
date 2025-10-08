package cp0;

import com.tencent.maas.model.time.MJTime;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f204837d;

    /* renamed from: e, reason: collision with root package name */
    public int f204838e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q6 f204839f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJTime f204840g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(q6 q6Var, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f204839f = q6Var;
        this.f204840g = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h6(this.f204839f, this.f204840g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f204838e
            r2 = 0
            r3 = 2
            r4 = 1
            cp0.q6 r5 = r13.f204839f
            if (r1 == 0) goto L25
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            kotlin.ResultKt.throwOnFailure(r14)
            goto L8a
        L14:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1c:
            java.lang.Object r1 = r13.f204837d
            com.tencent.maas.model.time.MJTime r1 = (com.tencent.maas.model.time.MJTime) r1
            kotlin.ResultKt.throwOnFailure(r14)
        L23:
            r8 = r1
            goto L6e
        L25:
            kotlin.ResultKt.throwOnFailure(r14)
            pq0.a0 r14 = r5.o4()
            if (r14 == 0) goto L40
            pq0.r r14 = r14.n()
            if (r14 == 0) goto L40
            com.tencent.maas.model.time.MJTime r14 = r14.h()
            com.tencent.maas.model.time.MJTime r1 = r13.f204840g
            com.tencent.maas.model.time.MJTime r14 = r14.add(r1)
            if (r14 != 0) goto L42
        L40:
            com.tencent.maas.model.time.MJTime r14 = com.tencent.maas.model.time.MJTime.InvalidTime
        L42:
            r1 = r14
            oh5.g r14 = r5.f204999y
            r6 = r14
            oh5.n r6 = (oh5.n) r6
            java.lang.Object r6 = r6.getValue()
            cp0.i1 r6 = (cp0.i1) r6
            kotlin.jvm.internal.o.d(r1)
            r6.r4(r1)
            oh5.n r14 = (oh5.n) r14
            java.lang.Object r14 = r14.getValue()
            cp0.i1 r14 = (cp0.i1) r14
            r14.p4()
            rq0.y8 r14 = r5.G3()
            r13.f204837d = r1
            r13.f204838e = r4
            java.lang.Object r14 = r14.U3(r13)
            if (r14 != r0) goto L23
            return r0
        L6e:
            rq0.y8 r6 = r5.G3()
            java.lang.String r14 = "<get-playbackControlUIC>(...)"
            kotlin.jvm.internal.o.f(r6, r14)
            r7 = 0
            kotlin.jvm.internal.o.d(r8)
            r9 = 0
            r11 = 5
            r12 = 0
            r13.f204837d = r2
            r13.f204838e = r3
            r10 = r13
            java.lang.Object r14 = rq0.y8.T3(r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L8a
            return r0
        L8a:
            pq0.a0 r14 = r5.o4()
            if (r14 == 0) goto L9f
            nq0.d r0 = nq0.d.f313321f
            java.util.EnumSet r0 = java.util.EnumSet.of(r0)
            java.lang.String r1 = "of(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            r14.J(r0, r2)
        L9f:
            rq0.y8 r14 = r5.G3()
            r14.getClass()
            com.tencent.maas.model.time.MJTimeRange r0 = com.tencent.maas.model.time.MJTimeRange.PositiveInfiniteTimeRange
            java.lang.String r1 = "PositiveInfiniteTimeRange"
            kotlin.jvm.internal.o.f(r0, r1)
            r14.g4(r0, r4)
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.h6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
