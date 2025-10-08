package jr0;

import com.tencent.maas.camstudio.MJCamTemplateInfo;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f283017e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f283018f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ zj0.p0 f283019g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Long f283020h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MJCamTemplateInfo f283021i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(z7 z7Var, String str, zj0.p0 p0Var, Long l16, MJCamTemplateInfo mJCamTemplateInfo, Continuation continuation) {
        super(2, continuation);
        this.f283017e = z7Var;
        this.f283018f = str;
        this.f283019g = p0Var;
        this.f283020h = l16;
        this.f283021i = mJCamTemplateInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x2(this.f283017e, this.f283018f, this.f283019g, this.f283020h, this.f283021i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f283016d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r6 = r6.getValue()
            goto L43
        L16:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L34
        L22:
            kotlin.ResultKt.throwOnFailure(r6)
            jr0.z7 r6 = r5.f283017e
            java.lang.String r1 = r5.f283018f
            zj0.p0 r4 = r5.f283019g
            r5.f283016d = r3
            java.lang.Object r6 = jr0.z7.j(r6, r1, r4, r5)
            if (r6 != r0) goto L34
            return r0
        L34:
            com.tencent.maas.camstudio.MJCamTemplateOverridingParams r6 = (com.tencent.maas.camstudio.MJCamTemplateOverridingParams) r6
            zj0.p0 r1 = r5.f283019g
            java.lang.String r3 = r5.f283018f
            r5.f283016d = r2
            java.lang.Object r6 = r1.q0(r3, r6, r5)
            if (r6 != r0) goto L43
            return r0
        L43:
            jr0.z7 r0 = r5.f283017e
            java.lang.Object r1 = r0.K
            java.lang.String r2 = r5.f283018f
            com.tencent.maas.camstudio.MJCamTemplateInfo r3 = r5.f283021i
            monitor-enter(r1)
            java.util.HashMap r0 = r0.L     // Catch: java.lang.Throwable -> L92
            r0.put(r2, r3)     // Catch: java.lang.Throwable -> L92
            monitor-exit(r1)
            boolean r0 = kotlin.Result.m317isFailureimpl(r6)
            if (r0 == 0) goto L87
            java.lang.String r0 = "MicroMsg.ShootComposingCorePlugin"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "internalApplyTemplate >> but setTemplate is error "
            r1.<init>(r2)
            java.lang.String r2 = r5.f283018f
            r1.append(r2)
            r2 = 32
            r1.append(r2)
            java.lang.Long r3 = r5.f283020h
            r1.append(r3)
            r1.append(r2)
            java.lang.Throwable r2 = kotlin.Result.m314exceptionOrNullimpl(r6)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            kotlin.Result r6 = kotlin.Result.m310boximpl(r6)
            return r6
        L87:
            jr0.z7 r0 = r5.f283017e
            com.tencent.maas.camstudio.MJCamTemplateInfo r1 = r5.f283021i
            r0.M = r1
            kotlin.Result r6 = kotlin.Result.m310boximpl(r6)
            return r6
        L92:
            r6 = move-exception
            monitor-exit(r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.x2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
