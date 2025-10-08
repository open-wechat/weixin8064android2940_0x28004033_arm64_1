package uu3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f375989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f375990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ADXml f375991f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d3 f375992g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(m2 m2Var, ADXml aDXml, d3 d3Var, Continuation continuation) {
        super(2, continuation);
        this.f375990e = m2Var;
        this.f375991f = aDXml;
        this.f375992g = d3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$1");
        q1 q1Var = new q1(this.f375990e, this.f375991f, this.f375992g, continuation);
        q1Var.f375989d = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$1");
        return q1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$1");
        q1 q1Var = (q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q1Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f375989d;
        SnsMethodCalculate.markStartTimeMs("access$observeActionButtonUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        m2 m2Var = this.f375990e;
        m2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("observeActionButtonUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        ADXml aDXml = this.f375991f;
        ADXml.AdCardActionBtnInfo adCardActionBtnInfo = aDXml != null ? aDXml.adCardActionBtnInfo : null;
        if (aDXml != null) {
            if ((adCardActionBtnInfo == null || (adClickActionInfo = adCardActionBtnInfo.clickActionInfo) == null || adClickActionInfo.f152821b != 2) ? false : true) {
                d3 d3Var = this.f375992g;
                if (d3Var.f() != null) {
                    AdClickActionInfo adClickActionInfo2 = adCardActionBtnInfo.clickActionInfo;
                    String str = adClickActionInfo2 != null ? adClickActionInfo2.A : null;
                    String str2 = str == null ? "" : str;
                    String str3 = adClickActionInfo2 != null ? adClickActionInfo2.B : null;
                    String str4 = str3 == null ? "" : str3;
                    kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new j1(str2, str4, null), 2, null);
                    kotlinx.coroutines.l.d(x0Var, null, null, new l1(str2, d3Var, m2Var, str4, null), 3, null);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("observeActionButtonUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        SnsMethodCalculate.markEndTimeMs("access$observeActionButtonUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$1");
        return f0Var;
    }
}
