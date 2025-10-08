package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class af extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f105969d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f105970e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f105971f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ vf f105972g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(qb2.fd fdVar, vf vfVar, Continuation continuation) {
        super(2, continuation);
        this.f105971f = fdVar;
        this.f105972g = vfVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        af afVar = new af(this.f105971f, this.f105972g, continuation);
        afVar.f105970e = obj;
        return afVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((af) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f105969d
            r2 = 1
            java.lang.String r3 = "#onStickTopShowingTitleMsgReceived timeout finally"
            com.tencent.mm.plugin.finder.live.plugin.vf r4 = r11.f105972g
            java.lang.String r5 = "Finder.LiveCommentPlugin"
            r6 = 0
            if (r1 == 0) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r0 = r11.f105970e
            kotlinx.coroutines.x0 r0 = (kotlinx.coroutines.x0) r0
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: kotlinx.coroutines.v3 -> L8a java.lang.Throwable -> L9c
            goto L75
        L18:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L20:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.f105970e
            kotlinx.coroutines.x0 r12 = (kotlinx.coroutines.x0) r12
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r7 = "#onStickTopShowingTitleMsgReceived timeout start content="
            r1.<init>(r7)
            qb2.fd r7 = r11.f105971f
            java.lang.String r8 = r7.j()
            r1.append(r8)
            java.lang.String r8 = " contentExtend="
            r1.append(r8)
            java.lang.String r8 = r7.v()
            r1.append(r8)
            java.lang.String r8 = " msgType="
            r1.append(r8)
            int r8 = r7.getType()
            r1.append(r8)
            java.lang.String r8 = " seq="
            r1.append(r8)
            long r8 = r7.l()
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r6)
            com.tencent.mm.plugin.finder.live.plugin.ze r1 = new com.tencent.mm.plugin.finder.live.plugin.ze     // Catch: java.lang.Throwable -> L84 kotlinx.coroutines.v3 -> L89
            r1.<init>(r4, r7, r6)     // Catch: java.lang.Throwable -> L84 kotlinx.coroutines.v3 -> L89
            r11.f105970e = r12     // Catch: java.lang.Throwable -> L84 kotlinx.coroutines.v3 -> L89
            r11.f105969d = r2     // Catch: java.lang.Throwable -> L84 kotlinx.coroutines.v3 -> L89
            r7 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r1 = kotlinx.coroutines.y3.b(r7, r1, r11)     // Catch: java.lang.Throwable -> L84 kotlinx.coroutines.v3 -> L89
            if (r1 != r0) goto L74
            return r0
        L74:
            r0 = r12
        L75:
            com.tencent.mm.sdk.platformtools.m2.j(r5, r3, r6)
            boolean r12 = kotlinx.coroutines.y0.h(r0)
            if (r12 == 0) goto L99
        L7e:
            com.tencent.mm.plugin.finder.live.plugin.ae r12 = com.tencent.mm.plugin.finder.live.plugin.vf.f108684y0
            r4.F1()
            goto L99
        L84:
            r0 = move-exception
            r10 = r0
            r0 = r12
            r12 = r10
            goto L9d
        L89:
            r0 = r12
        L8a:
            java.lang.String r12 = "#onStickTopShowingTitleMsgReceived timeout catch"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r12, r6)     // Catch: java.lang.Throwable -> L9c
            com.tencent.mm.sdk.platformtools.m2.j(r5, r3, r6)
            boolean r12 = kotlinx.coroutines.y0.h(r0)
            if (r12 == 0) goto L99
            goto L7e
        L99:
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        L9c:
            r12 = move-exception
        L9d:
            com.tencent.mm.sdk.platformtools.m2.j(r5, r3, r6)
            boolean r0 = kotlinx.coroutines.y0.h(r0)
            if (r0 == 0) goto Lab
            com.tencent.mm.plugin.finder.live.plugin.ae r0 = com.tencent.mm.plugin.finder.live.plugin.vf.f108684y0
            r4.F1()
        Lab:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.af.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
