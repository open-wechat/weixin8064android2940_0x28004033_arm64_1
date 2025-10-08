package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f375993d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(JSONObject jSONObject) {
        super(0);
        this.f375993d = jSONObject;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkAnimsResult$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkAnimsResult$1");
        v2 v2Var = v2.f376047a;
        JSONArray jSONArrayOptJSONArray = this.f375993d.optJSONArray("animations");
        SnsMethodCalculate.markStartTimeMs("access$checkAnimations", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        SnsMethodCalculate.markStartTimeMs("checkAnimations", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f292771d = true;
        if (jSONArrayOptJSONArray != null) {
            ys4.c.d(jSONArrayOptJSONArray, new p2(c0Var));
        }
        boolean z16 = c0Var.f292771d;
        SnsMethodCalculate.markEndTimeMs("checkAnimations", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        SnsMethodCalculate.markEndTimeMs("access$checkAnimations", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        Boolean boolValueOf = Boolean.valueOf(z16);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkAnimsResult$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkAnimsResult$1");
        return boolValueOf;
    }
}
