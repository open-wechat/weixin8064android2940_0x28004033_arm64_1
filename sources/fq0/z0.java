package fq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f232811d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f232812e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f232813f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(c1 c1Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f232812e = c1Var;
        this.f232813f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f232812e, this.f232813f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f232811d
            fq0.c1 r2 = r7.f232812e
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            kotlin.ResultKt.throwOnFailure(r8)
            goto L29
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L17:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.q2 r8 = r2.N
            if (r8 == 0) goto L29
            r7.f232811d = r3
            kotlinx.coroutines.b3 r8 = (kotlinx.coroutines.b3) r8
            java.lang.Object r8 = r8.S(r7)
            if (r8 != r0) goto L29
            return r0
        L29:
            oh5.g r8 = r2.I
            oh5.n r8 = (oh5.n) r8
            java.lang.Object r8 = r8.getValue()
            eq0.i r8 = (eq0.i) r8
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r0 = r2.f65158w
            fq0.a0 r0 = (fq0.a0) r0
            r1 = 0
            java.lang.String r2 = r7.f232813f
            if (r0 == 0) goto L70
            java.lang.String r4 = "currentTitle"
            kotlin.jvm.internal.o.g(r2, r4)
            aq0.b r0 = r0.f232699x1
            java.util.ArrayList r0 = r0.f347609d
            java.util.Iterator r0 = r0.iterator()
        L49:
            boolean r4 = r0.hasNext()
            r5 = 0
            if (r4 == 0) goto L5c
            java.lang.Object r4 = r0.next()
            r6 = r4
            dq0.a r6 = (dq0.a) r6
            boolean r6 = r6.f215419b
            if (r6 == 0) goto L49
            goto L5d
        L5c:
            r4 = r5
        L5d:
            dq0.a r4 = (dq0.a) r4
            if (r4 == 0) goto L69
            wq4.m95 r0 = r4.f215418a
            if (r0 == 0) goto L69
            java.lang.String r5 = r0.getString(r1)
        L69:
            boolean r0 = kotlin.jvm.internal.o.b(r2, r5)
            if (r0 == 0) goto L70
            goto L71
        L70:
            r3 = r1
        L71:
            r8.getClass()
            java.lang.String r0 = "text"
            kotlin.jvm.internal.o.g(r2, r0)
            boolean r0 = qr0.k.a()
            if (r0 != 0) goto L81
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
        L81:
            r8.f223097h = r2
            if (r3 == 0) goto L8b
            r8.f223096g = r2
            r8.b()
            goto Lc5
        L8b:
            int r0 = r2.length()
            r2 = 3
            if (r0 >= r2) goto Lab
            java.lang.String r0 = ""
            r8.f223096g = r0
            r8.b()
            eq0.b r0 = new eq0.b
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            r0.<init>(r1, r2)
            eq0.a r8 = r8.f223092c
            fq0.q0 r8 = (fq0.q0) r8
            r8.a(r0)
            goto Lc5
        Lab:
            kotlinx.coroutines.x0 r0 = r8.f223098i
            if (r0 != 0) goto Lc5
            kotlinx.coroutines.o0 r0 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r0 = kotlinx.coroutines.internal.b0.f293133a
            kotlinx.coroutines.x0 r0 = kotlinx.coroutines.y0.a(r0)
            r8.f223098i = r0
            android.os.Handler r0 = r8.f223101l
            eq0.d r1 = new eq0.d
            r1.<init>(r8)
            r2 = 0
            r0.postDelayed(r1, r2)
        Lc5:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.z0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
