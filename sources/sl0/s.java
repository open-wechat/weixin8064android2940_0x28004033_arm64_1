package sl0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f357177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f357178e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(f0 f0Var, Continuation continuation, Continuation continuation2) {
        super(2, continuation2);
        this.f357177d = f0Var;
        this.f357178e = continuation;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f357177d, this.f357178e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r7)
            sl0.f0 r7 = r6.f357177d
            vl0.i r0 = r7.f357097e
            r1 = 0
            if (r0 == 0) goto L16
            vl0.f r0 = (vl0.f) r0
            am0.d r0 = r0.f384197n
            boolean r0 = r0.f4303f
            r2 = 1
            if (r0 != r2) goto L16
            goto L17
        L16:
            r2 = r1
        L17:
            oh5.f0 r0 = oh5.f0.f319900a
            kotlin.coroutines.Continuation r3 = r6.f357178e
            java.lang.String r4 = "MicroMsg.Camera.CameraKit"
            r5 = 0
            if (r2 != 0) goto L39
            java.lang.String r7 = "camera is not previewing, ignore getExpoData"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r7, r5)
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE
            oh5.l r7 = new oh5.l
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
            r7.<init>(r5, r2)
            java.lang.Object r7 = kotlin.Result.m311constructorimpl(r7)
            r3.resumeWith(r7)
            return r0
        L39:
            java.lang.String r2 = "getExpoData"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r5)
            vl0.i r7 = r7.f357097e
            if (r7 == 0) goto L48
            oh5.l r7 = r7.k()
            if (r7 != 0) goto L52
        L48:
            oh5.l r7 = new oh5.l
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
            r7.<init>(r5, r2)
        L52:
            java.lang.Object r7 = kotlin.Result.m311constructorimpl(r7)
            r3.resumeWith(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sl0.s.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
