package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f376075d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f376076e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(m2 m2Var, Continuation continuation) {
        super(2, continuation);
        this.f376076e = m2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$5");
        x1 x1Var = new x1(this.f376076e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$5");
        return x1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$5");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$5");
        Object objInvokeSuspend = ((x1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$5");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$5");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$5");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f376075d;
        if (i16 != 0) {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$5");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            oh5.f0 f0Var = oh5.f0.f319900a;
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$5");
            return f0Var;
        }
        ResultKt.throwOnFailure(obj);
        SnsMethodCalculate.markStartTimeMs("access$getTemplateEventHelper$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        m2 m2Var = this.f376076e;
        z2 z2Var = m2Var.K;
        SnsMethodCalculate.markEndTimeMs("access$getTemplateEventHelper$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        SnsMethodCalculate.markStartTimeMs("access$getSubscriber$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        kotlinx.coroutines.flow.k kVar = m2Var.N;
        SnsMethodCalculate.markEndTimeMs("access$getSubscriber$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        this.f376075d = 1;
        z2Var.a(kVar, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$5");
        return aVar;
    }
}
