package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f375956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f375957e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d3 f375958f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m2 f375959g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f375960h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(String str, d3 d3Var, m2 m2Var, String str2, Continuation continuation) {
        super(2, continuation);
        this.f375957e = str;
        this.f375958f = d3Var;
        this.f375959g = m2Var;
        this.f375960h = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3");
        o1 o1Var = new o1(this.f375957e, this.f375958f, this.f375959g, this.f375960h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3");
        return o1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3");
        Object objInvokeSuspend = ((o1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f375956d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            mt3.t tVar = mt3.t.f306821d;
            String appId = this.f375957e;
            kotlin.jvm.internal.o.f(appId, "$appId");
            kotlinx.coroutines.flow.j jVarE = tVar.e(appId);
            n1 n1Var = new n1(this.f375958f, this.f375959g, appId, this.f375960h);
            this.f375956d = 1;
            if (((kotlinx.coroutines.flow.g3) jVarE).a(n1Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$observeActionLinkUI$3");
        return f0Var;
    }
}
