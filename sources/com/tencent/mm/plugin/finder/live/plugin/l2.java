package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f107253d;

    /* renamed from: e, reason: collision with root package name */
    public int f107254e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l3 f107255f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(l3 l3Var, Continuation continuation) {
        super(2, continuation);
        this.f107255f = l3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l2(this.f107255f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            r22 = this;
            r0 = r22
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f107254e
            com.tencent.mm.plugin.finder.live.plugin.l3 r3 = r0.f107255f
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L33
            if (r2 == r6) goto L2d
            if (r2 == r5) goto L25
            if (r2 != r4) goto L1d
            java.lang.Object r1 = r0.f107253d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r23)
            goto L9b
        L1d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L25:
            java.lang.Object r2 = r0.f107253d
            m82.h r2 = (m82.h) r2
            kotlin.ResultKt.throwOnFailure(r23)
            goto L7f
        L2d:
            kotlin.ResultKt.throwOnFailure(r23)
            r2 = r23
            goto L61
        L33:
            kotlin.ResultKt.throwOnFailure(r23)
            g32.w0 r2 = new g32.w0
            r9 = 0
            r10 = 0
            java.lang.Class<zd2.v0> r8 = zd2.v0.class
            androidx.lifecycle.c1 r8 = r3.P0(r8)
            zd2.v0 r8 = (zd2.v0) r8
            java.lang.String r11 = r8.f444185n
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 2043(0x7fb, float:2.863E-42)
            r21 = 0
            r8 = r2
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r0.f107254e = r6
            java.lang.Object r2 = m82.g.c(r2, r7, r0, r6, r7)
            if (r2 != r1) goto L61
            return r1
        L61:
            m82.h r2 = (m82.h) r2
            boolean r6 = r2 instanceof m82.i
            if (r6 == 0) goto L7f
            th5.l r6 = r2.f303344a
            if (r6 != 0) goto L6f
            th5.l r6 = r22.getContext()
        L6f:
            com.tencent.mm.plugin.finder.live.plugin.k2 r8 = new com.tencent.mm.plugin.finder.live.plugin.k2
            r8.<init>(r2, r7, r3)
            r0.f107253d = r2
            r0.f107254e = r5
            java.lang.Object r3 = kotlinx.coroutines.l.g(r6, r8, r0)
            if (r3 != r1) goto L7f
            return r1
        L7f:
            boolean r3 = r2 instanceof m82.b
            if (r3 == 0) goto L9b
            th5.l r3 = r2.f303344a
            if (r3 != 0) goto L8b
            th5.l r3 = r22.getContext()
        L8b:
            com.tencent.mm.plugin.finder.live.plugin.j2 r5 = new com.tencent.mm.plugin.finder.live.plugin.j2
            r5.<init>(r2, r7)
            r0.f107253d = r2
            r0.f107254e = r4
            java.lang.Object r2 = kotlinx.coroutines.l.g(r3, r5, r0)
            if (r2 != r1) goto L9b
            return r1
        L9b:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.l2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
