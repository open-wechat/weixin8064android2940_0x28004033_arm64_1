package uu3;

import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class w3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f376068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f376069e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z3 f376070f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(int i16, long j16, z3 z3Var, Continuation continuation) {
        super(2, continuation);
        this.f376068d = i16;
        this.f376069e = j16;
        this.f376070f = z3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdView$1");
        w3 w3Var = new w3(this.f376068d, this.f376069e, this.f376070f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdView$1");
        return w3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdView$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdView$1");
        w3 w3Var = (w3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w3Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdView$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdView$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdView$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        SnsMethodCalculate.markStartTimeMs("isAd", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper");
        boolean z16 = (this.f376068d & 32) > 0;
        SnsMethodCalculate.markEndTimeMs("isAd", "com.tencent.mm.plugin.sns.ad.helper.ConsecutiveAdDataHelper");
        if (z16) {
            AdSnsInfo adSnsInfoX0 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(this.f376069e);
            SnsInfo snsInfoConvertToSnsInfo = adSnsInfoX0 != null ? adSnsInfoX0.convertToSnsInfo() : null;
            if (snsInfoConvertToSnsInfo != null && snsInfoConvertToSnsInfo.isDynamicAD()) {
                z3.a(this.f376070f, snsInfoConvertToSnsInfo);
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdView$1");
        return f0Var;
    }
}
