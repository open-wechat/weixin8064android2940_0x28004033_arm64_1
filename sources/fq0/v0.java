package fq0;

import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f232799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f232800e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MovieTitleSegment f232801f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(c1 c1Var, MovieTitleSegment movieTitleSegment, Continuation continuation) {
        super(2, continuation);
        this.f232800e = c1Var;
        this.f232801f = movieTitleSegment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f232800e, this.f232801f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r14.f232799d
            r2 = 3
            r3 = 2
            fq0.c1 r4 = r14.f232800e
            r5 = 1
            if (r1 == 0) goto L25
            if (r1 == r5) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r15)
            goto L6c
        L15:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1d:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L44
        L21:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L35
        L25:
            kotlin.ResultKt.throwOnFailure(r15)
            rq0.y8 r15 = r4.G3()
            r14.f232799d = r5
            java.lang.Object r15 = r15.j4(r14)
            if (r15 != r0) goto L35
            return r0
        L35:
            rq0.k9 r15 = r4.J3()
            r14.f232799d = r3
            r1 = 0
            r3 = 0
            java.lang.Object r15 = rq0.k9.W3(r15, r1, r14, r5, r3)
            if (r15 != r0) goto L44
            return r0
        L44:
            rq0.y8 r5 = r4.G3()
            java.lang.String r15 = "<get-playbackControlUIC>(...)"
            kotlin.jvm.internal.o.f(r5, r15)
            r6 = 0
            com.tencent.maas.moviecomposing.segments.MovieTitleSegment r15 = r14.f232801f
            com.tencent.maas.model.time.MJTime r7 = r15.A()
            java.lang.String r1 = "getPresentationStartTime(...)"
            kotlin.jvm.internal.o.f(r7, r1)
            r8 = 1
            r9 = 0
            com.tencent.maas.model.time.MJTimeRange r10 = r15.B()
            r12 = 9
            r13 = 0
            r14.f232799d = r2
            r11 = r14
            java.lang.Object r15 = rq0.y8.i4(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L6c
            return r0
        L6c:
            oh5.f0 r15 = oh5.f0.f319900a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.v0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
