package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f161578d;

    /* renamed from: e */
    public final /* synthetic */ v f161579e;

    /* renamed from: f */
    public final /* synthetic */ e1 f161580f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.f161579e = vVar;
        this.f161580f = e1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$updateBottomViewStyle$2");
        u uVar = new u(this.f161579e, this.f161580f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$updateBottomViewStyle$2");
        return uVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$updateBottomViewStyle$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$updateBottomViewStyle$2");
        Object objInvokeSuspend = ((u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$updateBottomViewStyle$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$updateBottomViewStyle$2");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0054  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$updateBottomViewStyle$2"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            int r3 = r6.f161578d
            com.tencent.mm.plugin.sns.ui.wsfold.v r4 = r6.f161579e
            r5 = 1
            if (r3 == 0) goto L21
            if (r3 != r5) goto L16
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3c
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r7
        L21:
            kotlin.ResultKt.throwOnFailure(r7)
            com.tencent.mm.plugin.mvvmlist.MvvmList r7 = r4.G3()
            java.util.ArrayList r7 = r7.f143239o
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L45
            r6.f161578d = r5
            java.lang.Object r7 = com.tencent.mm.plugin.sns.ui.wsfold.v.F3(r4, r6)
            if (r7 != r2) goto L3c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L3c:
            java.util.List r7 = (java.util.List) r7
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L45
            goto L46
        L45:
            r5 = 0
        L46:
            if (r5 == 0) goto L54
            android.app.Activity r7 = r4.getContext()
            r2 = 2131776978(0x7f1055d2, float:1.9185444E38)
            java.lang.String r7 = is4.a.r(r7, r2)
            goto L56
        L54:
            java.lang.String r7 = ""
        L56:
            com.tencent.mm.plugin.sns.ui.wsfold.e1 r2 = r6.f161580f
            r2.getClass()
            java.lang.String r3 = "setLoadAllFinish"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView r2 = r2.G3()
            r2.a(r7)
            r7 = 0
            java.lang.String r2 = "MicroMsg.SnsWsFoldMainUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            oh5.f0 r7 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.wsfold.u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
