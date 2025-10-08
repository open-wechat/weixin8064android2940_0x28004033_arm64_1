package rv3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f350044d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f350045e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(SnsInfo snsInfo, Continuation continuation) {
        super(2, continuation);
        this.f350045e = snsInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$requestDynamicData$2");
        a0 a0Var = new a0(this.f350045e, continuation);
        a0Var.f350044d = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$requestDynamicData$2");
        return a0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$requestDynamicData$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$requestDynamicData$2");
        a0 a0Var = (a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a0Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$requestDynamicData$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$requestDynamicData$2");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$requestDynamicData$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f350044d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
        kotlinx.coroutines.q0 q0Var = f0.G;
        SnsMethodCalculate.markStartTimeMs("access$getExceptionHandler$cp", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        kotlinx.coroutines.q0 q0Var2 = f0.G;
        SnsMethodCalculate.markEndTimeMs("access$getExceptionHandler$cp", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        kotlinx.coroutines.l.d(x0Var, o0Var.plus(q0Var2), null, new z(this.f350045e, null), 2, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$requestDynamicData$2");
        return f0Var;
    }
}
