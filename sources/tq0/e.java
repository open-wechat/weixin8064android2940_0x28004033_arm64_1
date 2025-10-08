package tq0;

import com.tencent.maas.moviecomposing.segments.Segment;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class e extends l implements p {

    /* renamed from: d */
    public Object f366521d;

    /* renamed from: e */
    public int f366522e;

    /* renamed from: f */
    public final /* synthetic */ op0.c f366523f;

    /* renamed from: g */
    public final /* synthetic */ g f366524g;

    /* renamed from: h */
    public final /* synthetic */ Segment f366525h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(op0.c cVar, g gVar, Segment segment, Continuation continuation) {
        super(2, continuation);
        this.f366523f = cVar;
        this.f366524g = gVar;
        this.f366525h = segment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f366523f, this.f366524g, this.f366525h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0087 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r9 = uh5.a.f373049d
            int r0 = r12.f366522e
            r7 = 3
            r1 = 2
            com.tencent.maas.moviecomposing.segments.Segment r2 = r12.f366525h
            r3 = 1
            tq0.g r10 = r12.f366524g
            if (r0 == 0) goto L2d
            if (r0 == r3) goto L29
            if (r0 == r1) goto L20
            if (r0 != r7) goto L18
            kotlin.ResultKt.throwOnFailure(r13)
            goto L88
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.Object r0 = r12.f366521d
            com.tencent.maas.model.time.MJTime r0 = (com.tencent.maas.model.time.MJTime) r0
            kotlin.ResultKt.throwOnFailure(r13)
            r2 = r0
            goto L70
        L29:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L44
        L2d:
            kotlin.ResultKt.throwOnFailure(r13)
            op0.c r0 = r12.f366523f
            boolean r0 = r0.b()
            if (r0 == 0) goto L44
            r12.f366522e = r3
            java.lang.String r0 = "onTimbreAudition"
            java.lang.Object r0 = r10.j(r2, r0, r12)
            if (r0 != r9) goto L44
            return r9
        L44:
            com.tencent.maas.model.time.MJTime r8 = r2.A()
            java.lang.String r0 = "getPresentationStartTime(...)"
            kotlin.jvm.internal.o.f(r8, r0)
            rq0.y8 r0 = r10.f366536d
            com.tencent.maas.model.time.MJTimeRange r2 = r2.B()
            java.lang.String r4 = "getPresentationTimeRange(...)"
            kotlin.jvm.internal.o.f(r2, r4)
            r0.g4(r2, r3)
            rq0.y8 r0 = r10.f366536d
            r2 = 0
            r3 = 0
            r5 = 5
            r6 = 0
            r12.f366521d = r8
            r12.f366522e = r1
            r1 = r2
            r2 = r8
            r4 = r12
            java.lang.Object r0 = rq0.y8.T3(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r9) goto L6f
            return r9
        L6f:
            r2 = r8
        L70:
            rq0.y8 r0 = r10.f366536d
            r1 = 0
            r3 = 1
            r4 = 0
            r5 = 0
            r8 = 25
            r11 = 0
            r6 = 0
            r12.f366521d = r6
            r12.f366522e = r7
            r6 = r12
            r7 = r8
            r8 = r11
            java.lang.Object r0 = rq0.y8.i4(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 != r9) goto L88
            return r9
        L88:
            rq0.y8 r0 = r10.f366536d
            com.tencent.maas.model.time.MJTimeRange r1 = com.tencent.maas.model.time.MJTimeRange.PositiveInfiniteTimeRange
            java.lang.String r2 = "PositiveInfiniteTimeRange"
            kotlin.jvm.internal.o.f(r1, r2)
            r2 = 0
            r0.g4(r1, r2)
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tq0.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
