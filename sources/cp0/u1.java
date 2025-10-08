package cp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f205057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f205058e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205059f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(i1 i1Var, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f205058e = i1Var;
        this.f205059f = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u1(this.f205058e, this.f205059f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c6  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r7 = r18
            uh5.a r8 = uh5.a.f373049d
            int r0 = r7.f205057d
            pq0.a0 r9 = r7.f205059f
            r10 = 0
            java.lang.String r1 = "<get-playbackControlUIC>(...)"
            r2 = 2
            r3 = 0
            r4 = 1
            cp0.i1 r11 = r7.f205058e
            if (r0 == 0) goto L27
            if (r0 == r4) goto L23
            if (r0 != r2) goto L1b
            kotlin.ResultKt.throwOnFailure(r19)
            goto Lb3
        L1b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L23:
            kotlin.ResultKt.throwOnFailure(r19)
            goto L3a
        L27:
            kotlin.ResultKt.throwOnFailure(r19)
            rq0.y8 r0 = r11.G3()
            kotlin.jvm.internal.o.f(r0, r1)
            r7.f205057d = r4
            java.lang.Object r0 = rq0.y8.k4(r0, r10, r7, r4, r3)
            if (r0 != r8) goto L3a
            return r8
        L3a:
            r9.getClass()
            java.lang.Class<zj0.l0> r0 = zj0.l0.class
            bv4.m r0 = bv4.n0.c(r0)
            zj0.l0 r0 = (zj0.l0) r0
            js0.m7 r0 = (js0.m7) r0
            kotlinx.coroutines.x0 r12 = r0.ga()
            r13 = 0
            r14 = 0
            js0.z4 r15 = new js0.z4
            r15.<init>(r0, r3)
            r16 = 3
            r17 = 0
            kotlinx.coroutines.l.d(r12, r13, r14, r15, r16, r17)
            boolean r0 = r9.B()
            r4 = r0 ^ 1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "toggleImageDigiZoom: "
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r0 = " -> "
            r5.append(r0)
            r5.append(r4)
            java.lang.String r0 = r5.toString()
            java.lang.String r5 = "TimelineViewModel"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r3)
            r9.R(r4)
            rq0.pb r0 = r11.L3()
            java.lang.String r4 = "<get-timelineUIC>(...)"
            kotlin.jvm.internal.o.f(r0, r4)
            android.app.Activity r4 = r11.getContext()
            r5 = 2131771418(0x7f10401a, float:1.9174167E38)
            java.lang.String r4 = r4.getString(r5)
            java.lang.String r5 = "getString(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            r0.l4(r4, r3)
            rq0.y8 r0 = r11.G3()
            kotlin.jvm.internal.o.f(r0, r1)
            r1 = 0
            r3 = 0
            r4 = 0
            r5 = 7
            r6 = 0
            r7.f205057d = r2
            r2 = r3
            r3 = r4
            r4 = r18
            java.lang.Object r0 = rq0.y8.T3(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r8) goto Lb3
            return r8
        Lb3:
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r0 = r11.f65158w
            cp0.j r0 = (cp0.j) r0
            if (r0 == 0) goto Lbc
            r0.F()
        Lbc:
            boolean r0 = r9.B()
            if (r0 == 0) goto Lc6
            r0 = 2131771438(0x7f10402e, float:1.9174207E38)
            goto Lc9
        Lc6:
            r0 = 2131771437(0x7f10402d, float:1.9174205E38)
        Lc9:
            android.app.Activity r1 = r11.getContext()
            int[] r2 = new int[r10]
            mr0.q.a(r1, r0, r2)
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.u1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
