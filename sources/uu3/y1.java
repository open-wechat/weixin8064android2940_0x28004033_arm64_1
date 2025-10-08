package uu3;

import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class y1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f376085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f376086e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f376087f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(m2 m2Var, SnsInfo snsInfo, Continuation continuation) {
        super(2, continuation);
        this.f376086e = m2Var;
        this.f376087f = snsInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2");
        y1 y1Var = new y1(this.f376086e, this.f376087f, continuation);
        y1Var.f376085d = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2");
        return y1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2");
        Object objInvokeSuspend = ((y1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f376085d;
        m2 m2Var = this.f376086e;
        d3 d3VarC = m2Var.C();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (d3VarC == null) {
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2");
            return f0Var;
        }
        ADXml aDXmlE = d3VarC.e();
        SnsInfo snsInfo = this.f376087f;
        String strV = pw3.x0.V(snsInfo);
        if (strV == null) {
            strV = "";
        }
        String str = strV;
        kotlinx.coroutines.l.d(x0Var, null, null, new q1(m2Var, aDXmlE, d3VarC, null), 3, null);
        kotlinx.coroutines.l.d(x0Var, null, null, new r1(m2Var, aDXmlE, d3VarC, null), 3, null);
        kotlinx.coroutines.l.d(x0Var, null, null, new u1(str, snsInfo, d3VarC, null), 3, null);
        kotlinx.coroutines.l.d(x0Var, null, null, new w1(this.f376087f, this.f376086e, str, d3VarC, null), 3, null);
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        SnsMethodCalculate.markStartTimeMs("getExceptionHandler", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        kotlinx.coroutines.q0 q0Var = m2Var.f375949t;
        SnsMethodCalculate.markEndTimeMs("getExceptionHandler", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        kotlinx.coroutines.l.d(x0Var, f3Var.plus(q0Var), null, new x1(m2Var, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2");
        return f0Var;
    }
}
