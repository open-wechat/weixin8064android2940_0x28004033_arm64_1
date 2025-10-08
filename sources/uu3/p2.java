package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f375974d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f375974d = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkAnimations$1");
        JSONObject it = (JSONObject) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkAnimations$1");
        kotlin.jvm.internal.o.g(it, "it");
        JSONArray jSONArrayOptJSONArray = it.optJSONArray("modified-property");
        if (jSONArrayOptJSONArray != null) {
            ys4.c.d(jSONArrayOptJSONArray, new o2(this.f375974d));
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkAnimations$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkAnimations$1");
        return f0Var;
    }
}
