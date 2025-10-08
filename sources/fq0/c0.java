package fq0;

import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f232709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f232710e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MovieTitleSegment f232711f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(c1 c1Var, MovieTitleSegment movieTitleSegment, Continuation continuation) {
        super(2, continuation);
        this.f232710e = c1Var;
        this.f232711f = movieTitleSegment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f232710e, this.f232711f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a2 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f232709d
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            fq0.c1 r6 = r9.f232710e
            if (r1 == 0) goto L27
            if (r1 == r5) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.throwOnFailure(r10)
            goto La3
        L17:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1f:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L62
        L23:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L4d
        L27:
            kotlin.ResultKt.throwOnFailure(r10)
            iq0.r r10 = r6.o4()
            dq0.b r1 = r6.B
            if (r1 == 0) goto L35
            java.lang.String r7 = r1.f215421b
            goto L36
        L35:
            r7 = r4
        L36:
            if (r1 == 0) goto L3b
            java.lang.String r1 = r1.f215422c
            goto L3c
        L3b:
            r1 = r4
        L3c:
            iq0.r r8 = r6.o4()
            com.tencent.maas.material.MJMaterialInfo r8 = r8.f271975g
            java.lang.String r8 = r8.f29674b
            r9.f232709d = r5
            java.lang.Object r10 = r10.j(r7, r1, r8, r9)
            if (r10 != r0) goto L4d
            return r0
        L4d:
            iq0.r r10 = r6.o4()
            dq0.b r1 = r6.B
            if (r1 == 0) goto L58
            java.lang.String r1 = r1.f215423d
            goto L59
        L58:
            r1 = r4
        L59:
            r9.f232709d = r3
            java.lang.Object r10 = r10.n(r1, r9)
            if (r10 != r0) goto L62
            return r0
        L62:
            iq0.r r10 = r6.o4()
            dq0.b r1 = r6.B
            if (r1 == 0) goto L7a
            java.lang.String r1 = r1.f215424e
            if (r1 == 0) goto L7a
            java.lang.String r3 = "None"
            boolean r3 = kotlin.jvm.internal.o.b(r1, r3)
            r3 = r3 ^ r5
            if (r3 == 0) goto L78
            r4 = r1
        L78:
            if (r4 != 0) goto L9a
        L7a:
            r1 = 0
            com.tencent.maas.moviecomposing.segments.MovieTitleSegment r3 = r9.f232711f
            if (r3 == 0) goto L92
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            com.tencent.maas.moviecomposing.Timeline r6 = r3.D()
            if (r6 == 0) goto L8b
            java.lang.Boolean r4 = com.tencent.maas.moviecomposing.segments.ElementSegment.a0(r3, r6)
        L8b:
            boolean r3 = r4.booleanValue()
            if (r3 != r5) goto L92
            goto L93
        L92:
            r5 = r1
        L93:
            if (r5 == 0) goto L98
            java.lang.String r4 = "BUILTIN_ANIM_PRESET_ID"
            goto L9a
        L98:
            java.lang.String r4 = "EMPTY_ANIM_PRESET_ID"
        L9a:
            r9.f232709d = r2
            java.lang.Object r10 = r10.k(r4, r9)
            if (r10 != r0) goto La3
            return r0
        La3:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.c0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
