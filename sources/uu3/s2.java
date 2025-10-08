package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f376018d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(JSONObject jSONObject) {
        super(0);
        this.f376018d = jSONObject;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkLayoutResult$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkLayoutResult$1");
        v2 v2Var = v2.f376047a;
        JSONObject jSONObjectOptJSONObject = this.f376018d.optJSONObject("layout");
        SnsMethodCalculate.markStartTimeMs("access$checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        boolean zB = v2Var.b(jSONObjectOptJSONObject);
        SnsMethodCalculate.markEndTimeMs("access$checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        Boolean boolValueOf = Boolean.valueOf(zB);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkLayoutResult$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkLayoutResult$1");
        return boolValueOf;
    }
}
