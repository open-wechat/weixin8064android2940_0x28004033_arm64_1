package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418415d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418416e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f418417f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f418418g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f418419h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c2 f418420i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(long j16, kotlin.jvm.internal.e0 e0Var, float f16, c2 c2Var, Continuation continuation) {
        super(2, continuation);
        this.f418417f = j16;
        this.f418418g = e0Var;
        this.f418419h = f16;
        this.f418420i = c2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$1$alphaJob$1");
        j1 j1Var = new j1(this.f418417f, this.f418418g, this.f418419h, this.f418420i, continuation);
        j1Var.f418416e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$1$alphaJob$1");
        return j1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$1$alphaJob$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$1$alphaJob$1");
        Object objInvokeSuspend = ((j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$1$alphaJob$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$1$alphaJob$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003d -> B:15:0x0043). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$1$alphaJob$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            int r3 = r8.f418415d
            r4 = 1
            if (r3 == 0) goto L24
            if (r3 != r4) goto L19
            java.lang.Object r3 = r8.f418416e
            kotlinx.coroutines.x0 r3 = (kotlinx.coroutines.x0) r3
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
            goto L43
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r9
        L24:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.f418416e
            kotlinx.coroutines.x0 r9 = (kotlinx.coroutines.x0) r9
            r3 = r9
            r9 = r8
        L2d:
            boolean r5 = kotlinx.coroutines.y0.h(r3)
            if (r5 == 0) goto L61
            r9.f418416e = r3
            r9.f418415d = r4
            long r5 = r9.f418417f
            java.lang.Object r5 = kotlinx.coroutines.j1.b(r5, r9)
            if (r5 != r2) goto L43
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L43:
            kotlin.jvm.internal.e0 r5 = r9.f418418g
            float r6 = r5.f292774d
            float r7 = r9.f418419h
            float r6 = r6 - r7
            r5.f292774d = r6
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 >= 0) goto L53
            r5.f292774d = r7
        L53:
            wz3.c2 r6 = r9.f418420i
            wz3.x0 r6 = r6.f()
            if (r6 == 0) goto L2d
            float r5 = r5.f292774d
            r6.setFrameLayoutAlpha(r5)
            goto L2d
        L61:
            oh5.f0 r9 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: wz3.j1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
