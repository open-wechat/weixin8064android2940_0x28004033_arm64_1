package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ck0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f106245d;

    /* renamed from: e */
    public /* synthetic */ Object f106246e;

    /* renamed from: f */
    public final /* synthetic */ mk0 f106247f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck0(mk0 mk0Var, Continuation continuation) {
        super(2, continuation);
        this.f106247f = mk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        ck0 ck0Var = new ck0(this.f106247f, continuation);
        ck0Var.f106246e = obj;
        return ck0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ck0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0099  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f106245d
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            com.tencent.mm.plugin.finder.live.plugin.mk0 r7 = r0.f106247f
            if (r2 == 0) goto L33
            if (r2 == r5) goto L2d
            if (r2 == r4) goto L25
            if (r2 != r3) goto L1d
            java.lang.Object r1 = r0.f106246e
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r22)
            goto Lb1
        L1d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L25:
            java.lang.Object r2 = r0.f106246e
            m82.h r2 = (m82.h) r2
            kotlin.ResultKt.throwOnFailure(r22)
            goto L95
        L2d:
            kotlin.ResultKt.throwOnFailure(r22)
            r2 = r22
            goto L77
        L33:
            kotlin.ResultKt.throwOnFailure(r22)
            java.lang.Object r2 = r0.f106246e
            r8 = r2
            kotlinx.coroutines.x0 r8 = (kotlinx.coroutines.x0) r8
            md2.k4 r2 = md2.k4.f304092a
            boolean r2 = r2.A1()
            if (r2 != 0) goto L4f
            r9 = 0
            r10 = 0
            com.tencent.mm.plugin.finder.live.plugin.zj0 r11 = new com.tencent.mm.plugin.finder.live.plugin.zj0
            r11.<init>(r7, r6)
            r12 = 3
            r13 = 0
            kotlinx.coroutines.l.b(r8, r9, r10, r11, r12, r13)
        L4f:
            qp2.j r2 = r7.t1()
            android.view.ViewGroup r8 = r7.f3734d
            android.content.Context r15 = r8.getContext()
            java.lang.String r8 = "getContext(...)"
            kotlin.jvm.internal.o.f(r15, r8)
            r16 = 0
            r17 = 0
            r19 = 6
            r20 = 0
            r14 = r2
            qp2.j.r(r14, r15, r16, r17, r19, r20)
            kotlinx.coroutines.o0 r8 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r8 = kotlinx.coroutines.internal.b0.f293133a
            r0.f106245d = r5
            java.lang.Object r2 = m82.g.a(r2, r8, r0)
            if (r2 != r1) goto L77
            return r1
        L77:
            m82.h r2 = (m82.h) r2
            boolean r5 = r2 instanceof m82.i
            if (r5 == 0) goto L95
            th5.l r5 = r2.f303344a
            if (r5 != 0) goto L85
            th5.l r5 = r21.getContext()
        L85:
            com.tencent.mm.plugin.finder.live.plugin.bk0 r8 = new com.tencent.mm.plugin.finder.live.plugin.bk0
            r8.<init>(r2, r6, r7)
            r0.f106246e = r2
            r0.f106245d = r4
            java.lang.Object r4 = kotlinx.coroutines.l.g(r5, r8, r0)
            if (r4 != r1) goto L95
            return r1
        L95:
            boolean r4 = r2 instanceof m82.b
            if (r4 == 0) goto Lb1
            th5.l r4 = r2.f303344a
            if (r4 != 0) goto La1
            th5.l r4 = r21.getContext()
        La1:
            com.tencent.mm.plugin.finder.live.plugin.ak0 r5 = new com.tencent.mm.plugin.finder.live.plugin.ak0
            r5.<init>(r2, r6, r7)
            r0.f106246e = r2
            r0.f106245d = r3
            java.lang.Object r2 = kotlinx.coroutines.l.g(r4, r5, r0)
            if (r2 != r1) goto Lb1
            return r1
        Lb1:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.ck0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
