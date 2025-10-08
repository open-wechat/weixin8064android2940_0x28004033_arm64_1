package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f273012d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zx3.n f273013e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q1 f273014f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(zx3.n nVar, q1 q1Var, Continuation continuation) {
        super(2, continuation);
        this.f273013e = nVar;
        this.f273014f = q1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindButtonInfo$1");
        t tVar = new t(this.f273013e, this.f273014f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindButtonInfo$1");
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindButtonInfo$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindButtonInfo$1");
        Object objInvokeSuspend = ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindButtonInfo$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindButtonInfo$1");
        return objInvokeSuspend;
    }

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
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindButtonInfo$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            int r3 = r9.f273012d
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
            java.lang.String r3 = "com.tencent.mm.plugin.sns.storage.adsocial.ButtonInfo"
            r5 = 0
            zx3.n r6 = r9.f273013e
            if (r10 != 0) goto L4c
            zx3.i r10 = r6.b()
            if (r10 == 0) goto L69
            java.lang.String r5 = "getIconLight"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r3)
            com.tencent.mm.plugin.sns.storage.c1 r6 = r10.f447963d
            ki5.v[] r7 = zx3.i.f447959i
            r8 = 0
            r7 = r7[r8]
            com.tencent.mm.plugin.sns.storage.n0 r6 = (com.tencent.mm.plugin.sns.storage.n0) r6
            java.lang.Object r10 = r6.a(r10, r7)
            java.lang.String r10 = (java.lang.String) r10
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r3)
            goto L68
        L4c:
            zx3.i r10 = r6.b()
            if (r10 == 0) goto L69
            java.lang.String r5 = "getIconDark"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r3)
            com.tencent.mm.plugin.sns.storage.c1 r6 = r10.f447964e
            ki5.v[] r7 = zx3.i.f447959i
            r7 = r7[r4]
            com.tencent.mm.plugin.sns.storage.n0 r6 = (com.tencent.mm.plugin.sns.storage.n0) r6
            java.lang.Object r10 = r6.a(r10, r7)
            java.lang.String r10 = (java.lang.String) r10
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r3)
        L68:
            r5 = r10
        L69:
            qu3.r r10 = qu3.r.f340370a
            if (r5 != 0) goto L6f
            java.lang.String r5 = ""
        L6f:
            iv3.q1 r3 = r9.f273014f
            r3.getClass()
            java.lang.String r6 = "getContinuousIcon"
            java.lang.String r7 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r7)
            oh5.g r3 = r3.A
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            com.tencent.mm.ui.widget.imageview.WeImageView r3 = (com.tencent.mm.ui.widget.imageview.WeImageView) r3
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)
            r9.f273012d = r4
            java.lang.Object r10 = r10.e(r5, r3, r9)
            if (r10 != r2) goto L94
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L94:
            oh5.f0 r10 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
