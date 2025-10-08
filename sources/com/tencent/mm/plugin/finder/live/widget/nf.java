package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class nf extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f112608d;

    /* renamed from: e */
    public /* synthetic */ Object f112609e;

    /* renamed from: f */
    public final /* synthetic */ eg f112610f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf(eg egVar, Continuation continuation) {
        super(2, continuation);
        this.f112610f = egVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        nf nfVar = new nf(this.f112610f, continuation);
        nfVar.f112609e = obj;
        return nfVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((nf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x008a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f112608d
            r2 = 0
            r3 = 3
            com.tencent.mm.plugin.finder.live.widget.eg r4 = r9.f112610f
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2f
            if (r1 == r6) goto L2b
            if (r1 == r5) goto L23
            if (r1 != r3) goto L1b
            java.lang.Object r0 = r9.f112609e
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto La2
        L1b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L23:
            java.lang.Object r1 = r9.f112609e
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L86
        L2b:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L67
        L2f:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.f112609e
            kotlinx.coroutines.x0 r10 = (kotlinx.coroutines.x0) r10
            wq4.kj1 r1 = new wq4.kj1
            r1.<init>()
            g32.i4 r7 = g32.i4.f235504a
            r8 = 11250(0x2bf2, float:1.5765E-41)
            wq4.rq0 r7 = r7.a(r8)
            r1.set(r6, r7)
            android.content.Context r7 = r4.getContext()
            java.lang.String r8 = "getContext(...)"
            kotlin.jvm.internal.o.f(r7, r8)
            java.lang.String r7 = np2.c.e(r7)
            r1.set(r5, r7)
            com.tencent.mm.modelbase.i r1 = r1.d()
            th5.l r10 = r10.getF7257e()
            r9.f112608d = r6
            java.lang.Object r10 = m82.g.a(r1, r10, r9)
            if (r10 != r0) goto L67
            return r0
        L67:
            r1 = r10
            m82.h r1 = (m82.h) r1
            boolean r10 = r1 instanceof m82.i
            if (r10 == 0) goto L86
            th5.l r10 = r1.f303344a
            if (r10 != 0) goto L76
            th5.l r10 = r9.getContext()
        L76:
            com.tencent.mm.plugin.finder.live.widget.mf r6 = new com.tencent.mm.plugin.finder.live.widget.mf
            r6.<init>(r1, r2, r4)
            r9.f112609e = r1
            r9.f112608d = r5
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r6, r9)
            if (r10 != r0) goto L86
            return r0
        L86:
            boolean r10 = r1 instanceof m82.b
            if (r10 == 0) goto La2
            th5.l r10 = r1.f303344a
            if (r10 != 0) goto L92
            th5.l r10 = r9.getContext()
        L92:
            com.tencent.mm.plugin.finder.live.widget.lf r5 = new com.tencent.mm.plugin.finder.live.widget.lf
            r5.<init>(r1, r2, r4)
            r9.f112609e = r1
            r9.f112608d = r3
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r5, r9)
            if (r10 != r0) goto La2
            return r0
        La2:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.nf.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
