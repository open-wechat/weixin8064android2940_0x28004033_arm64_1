package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class x20 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f108943d;

    /* renamed from: e, reason: collision with root package name */
    public int f108944e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd2.d0 f108945f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d30 f108946g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x20(qd2.d0 d0Var, d30 d30Var, Continuation continuation) {
        super(2, continuation);
        this.f108945f = d0Var;
        this.f108946g = d30Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x20(this.f108945f, this.f108946g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x20) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bb  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f108944e
            r2 = 0
            com.tencent.mm.plugin.finder.live.plugin.d30 r3 = r10.f108946g
            qd2.d0 r4 = r10.f108945f
            r5 = 3
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L32
            if (r1 == r7) goto L2e
            if (r1 == r6) goto L25
            if (r1 != r5) goto L1d
            java.lang.Object r0 = r10.f108943d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r11)
            goto Ld3
        L1d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L25:
            java.lang.Object r1 = r10.f108943d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lb7
        L2e:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L98
        L32:
            kotlin.ResultKt.throwOnFailure(r11)
            wq4.dp2 r11 = new wq4.dp2
            r11.<init>()
            g32.i4 r1 = g32.i4.f235504a
            r8 = 7734(0x1e36, float:1.0838E-41)
            wq4.rq0 r1 = r1.a(r8)
            r11.set(r7, r1)
            wq4.gx1 r1 = r4.f335573v
            r9 = 4
            int r1 = r1.getInteger(r9)
            if (r1 != 0) goto L50
            r1 = r7
            goto L51
        L50:
            r1 = r6
        L51:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r11.set(r6, r1)
            r1 = 0
            wq4.gx1 r9 = r4.f335573v
            java.lang.String r1 = r9.getString(r1)
            r11.set(r5, r1)
            com.tencent.mm.modelbase.l r1 = new com.tencent.mm.modelbase.l
            r1.<init>()
            r1.f66577d = r8
            java.lang.String r8 = "/cgi-bin/micromsg-bin/findersubscribeprogramme"
            r1.f66576c = r8
            r1.f66574a = r11
            wq4.ep2 r11 = new wq4.ep2
            r11.<init>()
            r1.f66575b = r11
            com.tencent.mm.modelbase.o r11 = r1.a()
            java.lang.Class<pp2.b5> r1 = pp2.b5.class
            bv4.m r1 = bv4.n0.c(r1)
            pp2.b5 r1 = (pp2.b5) r1
            q42.e r1 = (q42.e) r1
            com.tencent.mm.modelbase.i r1 = r1.aa()
            r1.k(r11)
            kotlinx.coroutines.o0 r11 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r11 = kotlinx.coroutines.internal.b0.f293133a
            r10.f108944e = r7
            java.lang.Object r11 = m82.g.a(r1, r11, r10)
            if (r11 != r0) goto L98
            return r0
        L98:
            r1 = r11
            m82.h r1 = (m82.h) r1
            boolean r11 = r1 instanceof m82.i
            if (r11 == 0) goto Lb7
            th5.l r11 = r1.f303344a
            if (r11 != 0) goto La7
            th5.l r11 = r10.getContext()
        La7:
            com.tencent.mm.plugin.finder.live.plugin.w20 r7 = new com.tencent.mm.plugin.finder.live.plugin.w20
            r7.<init>(r1, r2, r4, r3)
            r10.f108943d = r1
            r10.f108944e = r6
            java.lang.Object r11 = kotlinx.coroutines.l.g(r11, r7, r10)
            if (r11 != r0) goto Lb7
            return r0
        Lb7:
            boolean r11 = r1 instanceof m82.b
            if (r11 == 0) goto Ld3
            th5.l r11 = r1.f303344a
            if (r11 != 0) goto Lc3
            th5.l r11 = r10.getContext()
        Lc3:
            com.tencent.mm.plugin.finder.live.plugin.v20 r4 = new com.tencent.mm.plugin.finder.live.plugin.v20
            r4.<init>(r1, r2, r3)
            r10.f108943d = r1
            r10.f108944e = r5
            java.lang.Object r11 = kotlinx.coroutines.l.g(r11, r4, r10)
            if (r11 != r0) goto Ld3
            return r0
        Ld3:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.x20.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
