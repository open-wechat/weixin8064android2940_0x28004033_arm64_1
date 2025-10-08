package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class nc0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f107544d;

    /* renamed from: e, reason: collision with root package name */
    public int f107545e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.e1 f107546f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.e1 f107547g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ uc0 f107548h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc0(kotlinx.coroutines.e1 e1Var, kotlinx.coroutines.e1 e1Var2, uc0 uc0Var, Continuation continuation) {
        super(2, continuation);
        this.f107546f = e1Var;
        this.f107547g = e1Var2;
        this.f107548h = uc0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new nc0(this.f107546f, this.f107547g, this.f107548h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((nc0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r4.f107545e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r0 = r4.f107544d
            wq4.a21 r0 = (wq4.a21) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3e
        L14:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1c:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L2e
        L20:
            kotlin.ResultKt.throwOnFailure(r5)
            r4.f107545e = r3
            kotlinx.coroutines.e1 r5 = r4.f107546f
            java.lang.Object r5 = r5.f(r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            wq4.a21 r5 = (wq4.a21) r5
            r4.f107544d = r5
            r4.f107545e = r2
            kotlinx.coroutines.e1 r1 = r4.f107547g
            java.lang.Object r1 = r1.f(r4)
            if (r1 != r0) goto L3d
            return r0
        L3d:
            r0 = r5
        L3e:
            com.tencent.mm.plugin.finder.live.plugin.uc0 r5 = r4.f107548h
            boolean r1 = r5.P
            oh5.f0 r2 = oh5.f0.f319900a
            if (r1 == 0) goto L47
            return r2
        L47:
            com.tencent.mm.plugin.finder.live.widget.z2 r1 = r5.I
            boolean r1 = r1.f113757i
            if (r1 == 0) goto L56
            r5 = 0
            java.lang.String r0 = "FinderLiveVisitorAfterPlugin"
            java.lang.String r1 = "next live v2 shown, hide replay"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r5)
            return r2
        L56:
            com.tencent.mm.plugin.finder.live.widget.o3 r5 = r5.f108518J
            r5.e(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.nc0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
