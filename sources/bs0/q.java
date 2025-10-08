package bs0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f17664d;

    /* renamed from: e, reason: collision with root package name */
    public int f17665e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f17666f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f17666f = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f17666f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009a A[LOOP:0: B:28:0x0094->B:30:0x009a, LOOP_END] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f17665e
            r2 = 2
            r3 = 1
            bs0.d0 r4 = r6.f17666f
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r0 = r6.f17664d
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L73
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L33
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            ys0.o r7 = ys0.o.f439136a
            r6.f17665e = r3
            r1 = 0
            java.lang.String r3 = "cache_key_finder_album"
            java.lang.Object r7 = r7.c(r1, r3, r6)
            if (r7 != r0) goto L33
            return r0
        L33:
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto Lae
            oh5.g r1 = r4.f17604s
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L82
            android.app.Activity r1 = r4.getContext()
            java.lang.String r3 = "context"
            kotlin.jvm.internal.o.g(r1, r3)
            d05.z r3 = d05.z.f207384a
            boolean r5 = r1 instanceof androidx.appcompat.app.AppCompatActivity
            if (r5 == 0) goto L76
            androidx.appcompat.app.AppCompatActivity r1 = (androidx.appcompat.app.AppCompatActivity) r1
            d05.v r1 = r3.a(r1)
            java.lang.Class<os0.l> r3 = os0.l.class
            d05.c r1 = r1.c(r3)
            os0.l r1 = (os0.l) r1
            r6.f17664d = r7
            r6.f17665e = r2
            ls0.g5 r1 = ls0.g5.f299614a
            java.lang.Object r1 = r1.n(r7, r6)
            if (r1 != r0) goto L71
            return r0
        L71:
            r0 = r7
            r7 = r1
        L73:
            java.util.List r7 = (java.util.List) r7
            goto L83
        L76:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L82:
            r0 = r7
        L83:
            com.tencent.mm.mj_template.sns.compose.widget.l7 r1 = r4.f17610y
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = ph5.d0.q(r7, r3)
            r2.<init>(r3)
            java.util.Iterator r7 = r7.iterator()
        L94:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto Laa
            java.lang.Object r3 = r7.next()
            wq4.gm6 r3 = (wq4.gm6) r3
            com.tencent.mm.mj_template.sns.compose.widget.i5 r4 = com.tencent.mm.mj_template.sns.compose.widget.j5.f65901m
            com.tencent.mm.mj_template.sns.compose.widget.j5 r3 = r4.c(r3)
            r2.add(r3)
            goto L94
        Laa:
            r1.c(r2)
            r7 = r0
        Lae:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "loadNoRecommendList: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r0 = 0
            java.lang.String r1 = "MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r0)
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: bs0.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
