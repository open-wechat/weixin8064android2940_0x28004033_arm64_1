package bz3;

import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f18771d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImproveHeaderUIC f18772e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(ImproveHeaderUIC improveHeaderUIC, Continuation continuation) {
        super(2, continuation);
        this.f18772e = improveHeaderUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$onCreate$1");
        g0 g0Var = new g0(this.f18772e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$onCreate$1");
        return g0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$onCreate$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$onCreate$1");
        Object objInvokeSuspend = ((g0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$onCreate$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$onCreate$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$onCreate$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            int r3 = r8.f18771d
            r4 = 3
            r5 = 2
            r6 = 1
            com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC r7 = r8.f18772e
            if (r3 == 0) goto L2f
            if (r3 == r6) goto L2b
            if (r3 == r5) goto L27
            if (r3 != r4) goto L1c
            kotlin.ResultKt.throwOnFailure(r9)
            goto L62
        L1c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r9
        L27:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4a
        L2b:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3e
        L2f:
            kotlin.ResultKt.throwOnFailure(r9)
            r8.f18771d = r6
            java.lang.Object r9 = com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC.access$loadAvatar(r7, r8)
            if (r9 != r2) goto L3e
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L3e:
            r8.f18771d = r5
            java.lang.Object r9 = com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC.access$loadNickName(r7, r8)
            if (r9 != r2) goto L4a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L4a:
            com.tencent.mm.plugin.sns.storage.v1 r9 = com.tencent.mm.plugin.sns.model.l4.Rb()
            java.lang.String r3 = com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC.access$getUserName(r7)
            com.tencent.mm.plugin.sns.storage.s1 r9 = r9.S0(r3)
            r8.f18771d = r4
            java.lang.Object r9 = com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC.access$loadCover(r7, r9, r8)
            if (r9 != r2) goto L62
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L62:
            oh5.f0 r9 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: bz3.g0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
