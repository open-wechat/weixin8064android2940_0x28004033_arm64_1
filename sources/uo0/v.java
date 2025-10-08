package uo0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f374615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f374616e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f374616e = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f374616e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f374615d
            r2 = 0
            uo0.f0 r3 = r11.f374616e
            r4 = 1
            if (r1 == 0) goto L18
            if (r1 != r4) goto L10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L48
        L10:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L18:
            kotlin.ResultKt.throwOnFailure(r12)
            rq0.p5 r12 = r3.E3()
            zj0.l0 r12 = r12.O3()
            js0.m7 r12 = (js0.m7) r12
            kotlinx.coroutines.x0 r5 = r12.ga()
            r6 = 0
            r7 = 0
            js0.c3 r8 = new js0.c3
            r1 = 0
            r8.<init>(r12, r1)
            r9 = 3
            r10 = 0
            kotlinx.coroutines.l.d(r5, r6, r7, r8, r9, r10)
            rq0.y8 r12 = r3.G3()
            java.lang.String r5 = "<get-playbackControlUIC>(...)"
            kotlin.jvm.internal.o.f(r12, r5)
            r11.f374615d = r4
            java.lang.Object r12 = rq0.y8.k4(r12, r2, r11, r4, r1)
            if (r12 != r0) goto L48
            return r0
        L48:
            com.tencent.mm.ui.widget.dialog.i1 r12 = new com.tencent.mm.ui.widget.dialog.i1
            android.app.Activity r0 = r3.getContext()
            r12.<init>(r0, r4, r2)
            pq0.a0 r0 = r3.f4()
            java.lang.String r1 = "fromSeconds(...)"
            if (r0 == 0) goto L6a
            r5 = 4613937818241073152(0x4008000000000000, double:3.0)
            com.tencent.maas.model.time.MJTime r5 = com.tencent.maas.model.time.MJTime.fromSeconds(r5)
            kotlin.jvm.internal.o.f(r5, r1)
            boolean r0 = r0.e(r5)
            if (r0 != r4) goto L6a
            r0 = r4
            goto L6b
        L6a:
            r0 = r2
        L6b:
            pq0.a0 r5 = r3.f4()
            if (r5 == 0) goto L81
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            com.tencent.maas.model.time.MJTime r6 = com.tencent.maas.model.time.MJTime.fromSeconds(r6)
            kotlin.jvm.internal.o.f(r6, r1)
            boolean r1 = r5.e(r6)
            if (r1 != r4) goto L81
            r2 = r4
        L81:
            uo0.t r1 = new uo0.t
            r1.<init>(r2, r0)
            r12.f198461i = r1
            uo0.u r0 = new uo0.u
            r0.<init>(r3)
            r12.f198469q = r0
            r12.u()
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: uo0.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
