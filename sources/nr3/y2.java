package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class y2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313927d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f313928e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f313929f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f313929f = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getLikeFlowWithDefault$3");
        y2 y2Var = new y2(this.f313929f, continuation);
        y2Var.f313928e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getLikeFlowWithDefault$3");
        return y2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getLikeFlowWithDefault$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getLikeFlowWithDefault$3");
        Object objInvokeSuspend = ((y2) create((kotlinx.coroutines.flow.k) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getLikeFlowWithDefault$3");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getLikeFlowWithDefault$3");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getLikeFlowWithDefault$3");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313927d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.k kVar = (kotlinx.coroutines.flow.k) this.f313928e;
            this.f313927d = 1;
            if (kVar.emit(this.f313929f, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getLikeFlowWithDefault$3");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getLikeFlowWithDefault$3");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getLikeFlowWithDefault$3");
        return f0Var;
    }
}
