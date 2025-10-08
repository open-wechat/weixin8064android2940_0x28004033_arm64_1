package uu3;

import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f376080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z3 f376081e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(List list, z3 z3Var, Continuation continuation) {
        super(2, continuation);
        this.f376080d = list;
        this.f376081e = z3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdViewInImproveUI$1");
        x3 x3Var = new x3(this.f376080d, this.f376081e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdViewInImproveUI$1");
        return x3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdViewInImproveUI$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdViewInImproveUI$1");
        x3 x3Var = (x3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x3Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdViewInImproveUI$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdViewInImproveUI$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdViewInImproveUI$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Iterator it = this.f376080d.iterator();
        while (it.hasNext()) {
            AdSnsInfo adSnsInfoX0 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(((nz3.p) it.next()).G0());
            SnsInfo snsInfoConvertToSnsInfo = adSnsInfoX0 != null ? adSnsInfoX0.convertToSnsInfo() : null;
            boolean z16 = false;
            if (snsInfoConvertToSnsInfo != null && snsInfoConvertToSnsInfo.isDynamicAD()) {
                z16 = true;
            }
            if (z16) {
                z3.a(this.f376081e, snsInfoConvertToSnsInfo);
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadSnsAdViewInImproveUI$1");
        return f0Var;
    }
}
