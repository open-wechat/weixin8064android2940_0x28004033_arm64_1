package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f283043d;

    /* renamed from: e, reason: collision with root package name */
    public int f283044e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f283045f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f283046g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(z7 z7Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f283045f = z7Var;
        this.f283046g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y2(this.f283045f, this.f283046g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f283044e
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L2e
            if (r1 == r6) goto L2a
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r0 = r9.f283043d
            com.tencent.maas.camerafun.MJRecordingFinishInfo r0 = (com.tencent.maas.camerafun.MJRecordingFinishInfo) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L74
        L19:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L21:
            java.lang.Object r1 = r9.f283043d
            com.tencent.maas.camerafun.MJRecordingFinishInfo r1 = (com.tencent.maas.camerafun.MJRecordingFinishInfo) r1
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r1
            goto L53
        L2a:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L40
        L2e:
            kotlin.ResultKt.throwOnFailure(r10)
            jr0.z7 r10 = r9.f283045f
            zj0.p0 r10 = r10.H
            if (r10 == 0) goto L43
            r9.f283044e = r6
            java.lang.Object r10 = r10.u0(r5, r9)
            if (r10 != r0) goto L40
            return r0
        L40:
            com.tencent.maas.camerafun.MJRecordingFinishInfo r10 = (com.tencent.maas.camerafun.MJRecordingFinishInfo) r10
            goto L44
        L43:
            r10 = r2
        L44:
            jr0.z7 r1 = r9.f283045f
            r9.f283043d = r10
            r9.f283044e = r4
            java.lang.String r4 = "interruptRecordingInternal"
            java.lang.Object r1 = jr0.z7.b(r1, r4, r5, r9)
            if (r1 != r0) goto L53
            return r0
        L53:
            jr0.z7 r1 = r9.f283045f
            com.tencent.maas.camstudio.MJCamTemplateInfo r1 = r1.M
            if (r1 == 0) goto L60
            boolean r1 = r1.isHasAIGCFeature()
            if (r1 != r6) goto L60
            r5 = r6
        L60:
            if (r5 == 0) goto L75
            boolean r1 = r9.f283046g
            if (r1 != 0) goto L75
            jr0.z7 r1 = r9.f283045f
            r9.f283043d = r10
            r9.f283044e = r3
            java.lang.Object r1 = jr0.z7.i(r1, r9)
            if (r1 != r0) goto L73
            return r0
        L73:
            r0 = r10
        L74:
            r10 = r0
        L75:
            if (r10 == 0) goto L98
            java.lang.String r10 = r10.f29330a
            if (r10 == 0) goto L98
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L8a
            boolean r10 = com.tencent.mm.vfs.w6.h(r10)     // Catch: java.lang.Throwable -> L8a
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)     // Catch: java.lang.Throwable -> L8a
            goto L95
        L8a:
            r10 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)
        L95:
            kotlin.Result.m310boximpl(r10)
        L98:
            jr0.z7 r10 = r9.f283045f
            xq0.z r10 = r10.f283094d
            com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout r10 = (com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout) r10
            kotlinx.coroutines.x0 r3 = r10.getScope()
            kotlinx.coroutines.o0 r0 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r4 = kotlinx.coroutines.internal.b0.f293133a
            r5 = 0
            xq0.t7 r6 = new xq0.t7
            r6.<init>(r10, r2)
            r7 = 2
            r8 = 0
            kotlinx.coroutines.l.d(r3, r4, r5, r6, r7, r8)
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.y2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
