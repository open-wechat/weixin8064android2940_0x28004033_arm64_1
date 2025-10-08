package com.tencent.mm.plugin.finder.ui.promotion;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f121956d;

    /* renamed from: e */
    public int f121957e;

    /* renamed from: f */
    public final /* synthetic */ t f121958f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, Continuation continuation) {
        super(2, continuation);
        this.f121958f = tVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f121958f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f121957e
            java.lang.String r2 = "SimpleUIComponent"
            r3 = 0
            com.tencent.mm.plugin.finder.ui.promotion.t r4 = r9.f121958f
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2a
            if (r1 == r6) goto L20
            if (r1 != r5) goto L18
            java.lang.Object r0 = r9.f121956d
            kotlin.ResultKt.throwOnFailure(r10)
            goto L94
        L18:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L20:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result r10 = (kotlin.Result) r10
            java.lang.Object r10 = r10.getValue()
            goto L36
        L2a:
            kotlin.ResultKt.throwOnFailure(r10)
            r9.f121957e = r6
            java.lang.Object r10 = com.tencent.mm.plugin.finder.ui.promotion.t.B3(r4, r9)
            if (r10 != r0) goto L36
            return r0
        L36:
            boolean r1 = kotlin.Result.m318isSuccessimpl(r10)
            if (r1 == 0) goto L95
            r1 = r10
            wq4.s01 r1 = (wq4.s01) r1
            java.lang.String r7 = r1.getString(r5)
            r4.f121973t = r7
            r7 = 3
            boolean r7 = r1.getBoolean(r7)
            r4.G3(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "request CgiGetFinderPromotionUser success, data: "
            r7.<init>(r8)
            java.util.LinkedList r6 = r1.getList(r6)
            int r6 = r6.size()
            r7.append(r6)
            java.lang.String r6 = ", lastBuffer: "
            r7.append(r6)
            java.lang.String r6 = r4.f121973t
            r7.append(r6)
            java.lang.String r6 = ", continueFlage: "
            r7.append(r6)
            boolean r6 = r4.f121974u
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r3)
            java.util.List r1 = com.tencent.mm.plugin.finder.ui.promotion.t.D3(r4, r1)
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r6 = kotlinx.coroutines.internal.b0.f293133a
            com.tencent.mm.plugin.finder.ui.promotion.q r7 = new com.tencent.mm.plugin.finder.ui.promotion.q
            r7.<init>(r4, r1, r3)
            r9.f121956d = r10
            r9.f121957e = r5
            java.lang.Object r1 = kotlinx.coroutines.l.g(r6, r7, r9)
            if (r1 != r0) goto L93
            return r0
        L93:
            r0 = r10
        L94:
            r10 = r0
        L95:
            java.lang.Throwable r10 = kotlin.Result.m314exceptionOrNullimpl(r10)
            if (r10 == 0) goto Lcc
            r0 = 0
            r4.f121976w = r0
            boolean r0 = r10 instanceof ch0.j
            if (r0 == 0) goto Lcc
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "request CgiGetFinderPromotionUser fail, errType="
            r0.<init>(r1)
            ch0.j r10 = (ch0.j) r10
            int r1 = r10.f23797e
            r0.append(r1)
            java.lang.String r1 = " errCode="
            r0.append(r1)
            int r1 = r10.f23798f
            r0.append(r1)
            java.lang.String r1 = " fail:"
            r0.append(r1)
            java.lang.String r10 = r10.f23799g
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r10, r3)
        Lcc:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.promotion.r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
