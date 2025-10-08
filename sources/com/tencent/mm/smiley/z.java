package com.tencent.mm.smiley;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f182932d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f182933e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f182933e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f182933e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.io.IOException {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f182932d
            java.lang.String r2 = "MicroMsg.EmojiOcrService"
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            kotlin.ResultKt.throwOnFailure(r6)
            goto L35
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.sync.d r6 = com.tencent.mm.smiley.b0.f182738d
            r1 = r6
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            boolean r1 = r1.a()
            if (r1 != 0) goto L3b
            java.lang.String r1 = "wait working job to be finished"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r4)
            r5.f182932d = r3
            java.lang.Object r6 = kotlinx.coroutines.sync.c.a(r6, r4, r5, r3, r4)
            if (r6 != r0) goto L35
            return r0
        L35:
            java.lang.String r6 = "the job is finished, it's the time to close the Thread"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r4)
        L3b:
            kotlinx.coroutines.e2 r6 = com.tencent.mm.smiley.b0.f182736b
            if (r6 == 0) goto L42
            r6.close()
        L42:
            com.tencent.mm.smiley.b0.f182736b = r4
            kotlinx.coroutines.x0 r6 = com.tencent.mm.smiley.b0.f182737c
            kotlinx.coroutines.y0.e(r6, r4, r3, r4)
            java.lang.String r6 = "stop successfully"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r4)
            di5.a r6 = r5.f182933e
            r6.invoke()
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.smiley.z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
