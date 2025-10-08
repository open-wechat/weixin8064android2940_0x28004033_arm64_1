package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.to1;

/* loaded from: classes.dex */
public final class gs extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f111924d;

    /* renamed from: e, reason: collision with root package name */
    public Object f111925e;

    /* renamed from: f, reason: collision with root package name */
    public int f111926f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ zs f111927g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ to1 f111928h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs(zs zsVar, to1 to1Var, Continuation continuation) {
        super(2, continuation);
        this.f111927g = zsVar;
        this.f111928h = to1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new gs(this.f111927g, this.f111928h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((gs) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f111926f
            r2 = 1
            if (r1 == 0) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r0 = r9.f111925e
            wq4.u05 r0 = (wq4.u05) r0
            java.lang.Object r1 = r9.f111924d
            com.tencent.mm.plugin.finder.live.widget.zs r1 = (com.tencent.mm.plugin.finder.live.widget.zs) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb3
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            kotlin.ResultKt.throwOnFailure(r10)
            wq4.to1 r10 = r9.f111928h
            r1 = 0
            int r10 = r10.getInteger(r1)
            com.tencent.mm.plugin.finder.live.widget.zs r3 = r9.f111927g
            java.util.LinkedList r4 = r3.K
            r5 = 0
            if (r4 == 0) goto L98
            java.util.Iterator r4 = r4.iterator()
            r6 = r1
        L34:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L58
            java.lang.Object r7 = r4.next()
            wq4.u05 r7 = (wq4.u05) r7
            r8 = 3
            com.tencent.mm.protobuf.f r7 = r7.getCustom(r8)
            wq4.to1 r7 = (wq4.to1) r7
            if (r7 == 0) goto L51
            int r7 = r7.getInteger(r1)
            if (r7 != r10) goto L51
            r7 = r2
            goto L52
        L51:
            r7 = r1
        L52:
            if (r7 == 0) goto L55
            goto L59
        L55:
            int r6 = r6 + 1
            goto L34
        L58:
            r6 = -1
        L59:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r6)
            int r4 = r10.intValue()
            java.util.LinkedList r6 = r3.K
            if (r6 == 0) goto L6a
            ji5.k r6 = ph5.c0.g(r6)
            goto L6f
        L6a:
            ji5.k r6 = new ji5.k
            r6.<init>(r1, r1)
        L6f:
            int r7 = r6.f280343e
            if (r4 > r7) goto L78
            int r6 = r6.f280342d
            if (r6 > r4) goto L78
            r1 = r2
        L78:
            if (r1 == 0) goto L7b
            goto L7c
        L7b:
            r10 = r5
        L7c:
            if (r10 == 0) goto L98
            int r10 = r10.intValue()
            oh5.l r1 = new oh5.l
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)
            java.util.LinkedList r6 = r3.K
            if (r6 == 0) goto L93
            java.lang.Object r10 = ph5.n0.Y(r6, r10)
            wq4.u05 r10 = (wq4.u05) r10
            goto L94
        L93:
            r10 = r5
        L94:
            r1.<init>(r4, r10)
            goto L99
        L98:
            r1 = r5
        L99:
            if (r1 == 0) goto La0
            java.lang.Object r10 = r1.f319908e
            wq4.u05 r10 = (wq4.u05) r10
            goto La1
        La0:
            r10 = r5
        La1:
            if (r10 == 0) goto Lc6
            r9.f111924d = r3
            r9.f111925e = r10
            r9.f111926f = r2
            java.lang.Object r1 = com.tencent.mm.plugin.finder.live.widget.zs.Q(r3, r10, r9)
            if (r1 != r0) goto Lb0
            return r0
        Lb0:
            r0 = r10
            r10 = r1
            r1 = r3
        Lb3:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lc6
            r1.getClass()
            com.tencent.mm.plugin.finder.live.widget.zr r10 = new com.tencent.mm.plugin.finder.live.widget.zr
            r10.<init>(r1, r0)
            ah0.v.V(r10)
        Lc6:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.gs.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
