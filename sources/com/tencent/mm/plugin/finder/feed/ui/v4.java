package com.tencent.mm.plugin.finder.feed.ui;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f104808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderGameLiveAuthUI f104809e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(FinderGameLiveAuthUI finderGameLiveAuthUI, Continuation continuation) {
        super(2, continuation);
        this.f104809e = finderGameLiveAuthUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v4(this.f104809e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f104808d
            r2 = 1
            r3 = 0
            com.tencent.mm.plugin.finder.feed.ui.FinderGameLiveAuthUI r4 = r6.f104809e
            if (r1 == 0) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r7)
            goto L28
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L18:
            kotlin.ResultKt.throwOnFailure(r7)
            kd2.g0 r7 = r4.f103467y
            if (r7 == 0) goto L2b
            r6.f104808d = r2
            java.lang.Object r7 = r7.g(r3, r6)
            if (r7 != r0) goto L28
            return r0
        L28:
            kd2.p r7 = (kd2.p) r7
            goto L2c
        L2b:
            r7 = r3
        L2c:
            boolean r0 = r7 instanceof kd2.m
            if (r0 == 0) goto L48
            java.lang.String r0 = r4.f103462t
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "startLiveCheck failed, errCode:"
            r1.<init>(r2)
            kd2.m r7 = (kd2.m) r7
            int r7 = r7.f288480a
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r3)
            goto La3
        L48:
            boolean r0 = r7 instanceof kd2.o
            if (r0 == 0) goto L5f
            java.lang.String r0 = r4.f103462t
            java.lang.String r1 = "startLiveCheck continueLive"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r3)
            kd2.g0 r0 = r4.f103467y
            if (r0 == 0) goto La3
            kd2.o r7 = (kd2.o) r7
            kd2.h r7 = r7.f288482a
            r0.b(r7)
            goto La3
        L5f:
            boolean r7 = r7 instanceof kd2.n
            if (r7 == 0) goto La3
            java.lang.String r7 = r4.f103462t
            java.lang.String r0 = "startLiveCheck success"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r0, r3)
            androidx.appcompat.app.AppCompatActivity r7 = r4.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.o.f(r7, r0)
            d05.z r0 = d05.z.f207384a
            d05.v r7 = r0.a(r7)
            java.lang.Class<com.tencent.mm.plugin.finder.live.viewmodel.h> r0 = com.tencent.mm.plugin.finder.live.viewmodel.h.class
            androidx.lifecycle.c1 r7 = r7.a(r0)
            com.tencent.mm.plugin.finder.live.viewmodel.h r7 = (com.tencent.mm.plugin.finder.live.viewmodel.h) r7
            java.lang.String r0 = r7.f110671d
            java.lang.String r1 = "jumpGamePostUI"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r3)
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L9c
            java.lang.String r3 = r7.f110673f     // Catch: java.lang.Throwable -> L9c
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L9c
            com.tencent.mm.plugin.finder.assist.a8 r3 = com.tencent.mm.plugin.finder.assist.a8.f96521a     // Catch: java.lang.Throwable -> L9c
            java.lang.String r7 = r7.f110672e     // Catch: java.lang.Throwable -> L9c
            android.content.Intent r5 = new android.content.Intent     // Catch: java.lang.Throwable -> L9c
            r5.<init>()     // Catch: java.lang.Throwable -> L9c
            r3.d(r2, r7, r5)     // Catch: java.lang.Throwable -> L9c
            goto La3
        L9c:
            r7 = move-exception
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r7, r1, r2)
        La3:
            r4.finish()
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.v4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
