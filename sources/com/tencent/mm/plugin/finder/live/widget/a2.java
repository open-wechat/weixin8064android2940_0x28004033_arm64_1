package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f111205d;

    /* renamed from: e, reason: collision with root package name */
    public int f111206e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f2 f111207f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(f2 f2Var, Continuation continuation) {
        super(2, continuation);
        this.f111207f = f2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f111207f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f111206e
            r2 = 3
            com.tencent.mm.plugin.finder.live.widget.f2 r3 = r9.f111207f
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L2f
            if (r1 == r5) goto L2b
            if (r1 == r4) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r0 = r9.f111205d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb9
        L1b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L23:
            java.lang.Object r1 = r9.f111205d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L9d
        L2b:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7e
        L2f:
            kotlin.ResultKt.throwOnFailure(r10)
            wq4.ap1 r10 = new wq4.ap1
            r10.<init>()
            com.tencent.mm.plugin.finder.live.plugin.i r1 = r3.f111742b
            java.lang.Class<zd2.x0> r7 = zd2.x0.class
            androidx.lifecycle.c1 r1 = r1.P0(r7)
            zd2.x0 r1 = (zd2.x0) r1
            long r7 = r1.f444313m
            java.lang.Long r1 = java.lang.Long.valueOf(r7)
            r10.set(r4, r1)
            com.tencent.mm.modelbase.l r1 = new com.tencent.mm.modelbase.l
            r1.<init>()
            r7 = 9526(0x2536, float:1.3349E-41)
            r1.f66577d = r7
            java.lang.String r7 = "/cgi-bin/micromsg-bin/finderliveguidefollowadinfo"
            r1.f66576c = r7
            r1.f66574a = r10
            wq4.bp1 r10 = new wq4.bp1
            r10.<init>()
            r1.f66575b = r10
            com.tencent.mm.modelbase.o r10 = r1.a()
            java.lang.Class<pp2.b5> r1 = pp2.b5.class
            bv4.m r1 = bv4.n0.c(r1)
            pp2.b5 r1 = (pp2.b5) r1
            q42.e r1 = (q42.e) r1
            com.tencent.mm.modelbase.i r1 = r1.aa()
            r1.k(r10)
            r9.f111206e = r5
            java.lang.Object r10 = m82.g.c(r1, r6, r9, r5, r6)
            if (r10 != r0) goto L7e
            return r0
        L7e:
            r1 = r10
            m82.h r1 = (m82.h) r1
            boolean r10 = r1 instanceof m82.i
            if (r10 == 0) goto L9d
            th5.l r10 = r1.f303344a
            if (r10 != 0) goto L8d
            th5.l r10 = r9.getContext()
        L8d:
            com.tencent.mm.plugin.finder.live.widget.z1 r5 = new com.tencent.mm.plugin.finder.live.widget.z1
            r5.<init>(r1, r6, r3)
            r9.f111205d = r1
            r9.f111206e = r4
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r5, r9)
            if (r10 != r0) goto L9d
            return r0
        L9d:
            boolean r10 = r1 instanceof m82.b
            if (r10 == 0) goto Lb9
            th5.l r10 = r1.f303344a
            if (r10 != 0) goto La9
            th5.l r10 = r9.getContext()
        La9:
            com.tencent.mm.plugin.finder.live.widget.y1 r4 = new com.tencent.mm.plugin.finder.live.widget.y1
            r4.<init>(r1, r6, r3)
            r9.f111205d = r1
            r9.f111206e = r2
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r4, r9)
            if (r10 != r0) goto Lb9
            return r0
        Lb9:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.a2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
