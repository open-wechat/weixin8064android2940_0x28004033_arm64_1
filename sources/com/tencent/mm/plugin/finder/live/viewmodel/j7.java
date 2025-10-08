package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w7 f110713e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(w7 w7Var, Continuation continuation) {
        super(2, continuation);
        this.f110713e = w7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j7(this.f110713e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f110712d
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            kotlin.ResultKt.throwOnFailure(r7)
            goto Lbc
        Le:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L16:
            kotlin.ResultKt.throwOnFailure(r7)
            r6.f110712d = r2
            com.tencent.mm.plugin.finder.live.viewmodel.w7 r7 = r6.f110713e
            r7.getClass()
            kotlinx.coroutines.r r1 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r3 = uh5.f.b(r6)
            r1.<init>(r3, r2)
            r1.j()
            com.tencent.mm.plugin.finder.live.widget.so r3 = r7.E3()
            r4 = 0
            if (r3 == 0) goto L49
            java.lang.String r3 = r3.P3()
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r5 != 0) goto L45
            boolean r3 = com.tencent.mm.vfs.w6.k(r3)
            if (r3 == 0) goto L45
            r3 = r2
            goto L46
        L45:
            r3 = r4
        L46:
            if (r3 != r2) goto L49
            goto L4a
        L49:
            r2 = r4
        L4a:
            r3 = 0
            java.lang.String r4 = "Finder.FinderLivePostUIC"
            java.lang.String r5 = ""
            if (r2 == 0) goto L89
            com.tencent.mm.plugin.finder.live.viewmodel.m6 r2 = com.tencent.mm.plugin.finder.live.viewmodel.m6.f110800d
            r1.l(r2)
            com.tencent.mm.plugin.finder.live.widget.so r2 = r7.E3()
            if (r2 == 0) goto L60
            java.lang.String r5 = r2.P3()
        L60:
            java.lang.String r2 = "choose live cover:"
            java.lang.String r2 = r2.concat(r5)
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r3)
            java.lang.Class<w00.e> r2 = w00.e.class
            bv4.m r2 = bv4.n0.c(r2)
            w00.e r2 = (w00.e) r2
            rj2.p r2 = (rj2.p) r2
            r2.getClass()
            im2.e0 r2 = im2.e0.f270956a
            android.app.Activity r3 = r7.getContext()
            java.lang.String r3 = np2.c.e(r3)
            com.tencent.mm.plugin.finder.live.viewmodel.n6 r4 = new com.tencent.mm.plugin.finder.live.viewmodel.n6
            r4.<init>(r1, r5, r7)
            r2.v(r5, r3, r4)
            goto Lb5
        L89:
            com.tencent.mm.plugin.finder.live.widget.so r7 = r7.E3()
            if (r7 == 0) goto L94
            java.lang.String r7 = r7.P3()
            goto L95
        L94:
            r7 = r5
        L95:
            java.lang.String r2 = "[dealWithCoverUrl] upload end, defaultThumbUrl:"
            java.lang.String r2 = r2.concat(r7)
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r3)
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
            com.tencent.mm.plugin.finder.live.viewmodel.c6 r2 = new com.tencent.mm.plugin.finder.live.viewmodel.c6
            r2.<init>(r7, r7, r5, r5)
            java.lang.Object r2 = kotlin.Result.m311constructorimpl(r2)
            r1.resumeWith(r2)
            java.lang.String r2 = "choose default cover:"
            java.lang.String r7 = r2.concat(r7)
            com.tencent.mm.sdk.platformtools.m2.j(r4, r7, r3)
        Lb5:
            java.lang.Object r7 = r1.i()
            if (r7 != r0) goto Lbc
            return r0
        Lbc:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.j7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
