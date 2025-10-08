package wd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f390964d;

    /* renamed from: e, reason: collision with root package name */
    public int f390965e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.e1 f390966f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.e1 f390967g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t5 f390968h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(kotlinx.coroutines.e1 e1Var, kotlinx.coroutines.e1 e1Var2, t5 t5Var, Continuation continuation) {
        super(2, continuation);
        this.f390966f = e1Var;
        this.f390967g = e1Var2;
        this.f390968h = t5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m5(this.f390966f, this.f390967g, this.f390968h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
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
            int r1 = r4.f390965e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r0 = r4.f390964d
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
            r4.f390965e = r3
            kotlinx.coroutines.e1 r5 = r4.f390966f
            java.lang.Object r5 = r5.f(r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            wq4.a21 r5 = (wq4.a21) r5
            r4.f390964d = r5
            r4.f390965e = r2
            kotlinx.coroutines.e1 r1 = r4.f390967g
            java.lang.Object r1 = r1.f(r4)
            if (r1 != r0) goto L3d
            return r0
        L3d:
            r0 = r5
        L3e:
            wd2.t5 r5 = r4.f390968h
            boolean r1 = r5.E
            oh5.f0 r2 = oh5.f0.f319900a
            if (r1 == 0) goto L47
            return r2
        L47:
            com.tencent.mm.plugin.finder.live.widget.z2 r1 = r5.A
            boolean r1 = r1.f113757i
            if (r1 == 0) goto L56
            r5 = 0
            java.lang.String r0 = "FinderLiveVisitorAfterPagePlugin"
            java.lang.String r1 = "next live v2 shown, hide replay"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r5)
            return r2
        L56:
            com.tencent.mm.plugin.finder.live.widget.o3 r5 = r5.B
            r5.e(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.m5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
