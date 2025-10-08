package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.ux3;

/* loaded from: classes9.dex */
public final class hv extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f112007d;

    /* renamed from: e, reason: collision with root package name */
    public Object f112008e;

    /* renamed from: f, reason: collision with root package name */
    public int f112009f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ux3 f112010g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ nv f112011h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv(ux3 ux3Var, nv nvVar, Continuation continuation) {
        super(2, continuation);
        this.f112010g = ux3Var;
        this.f112011h = nvVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hv(this.f112010g, this.f112011h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((hv) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f112009f
            java.lang.String r2 = "getService(...)"
            java.lang.Class<rw.u> r3 = rw.u.class
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L2a
            if (r1 == r5) goto L1e
            if (r1 != r4) goto L16
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb6
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            java.lang.Object r1 = r9.f112008e
            wq4.tx3 r1 = (wq4.tx3) r1
            java.lang.Object r7 = r9.f112007d
            com.tencent.mm.plugin.finder.live.widget.nv r7 = (com.tencent.mm.plugin.finder.live.widget.nv) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6a
        L2a:
            kotlin.ResultKt.throwOnFailure(r10)
            wq4.ux3 r10 = com.tencent.mm.plugin.finder.live.widget.qv.f112959i
            r10 = 4
            wq4.ux3 r1 = r9.f112010g
            java.util.LinkedList r10 = r1.getList(r10)
            if (r10 == 0) goto L40
            java.lang.Object r10 = ph5.n0.X(r10)
            wq4.tx3 r10 = (wq4.tx3) r10
            r1 = r10
            goto L41
        L40:
            r1 = r6
        L41:
            if (r1 == 0) goto Lb6
            bv4.m r10 = bv4.n0.c(r3)
            kotlin.jvm.internal.o.f(r10, r2)
            rw.u r10 = (rw.u) r10
            rw.w r10 = rw.u.e5(r10, r6, r5, r6)
            java.lang.String r7 = r1.getString(r5)
            com.tencent.mm.plugin.finder.live.widget.nv r8 = r9.f112011h
            r9.f112007d = r8
            r9.f112008e = r1
            r9.f112009f = r5
            tw.a r10 = (tw.a) r10
            tw.w r10 = r10.b()
            java.lang.Object r10 = r10.f(r7, r9)
            if (r10 != r0) goto L69
            return r0
        L69:
            r7 = r8
        L6a:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            r8 = 0
            if (r10 == 0) goto L88
            java.lang.String r10 = r1.getString(r5)
            java.lang.String r1 = r1.getString(r4)
            r9.f112007d = r6
            r9.f112008e = r6
            r9.f112009f = r4
            java.lang.Object r10 = r7.h(r10, r8, r1, r9)
            if (r10 != r0) goto Lb6
            return r0
        L88:
            bv4.m r10 = bv4.n0.c(r3)
            kotlin.jvm.internal.o.f(r10, r2)
            rw.u r10 = (rw.u) r10
            rw.w r10 = rw.u.e5(r10, r6, r5, r6)
            java.lang.String r0 = r1.getString(r5)
            boolean r10 = rw.w.U4(r10, r0, r6, r4, r6)
            r0 = 8
            if (r10 == 0) goto Lac
            android.widget.ImageView r10 = r7.f112636d
            r10.setVisibility(r0)
            com.tencent.mm.ui.widget.progress.RoundProgressBtn r10 = r7.f112637e
            r10.setVisibility(r0)
            goto Lb6
        Lac:
            android.widget.ImageView r10 = r7.f112636d
            r10.setVisibility(r8)
            com.tencent.mm.ui.widget.progress.RoundProgressBtn r10 = r7.f112637e
            r10.setVisibility(r0)
        Lb6:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.hv.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
