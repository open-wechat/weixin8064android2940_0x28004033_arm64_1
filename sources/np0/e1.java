package np0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f313099e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f313100f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(j2 j2Var, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f313099e = j2Var;
        this.f313100f = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(this.f313099e, this.f313100f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b7 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r7 = r17
            uh5.a r8 = uh5.a.f373049d
            int r0 = r7.f313098d
            oh5.f0 r9 = oh5.f0.f319900a
            pq0.a0 r1 = r7.f313100f
            java.lang.String r2 = "<get-playbackControlUIC>(...)"
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            np0.j2 r10 = r7.f313099e
            if (r0 == 0) goto L2f
            if (r0 == r6) goto L2b
            if (r0 == r4) goto L27
            if (r0 != r3) goto L1f
            kotlin.ResultKt.throwOnFailure(r18)
            goto Lb8
        L1f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L27:
            kotlin.ResultKt.throwOnFailure(r18)
            goto L81
        L2b:
            kotlin.ResultKt.throwOnFailure(r18)
            goto L43
        L2f:
            kotlin.ResultKt.throwOnFailure(r18)
            rq0.y8 r0 = r10.G3()
            kotlin.jvm.internal.o.f(r0, r2)
            r7.f313098d = r6
            r11 = 0
            java.lang.Object r0 = rq0.y8.k4(r0, r11, r7, r6, r5)
            if (r0 != r8) goto L43
            return r8
        L43:
            rq0.p5 r0 = r10.E3()
            zj0.l0 r0 = r0.O3()
            js0.m7 r0 = (js0.m7) r0
            kotlinx.coroutines.x0 r11 = r0.ga()
            r12 = 0
            r13 = 0
            js0.k4 r14 = new js0.k4
            r14.<init>(r0, r5)
            r15 = 3
            r16 = 0
            kotlinx.coroutines.l.d(r11, r12, r13, r14, r15, r16)
            oh5.l r0 = r1.P()
            java.lang.Object r6 = r0.f319907d
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            java.lang.Object r0 = r0.f319908e
            java.util.List r0 = (java.util.List) r0
            if (r6 != 0) goto L71
            return r9
        L71:
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293216c
            np0.d1 r11 = new np0.d1
            r11.<init>(r0, r10, r5)
            r7.f313098d = r4
            java.lang.Object r0 = kotlinx.coroutines.l.g(r6, r11, r7)
            if (r0 != r8) goto L81
            return r8
        L81:
            rq0.pb r0 = r10.L3()
            java.lang.String r4 = "<get-timelineUIC>(...)"
            kotlin.jvm.internal.o.f(r0, r4)
            android.app.Activity r4 = r10.getContext()
            r6 = 2131771542(0x7f104096, float:1.9174418E38)
            java.lang.String r4 = r4.getString(r6)
            java.lang.String r6 = "getString(...)"
            kotlin.jvm.internal.o.f(r4, r6)
            r0.l4(r4, r5)
            pq0.i0.m(r1)
            rq0.y8 r0 = r10.G3()
            kotlin.jvm.internal.o.f(r0, r2)
            r1 = 0
            r2 = 0
            r4 = 0
            r5 = 7
            r6 = 0
            r7.f313098d = r3
            r3 = r4
            r4 = r17
            java.lang.Object r0 = rq0.y8.T3(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r8) goto Lb8
            return r8
        Lb8:
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.narration.timeline.NarrationTimelineView r0 = r10.s4()
            r0.a()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: np0.e1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
