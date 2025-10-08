package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.th1;

/* loaded from: classes3.dex */
public final class fz extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f111842d;

    /* renamed from: e, reason: collision with root package name */
    public int f111843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ th1 f111844f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f111845g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorActiveDetailWidget f111846h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz(th1 th1Var, long j16, FinderLiveVisitorActiveDetailWidget finderLiveVisitorActiveDetailWidget, Continuation continuation) {
        super(2, continuation);
        this.f111844f = th1Var;
        this.f111845g = j16;
        this.f111846h = finderLiveVisitorActiveDetailWidget;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fz(this.f111844f, this.f111845g, this.f111846h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fz) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f111843e
            r2 = 0
            com.tencent.mm.plugin.finder.live.widget.FinderLiveVisitorActiveDetailWidget r3 = r10.f111846h
            r4 = 1
            wq4.th1 r5 = r10.f111844f
            r6 = 3
            r7 = 2
            if (r1 == 0) goto L31
            if (r1 == r4) goto L2d
            if (r1 == r7) goto L25
            if (r1 != r6) goto L1d
            java.lang.Object r0 = r10.f111842d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lb8
        L1d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L25:
            java.lang.Object r1 = r10.f111842d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L9c
        L2d:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L7d
        L31:
            kotlin.ResultKt.throwOnFailure(r11)
            wq4.hz0 r11 = new wq4.hz0
            r11.<init>()
            r11.set(r7, r5)
            long r8 = r10.f111845g
            java.lang.Long r1 = java.lang.Long.valueOf(r8)
            r11.set(r6, r1)
            com.tencent.mm.modelbase.l r1 = new com.tencent.mm.modelbase.l
            r1.<init>()
            r8 = 9052(0x235c, float:1.2685E-41)
            r1.f66577d = r8
            java.lang.String r8 = "/cgi-bin/micromsg-bin/findergetaudienceliveinfo"
            r1.f66576c = r8
            r1.f66574a = r11
            wq4.iz0 r11 = new wq4.iz0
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
            r10.f111843e = r4
            java.lang.Object r11 = m82.g.a(r1, r11, r10)
            if (r11 != r0) goto L7d
            return r0
        L7d:
            r1 = r11
            m82.h r1 = (m82.h) r1
            boolean r11 = r1 instanceof m82.i
            if (r11 == 0) goto L9c
            th5.l r11 = r1.f303344a
            if (r11 != 0) goto L8c
            th5.l r11 = r10.getContext()
        L8c:
            com.tencent.mm.plugin.finder.live.widget.ez r4 = new com.tencent.mm.plugin.finder.live.widget.ez
            r4.<init>(r1, r2, r3, r5)
            r10.f111842d = r1
            r10.f111843e = r7
            java.lang.Object r11 = kotlinx.coroutines.l.g(r11, r4, r10)
            if (r11 != r0) goto L9c
            return r0
        L9c:
            boolean r11 = r1 instanceof m82.b
            if (r11 == 0) goto Lb8
            th5.l r11 = r1.f303344a
            if (r11 != 0) goto La8
            th5.l r11 = r10.getContext()
        La8:
            com.tencent.mm.plugin.finder.live.widget.dz r4 = new com.tencent.mm.plugin.finder.live.widget.dz
            r4.<init>(r1, r2, r3, r5)
            r10.f111842d = r1
            r10.f111843e = r6
            java.lang.Object r11 = kotlinx.coroutines.l.g(r11, r4, r10)
            if (r11 != r0) goto Lb8
            return r0
        Lb8:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.fz.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
