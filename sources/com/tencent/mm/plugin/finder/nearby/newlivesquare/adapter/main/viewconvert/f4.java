package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f114737d;

    /* renamed from: e, reason: collision with root package name */
    public int f114738e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f114739f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(long j16, Continuation continuation) {
        super(2, continuation);
        this.f114739f = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f4(this.f114739f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f114738e
            long r2 = r9.f114739f
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 1
            if (r1 == 0) goto L2f
            if (r1 == r7) goto L2b
            if (r1 == r5) goto L23
            if (r1 != r4) goto L1b
            java.lang.Object r0 = r9.f114737d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb4
        L1b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L23:
            java.lang.Object r1 = r9.f114737d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L98
        L2b:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L79
        L2f:
            kotlin.ResultKt.throwOnFailure(r10)
            wq4.pa2 r10 = new wq4.pa2
            r10.<init>()
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            r10.set(r5, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            r10.set(r4, r1)
            com.tencent.mm.modelbase.l r1 = new com.tencent.mm.modelbase.l
            r1.<init>()
            r8 = 10243(0x2803, float:1.4354E-41)
            r1.f66577d = r8
            java.lang.String r8 = "/cgi-bin/micromsg-bin/findermodrecentwatchlive"
            r1.f66576c = r8
            r1.f66574a = r10
            wq4.qa2 r10 = new wq4.qa2
            r10.<init>()
            r1.f66575b = r10
            com.tencent.mm.modelbase.o r10 = r1.a()
            java.lang.Class<pp2.b5> r1 = pp2.b5.class
            bv4.m r1 = bv4.n0.c(r1)
            pp2.b5 r1 = (pp2.b5) r1
            q42.e r1 = (q42.e) r1
            com.tencent.mm.modelbase.i r1 = r1.aa()
            r1.k(r10)
            r9.f114738e = r7
            java.lang.Object r10 = m82.g.c(r1, r6, r9, r7, r6)
            if (r10 != r0) goto L79
            return r0
        L79:
            r1 = r10
            m82.h r1 = (m82.h) r1
            boolean r10 = r1 instanceof m82.i
            if (r10 == 0) goto L98
            th5.l r10 = r1.f303344a
            if (r10 != 0) goto L88
            th5.l r10 = r9.getContext()
        L88:
            com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.e4 r7 = new com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.e4
            r7.<init>(r1, r6, r2)
            r9.f114737d = r1
            r9.f114738e = r5
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r7, r9)
            if (r10 != r0) goto L98
            return r0
        L98:
            boolean r10 = r1 instanceof m82.b
            if (r10 == 0) goto Lb4
            th5.l r10 = r1.f303344a
            if (r10 != 0) goto La4
            th5.l r10 = r9.getContext()
        La4:
            com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.d4 r5 = new com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.d4
            r5.<init>(r1, r6, r2)
            r9.f114737d = r1
            r9.f114738e = r4
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r5, r9)
            if (r10 != r0) goto Lb4
            return r0
        Lb4:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.f4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
