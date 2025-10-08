package uu3;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f376005d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(JSONObject jSONObject) {
        super(0);
        this.f376005d = jSONObject;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkConfigsResult$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkConfigsResult$1");
        v2 v2Var = v2.f376047a;
        JSONObject jSONObjectOptJSONObject = this.f376005d.optJSONObject("configs");
        SnsMethodCalculate.markStartTimeMs("access$checkConfigs", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        SnsMethodCalculate.markStartTimeMs("checkConfigs", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(ProviderConstants.API_COLNAME_FEATURE_VERSION) && jSONObjectOptJSONObject.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION) <= 110) {
            SnsMethodCalculate.markEndTimeMs("checkConfigs", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
            z16 = true;
            SnsMethodCalculate.markEndTimeMs("access$checkConfigs", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
            Boolean boolValueOf = Boolean.valueOf(z16);
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkConfigsResult$1");
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkConfigsResult$1");
            return boolValueOf;
        }
        SnsMethodCalculate.markEndTimeMs("checkConfigs", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        z16 = false;
        SnsMethodCalculate.markEndTimeMs("access$checkConfigs", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        Boolean boolValueOf2 = Boolean.valueOf(z16);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkConfigsResult$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker$checkLayoutDynamicInfo$checkConfigsResult$1");
        return boolValueOf2;
    }
}
