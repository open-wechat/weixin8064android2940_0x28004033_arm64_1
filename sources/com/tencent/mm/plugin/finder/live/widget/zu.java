package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class zu extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f113834d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bv f113835e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu(bv bvVar, Continuation continuation) {
        super(2, continuation);
        this.f113835e = bvVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zu(this.f113835e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zu) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f113834d
            r2 = 0
            java.lang.String r3 = "FinderLiveRequestSongRvWidget"
            r4 = 1
            com.tencent.mm.plugin.finder.live.widget.bv r5 = r6.f113835e
            if (r1 == 0) goto L1a
            if (r1 != r4) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L34
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            r5.f111373i = r4
            java.lang.String r7 = "loading more"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r7, r2)
            di5.p r7 = r5.f111376l
            if (r7 == 0) goto L48
            com.tencent.mm.protobuf.g r1 = r5.f111374j
            r6.f113834d = r4
            java.lang.Object r7 = r7.invoke(r1, r6)
            if (r7 != r0) goto L34
            return r0
        L34:
            oh5.l r7 = (oh5.l) r7
            if (r7 == 0) goto L48
            java.lang.Object r0 = r7.f319907d
            com.tencent.mm.protobuf.g r0 = (com.tencent.mm.protobuf.g) r0
            r5.f111374j = r0
            java.lang.Object r7 = r7.f319908e
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r5.f111375k = r7
        L48:
            int r7 = r5.f111375k
            if (r7 != 0) goto L56
            java.lang.String r7 = "all data loaded"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r7, r2)
            di5.a r7 = r5.f111377m
            r7.invoke()
        L56:
            r7 = 0
            r5.f111373i = r7
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.zu.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
