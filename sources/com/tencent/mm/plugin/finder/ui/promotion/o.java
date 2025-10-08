package com.tencent.mm.plugin.finder.ui.promotion;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f121950d;

    /* renamed from: e */
    public int f121951e;

    /* renamed from: f */
    public final /* synthetic */ t f121952f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(t tVar, Continuation continuation) {
        super(2, continuation);
        this.f121952f = tVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f121952f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a0  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f121951e
            java.lang.String r2 = "SimpleUIComponent"
            com.tencent.mm.plugin.finder.ui.promotion.t r3 = r10.f121952f
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L31
            if (r1 == r6) goto L27
            if (r1 == r5) goto L21
            if (r1 != r4) goto L19
            kotlin.ResultKt.throwOnFailure(r11)
            goto Le2
        L19:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L21:
            java.lang.Object r1 = r10.f121950d
            kotlin.ResultKt.throwOnFailure(r11)
            goto L9a
        L27:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.Result r11 = (kotlin.Result) r11
            java.lang.Object r11 = r11.getValue()
            goto L3d
        L31:
            kotlin.ResultKt.throwOnFailure(r11)
            r10.f121951e = r6
            java.lang.Object r11 = com.tencent.mm.plugin.finder.ui.promotion.t.B3(r3, r10)
            if (r11 != r0) goto L3d
            return r0
        L3d:
            r1 = r11
            boolean r11 = kotlin.Result.m318isSuccessimpl(r1)
            if (r11 == 0) goto L9a
            r11 = r1
            wq4.s01 r11 = (wq4.s01) r11
            java.lang.String r8 = r11.getString(r5)
            r3.f121973t = r8
            boolean r8 = r11.getBoolean(r4)
            r3.G3(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "request CgiGetFinderPromotionUser success, data: "
            r8.<init>(r9)
            java.util.LinkedList r6 = r11.getList(r6)
            int r6 = r6.size()
            r8.append(r6)
            java.lang.String r6 = ", lastBuffer: "
            r8.append(r6)
            java.lang.String r6 = r3.f121973t
            r8.append(r6)
            java.lang.String r6 = ", continueFlage: "
            r8.append(r6)
            boolean r6 = r3.f121974u
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r7)
            java.util.List r6 = com.tencent.mm.plugin.finder.ui.promotion.t.D3(r3, r11)
            kotlinx.coroutines.o0 r8 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r8 = kotlinx.coroutines.internal.b0.f293133a
            com.tencent.mm.plugin.finder.ui.promotion.l r9 = new com.tencent.mm.plugin.finder.ui.promotion.l
            r9.<init>(r3, r11, r6, r7)
            r10.f121950d = r1
            r10.f121951e = r5
            java.lang.Object r11 = kotlinx.coroutines.l.g(r8, r9, r10)
            if (r11 != r0) goto L9a
            return r0
        L9a:
            java.lang.Throwable r11 = kotlin.Result.m314exceptionOrNullimpl(r1)
            if (r11 == 0) goto Le2
            boolean r5 = r11 instanceof ch0.j
            if (r5 == 0) goto Lce
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "request CgiGetFinderPromotionUser fail, errType="
            r5.<init>(r6)
            ch0.j r11 = (ch0.j) r11
            int r6 = r11.f23797e
            r5.append(r6)
            java.lang.String r6 = " errCode="
            r5.append(r6)
            int r6 = r11.f23798f
            r5.append(r6)
            java.lang.String r6 = " fail:"
            r5.append(r6)
            java.lang.String r11 = r11.f23799g
            r5.append(r11)
            java.lang.String r11 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r11, r7)
        Lce:
            kotlinx.coroutines.o0 r11 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r11 = kotlinx.coroutines.internal.b0.f293133a
            com.tencent.mm.plugin.finder.ui.promotion.n r2 = new com.tencent.mm.plugin.finder.ui.promotion.n
            r2.<init>(r3, r7)
            r10.f121950d = r1
            r10.f121951e = r4
            java.lang.Object r11 = kotlinx.coroutines.l.g(r11, r2, r10)
            if (r11 != r0) goto Le2
            return r0
        Le2:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.promotion.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
