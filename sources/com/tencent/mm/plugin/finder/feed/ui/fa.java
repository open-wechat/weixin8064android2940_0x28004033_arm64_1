package com.tencent.mm.plugin.finder.feed.ui;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class fa extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f104255d;

    /* renamed from: e, reason: collision with root package name */
    public int f104256e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveHistoryUI f104257f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(FinderLiveHistoryUI finderLiveHistoryUI, Continuation continuation) {
        super(2, continuation);
        this.f104257f = finderLiveHistoryUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fa(this.f104257f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fa) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a3  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f104256e
            com.tencent.mm.plugin.finder.feed.ui.FinderLiveHistoryUI r2 = r8.f104257f
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L2f
            if (r1 == r6) goto L2b
            if (r1 == r4) goto L23
            if (r1 != r3) goto L1b
            java.lang.Object r0 = r8.f104255d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lbb
        L1b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L23:
            java.lang.Object r1 = r8.f104255d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9f
        L2b:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L80
        L2f:
            kotlin.ResultKt.throwOnFailure(r9)
            wq4.f11 r9 = new wq4.f11
            r9.<init>()
            java.lang.String r1 = np2.c.e(r2)
            r9.set(r4, r1)
            java.lang.String r1 = np2.c.e(r2)
            r9.set(r3, r1)
            g32.i4 r1 = g32.i4.f235504a
            r7 = 9550(0x254e, float:1.3382E-41)
            wq4.rq0 r1 = r1.a(r7)
            r9.set(r6, r1)
            r1 = 8
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            r9.set(r1, r7)
            int r1 = r2.f103582s
            r7 = 5
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r9.set(r7, r1)
            r1 = 4
            int r7 = r2.f103583t
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r9.set(r1, r7)
            com.tencent.mm.protobuf.g r1 = r2.f103584u
            r7 = 6
            r9.set(r7, r1)
            com.tencent.mm.modelbase.i r9 = r9.d()
            r8.f104256e = r6
            java.lang.Object r9 = m82.g.c(r9, r5, r8, r6, r5)
            if (r9 != r0) goto L80
            return r0
        L80:
            r1 = r9
            m82.h r1 = (m82.h) r1
            boolean r9 = r1 instanceof m82.i
            if (r9 == 0) goto L9f
            th5.l r9 = r1.f303344a
            if (r9 != 0) goto L8f
            th5.l r9 = r8.getContext()
        L8f:
            com.tencent.mm.plugin.finder.feed.ui.ea r6 = new com.tencent.mm.plugin.finder.feed.ui.ea
            r6.<init>(r1, r5, r2)
            r8.f104255d = r1
            r8.f104256e = r4
            java.lang.Object r9 = kotlinx.coroutines.l.g(r9, r6, r8)
            if (r9 != r0) goto L9f
            return r0
        L9f:
            boolean r9 = r1 instanceof m82.b
            if (r9 == 0) goto Lbb
            th5.l r9 = r1.f303344a
            if (r9 != 0) goto Lab
            th5.l r9 = r8.getContext()
        Lab:
            com.tencent.mm.plugin.finder.feed.ui.da r4 = new com.tencent.mm.plugin.finder.feed.ui.da
            r4.<init>(r1, r5, r2)
            r8.f104255d = r1
            r8.f104256e = r3
            java.lang.Object r9 = kotlinx.coroutines.l.g(r9, r4, r8)
            if (r9 != r0) goto Lbb
            return r0
        Lbb:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.fa.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
