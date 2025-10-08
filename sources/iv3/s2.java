package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f273001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zx3.p f273002e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d4 f273003f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(zx3.p pVar, d4 d4Var, Continuation continuation) {
        super(2, continuation);
        this.f273002e = pVar;
        this.f273003f = d4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6$1");
        s2 s2Var = new s2(this.f273002e, this.f273003f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6$1");
        return s2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6$1");
        Object objInvokeSuspend = ((s2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0090  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$6$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            int r3 = r9.f273001d
            r4 = 1
            if (r3 == 0) goto L20
            if (r3 != r4) goto L15
            kotlin.ResultKt.throwOnFailure(r10)
            goto L94
        L15:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r10
        L20:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = com.tencent.mm.ui.oj.C()
            java.lang.String r3 = "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo"
            zx3.p r5 = r9.f273002e
            if (r10 != 0) goto L4b
            zx3.t r10 = r5.j()
            if (r10 == 0) goto L68
            java.lang.String r5 = "getJumpLinkIconLight"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r3)
            com.tencent.mm.plugin.sns.storage.c1 r6 = r10.f448011e
            ki5.v[] r7 = zx3.t.f448006i
            r8 = 0
            r7 = r7[r8]
            com.tencent.mm.plugin.sns.storage.n0 r6 = (com.tencent.mm.plugin.sns.storage.n0) r6
            java.lang.Object r10 = r6.a(r10, r7)
            java.lang.String r10 = (java.lang.String) r10
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r3)
            goto L69
        L4b:
            zx3.t r10 = r5.j()
            if (r10 == 0) goto L68
            java.lang.String r5 = "getJumpLinkIconDark"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r3)
            com.tencent.mm.plugin.sns.storage.c1 r6 = r10.f448012f
            ki5.v[] r7 = zx3.t.f448006i
            r7 = r7[r4]
            com.tencent.mm.plugin.sns.storage.n0 r6 = (com.tencent.mm.plugin.sns.storage.n0) r6
            java.lang.Object r10 = r6.a(r10, r7)
            java.lang.String r10 = (java.lang.String) r10
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r3)
            goto L69
        L68:
            r10 = 0
        L69:
            qu3.r r3 = qu3.r.f340370a
            if (r10 != 0) goto L6f
            java.lang.String r10 = ""
        L6f:
            iv3.d4 r5 = r9.f273003f
            r5.getClass()
            java.lang.String r6 = "getTagIconAfterLike"
            java.lang.String r7 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r7)
            oh5.g r5 = r5.E
            oh5.n r5 = (oh5.n) r5
            java.lang.Object r5 = r5.getValue()
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)
            r9.f273001d = r4
            java.lang.Object r10 = r3.e(r10, r5, r9)
            if (r10 != r2) goto L94
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L94:
            oh5.f0 r10 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.s2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
