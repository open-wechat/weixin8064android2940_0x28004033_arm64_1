package rv3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f350102d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f350103e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(SnsInfo snsInfo, Continuation continuation) {
        super(2, continuation);
        this.f350103e = snsInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$requestDynamicData$2");
        i iVar = new i(this.f350103e, continuation);
        iVar.f350102d = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$requestDynamicData$2");
        return iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$requestDynamicData$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$requestDynamicData$2");
        i iVar = (i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        iVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$requestDynamicData$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$requestDynamicData$2");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$requestDynamicData$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f350102d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
        kotlinx.coroutines.q0 q0Var = k.f350108x;
        SnsMethodCalculate.markStartTimeMs("access$getExceptionHandler$cp", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
        kotlinx.coroutines.q0 q0Var2 = k.f350108x;
        SnsMethodCalculate.markEndTimeMs("access$getExceptionHandler$cp", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
        kotlinx.coroutines.l.d(x0Var, o0Var.plus(q0Var2), null, new h(this.f350103e, null), 2, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$requestDynamicData$2");
        return f0Var;
    }
}
