package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f161524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f161525e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f161526f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f161527g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(v vVar, kotlin.jvm.internal.h0 h0Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f161525e = vVar;
        this.f161526f = h0Var;
        this.f161527g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$launchAfterJobFinish$1");
        i iVar = new i(this.f161525e, this.f161526f, this.f161527g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$launchAfterJobFinish$1");
        return iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$launchAfterJobFinish$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$launchAfterJobFinish$1");
        Object objInvokeSuspend = ((i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$launchAfterJobFinish$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$launchAfterJobFinish$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$launchAfterJobFinish$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            int r3 = r10.f161524d
            oh5.f0 r4 = oh5.f0.f319900a
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC"
            r6 = 3
            r7 = 2
            r8 = 1
            com.tencent.mm.plugin.sns.ui.wsfold.v r9 = r10.f161525e
            if (r3 == 0) goto L33
            if (r3 == r8) goto L2f
            if (r3 == r7) goto L2b
            if (r3 != r6) goto L20
            kotlin.ResultKt.throwOnFailure(r11)
            goto L91
        L20:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r11
        L2b:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L6c
        L2f:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L50
        L33:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.String r11 = "access$getCurrentJob$p"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r11, r5)
            kotlinx.coroutines.q2 r3 = r9.f161586h
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r5)
            if (r3 == 0) goto L50
            r10.f161524d = r8
            kotlinx.coroutines.b3 r3 = (kotlinx.coroutines.b3) r3
            java.lang.Object r11 = r3.S(r10)
            if (r11 != r2) goto L50
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L50:
            kotlin.jvm.internal.h0 r11 = r10.f161526f
            java.lang.Object r11 = r11.f292782d
            kotlinx.coroutines.q2 r11 = (kotlinx.coroutines.q2) r11
            java.lang.String r3 = "access$setCurrentJob$p"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r5)
            r9.f161586h = r11
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r5)
            r10.f161524d = r7
            java.lang.Object r11 = com.tencent.mm.plugin.sns.ui.wsfold.v.E3(r9, r10)
            if (r11 != r2) goto L6c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L6c:
            java.util.ArrayList r11 = com.tencent.mm.plugin.sns.ui.wsfold.v.D3(r9)
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto L83
            r11 = 0
            java.lang.String r2 = "MicroMsg.SnsWsFoldDataUIC"
            java.lang.String r3 = "totalFeedList is empty"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r11)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        L83:
            r10.f161524d = r6
            di5.l r11 = r10.f161527g
            java.lang.Object r11 = r11.invoke(r10)
            if (r11 != r2) goto L91
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L91:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.wsfold.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
