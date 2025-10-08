package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class p2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f321998d;

    /* renamed from: e, reason: collision with root package name */
    public Object f321999e;

    /* renamed from: f, reason: collision with root package name */
    public int f322000f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f322001g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l7 f322002h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322003i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(l7 l7Var, MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(2, continuation);
        this.f322002h = l7Var;
        this.f322003i = maasSdkUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p2 p2Var = new p2(this.f322002h, this.f322003i, continuation);
        p2Var.f322001g = obj;
        return p2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0092 A[Catch: all -> 0x00a7, TryCatch #0 {all -> 0x00a7, blocks: (B:7:0x001b, B:37:0x0092, B:38:0x00a2, B:12:0x0034, B:19:0x005a, B:21:0x005e, B:23:0x006a, B:25:0x0072, B:30:0x007c, B:15:0x0044), top: B:46:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f322000f
            java.lang.String r2 = "MaasMultiTemplate.MaasSdkUIC"
            java.lang.String r3 = ""
            r4 = 2
            r5 = 1
            oh5.f0 r6 = oh5.f0.f319900a
            r7 = 0
            if (r1 == 0) goto L38
            if (r1 == r5) goto L28
            if (r1 != r4) goto L20
            java.lang.Object r0 = r11.f321998d
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r0 = (com.tencent.mm.mj_template.maas.uic.MaasSdkUIC) r0
            java.lang.Object r1 = r11.f322001g
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> La7
            goto L8c
        L20:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L28:
            java.lang.Object r1 = r11.f321999e
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r1 = (com.tencent.mm.mj_template.maas.uic.MaasSdkUIC) r1
            java.lang.Object r5 = r11.f321998d
            ls0.l7 r5 = (ls0.l7) r5
            java.lang.Object r8 = r11.f322001g
            kotlinx.coroutines.x0 r8 = (kotlinx.coroutines.x0) r8
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> La7
            goto L5a
        L38:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.f322001g
            r8 = r12
            kotlinx.coroutines.x0 r8 = (kotlinx.coroutines.x0) r8
            ls0.l7 r12 = r11.f322002h
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r1 = r11.f322003i
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> La7
            java.lang.String r9 = r1.f65684n     // Catch: java.lang.Throwable -> La7
            r11.f322001g = r8     // Catch: java.lang.Throwable -> La7
            r11.f321998d = r12     // Catch: java.lang.Throwable -> La7
            r11.f321999e = r1     // Catch: java.lang.Throwable -> La7
            r11.f322000f = r5     // Catch: java.lang.Throwable -> La7
            java.lang.Object r5 = r12.j(r3, r9, r11)     // Catch: java.lang.Throwable -> La7
            if (r5 != r0) goto L57
            return r0
        L57:
            r10 = r5
            r5 = r12
            r12 = r10
        L5a:
            com.tencent.maas.model.MJTemplateRecommendResult r12 = (com.tencent.maas.model.MJTemplateRecommendResult) r12     // Catch: java.lang.Throwable -> La7
            if (r12 == 0) goto L8f
            os0.e0 r9 = r1.D     // Catch: java.lang.Throwable -> La7
            r9.b(r12)     // Catch: java.lang.Throwable -> La7
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC.E3(r1)     // Catch: java.lang.Throwable -> La7
            os0.k r12 = r1.f65679f     // Catch: java.lang.Throwable -> La7
            if (r12 == 0) goto L8f
            com.tencent.maas.instamovie.MJMovieSession r5 = r5.f299793a     // Catch: java.lang.Throwable -> La7
            com.tencent.maas.model.MJTemplateInfo r5 = r5.getCurrentTemplateInfo()     // Catch: java.lang.Throwable -> La7
            if (r5 == 0) goto L77
            java.lang.String r5 = r5.getTemplateID()     // Catch: java.lang.Throwable -> La7
            goto L78
        L77:
            r5 = r7
        L78:
            if (r5 != 0) goto L7b
            goto L7c
        L7b:
            r3 = r5
        L7c:
            r11.f322001g = r8     // Catch: java.lang.Throwable -> La7
            r11.f321998d = r1     // Catch: java.lang.Throwable -> La7
            r11.f321999e = r7     // Catch: java.lang.Throwable -> La7
            r11.f322000f = r4     // Catch: java.lang.Throwable -> La7
            java.lang.Object r12 = r12.E1(r3, r11)     // Catch: java.lang.Throwable -> La7
            if (r12 != r0) goto L8b
            return r0
        L8b:
            r0 = r1
        L8c:
            r1 = r0
            r12 = r6
            goto L90
        L8f:
            r12 = r7
        L90:
            if (r12 != 0) goto La2
            java.lang.String r12 = "triggerRecommend: recommend error"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r12, r7)     // Catch: java.lang.Throwable -> La7
            androidx.lifecycle.j0 r12 = r1.f65680g     // Catch: java.lang.Throwable -> La7
            ls0.m7 r0 = new ls0.m7     // Catch: java.lang.Throwable -> La7
            r0.<init>(r7)     // Catch: java.lang.Throwable -> La7
            r12.postValue(r0)     // Catch: java.lang.Throwable -> La7
        La2:
            java.lang.Object r12 = kotlin.Result.m311constructorimpl(r6)     // Catch: java.lang.Throwable -> La7
            goto Lb2
        La7:
            r12 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r12 = kotlin.ResultKt.createFailure(r12)
            java.lang.Object r12 = kotlin.Result.m311constructorimpl(r12)
        Lb2:
            java.lang.Throwable r12 = kotlin.Result.m314exceptionOrNullimpl(r12)
            if (r12 == 0) goto Lbe
            java.lang.String r12 = "triggerRecommend: recommend onFailure"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r12, r7)
        Lbe:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: os0.p2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
