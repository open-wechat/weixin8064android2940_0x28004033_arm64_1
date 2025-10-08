package uu3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f376071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f376072e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o0 f376073f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(SnsInfo snsInfo, o0 o0Var, Continuation continuation) {
        super(2, continuation);
        this.f376072e = snsInfo;
        this.f376073f = o0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1");
        x xVar = new x(this.f376072e, this.f376073f, continuation);
        xVar.f376071d = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1");
        return xVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1");
        x xVar = (x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        xVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f376071d;
        SnsInfo snsInfo = this.f376072e;
        ADXml adXml = snsInfo.getAdXml();
        kotlin.jvm.internal.o.f(adXml, "getAdXml(...)");
        ADXml.AdCardActionBtnInfo adCardActionBtnInfo = adXml.adCardActionBtnInfo;
        boolean z16 = false;
        boolean z17 = (adCardActionBtnInfo == null || (adClickActionInfo = adCardActionBtnInfo.clickActionInfo) == null || adClickActionInfo.f152821b != 2) ? false : true;
        o0 o0Var = this.f376073f;
        if (z17) {
            d3 d3VarC = o0Var.C();
            if ((d3VarC != null ? d3VarC.f() : null) != null) {
                AdClickActionInfo adClickActionInfo2 = adCardActionBtnInfo.clickActionInfo;
                String str = adClickActionInfo2 != null ? adClickActionInfo2.A : null;
                if (str == null) {
                    str = "";
                }
                String str2 = adClickActionInfo2 != null ? adClickActionInfo2.B : null;
                kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new u(str, str2 != null ? str2 : "", null), 2, null);
            }
        }
        AdClickActionInfo adClickActionInfo3 = adXml.adActionLinkClickInfo;
        if (adClickActionInfo3 != null && adXml.adCheckDownloadAppInfo != null) {
            if (adClickActionInfo3 != null && adClickActionInfo3.a()) {
                z16 = true;
            }
            if (z16) {
                d3 d3VarC2 = o0Var.C();
                if ((d3VarC2 != null ? d3VarC2.c() : null) != null) {
                    AdClickActionInfo adClickActionInfo4 = adXml.adActionLinkClickInfo;
                    kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new v(adClickActionInfo4.A, adClickActionInfo4.B, null), 2, null);
                }
            }
        }
        kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new w(snsInfo, null), 2, null);
        iu3.g.e().i(snsInfo, o0Var.G(), true);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$onResume$1");
        return f0Var;
    }
}
