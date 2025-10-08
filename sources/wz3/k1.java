package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes4.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f418424d;

    /* renamed from: e */
    public int f418425e;

    /* renamed from: f */
    public /* synthetic */ Object f418426f;

    /* renamed from: g */
    public final /* synthetic */ float f418427g;

    /* renamed from: h */
    public final /* synthetic */ c2 f418428h;

    /* renamed from: i */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.m1 f418429i;

    /* renamed from: m */
    public final /* synthetic */ kotlin.jvm.internal.h0 f418430m;

    /* renamed from: n */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.n1 f418431n;

    /* renamed from: o */
    public final /* synthetic */ h2 f418432o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(float f16, c2 c2Var, com.tencent.mm.plugin.sns.storage.m1 m1Var, kotlin.jvm.internal.h0 h0Var, com.tencent.mm.plugin.sns.storage.n1 n1Var, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f418427g = f16;
        this.f418428h = c2Var;
        this.f418429i = m1Var;
        this.f418430m = h0Var;
        this.f418431n = n1Var;
        this.f418432o = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$1");
        k1 k1Var = new k1(this.f418427g, this.f418428h, this.f418429i, this.f418430m, this.f418431n, this.f418432o, continuation);
        k1Var.f418426f = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$1");
        return k1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$1");
        Object objInvokeSuspend = ((k1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$seekJob$1$5$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f3  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wz3.k1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
