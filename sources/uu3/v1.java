package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class v1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f376045d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f376046e;

    public v1(d3 d3Var, String str) {
        this.f376045d = d3Var;
        this.f376046e = str;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String str;
        ConcurrentHashMap concurrentHashMap;
        String str2;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$4$1");
        String str3 = (String) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$4$1");
        mt3.x xVar = mt3.x.f306855d;
        xVar.getClass();
        SnsMethodCalculate.markStartTimeMs("handleProductChange", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        d3 d3Var = this.f376045d;
        if (d3Var == null || (str = this.f376046e) == null) {
            SnsMethodCalculate.markEndTimeMs("handleProductChange", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
        } else {
            if (str3 == null || str3.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e(xVar.d(), "handleProductChange, snsId=" + str + ", resp=" + str3, null);
                SnsMethodCalculate.markEndTimeMs("handleProductChange", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
            } else {
                try {
                    concurrentHashMap = mt3.x.f306857f;
                    mt3.w wVar = (mt3.w) concurrentHashMap.get(str);
                    if (wVar != null) {
                        SnsMethodCalculate.markStartTimeMs("getRespString", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
                        SnsMethodCalculate.markEndTimeMs("getRespString", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp");
                        str2 = wVar.f306850a;
                    } else {
                        str2 = null;
                    }
                } catch (Throwable th6) {
                    pw3.p.c("handleLivingProductChange", th6);
                }
                if (kotlin.jvm.internal.o.b(str2, str3)) {
                    com.tencent.mm.sdk.platformtools.m2.s(xVar.d(), "handleProductChange, snsId=" + str + ", product not changed", null);
                    SnsMethodCalculate.markEndTimeMs("handleProductChange", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1837, 11);
                    JSONObject jSONObject = new JSONObject(str3);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("influentData");
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("layout") : null;
                    if (jSONArrayOptJSONArray == null) {
                        com.tencent.mm.sdk.platformtools.m2.e(xVar.d(), "handleProductChange, influentData-layout is null, snsId=".concat(str), null);
                        SnsMethodCalculate.markEndTimeMs("handleProductChange", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
                    } else {
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("adFinderLiveProductInfo");
                        String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("finderLiveProductId") : null;
                        if (strOptString == null) {
                            strOptString = "";
                        }
                        com.tencent.mm.sdk.platformtools.m2.j(xVar.d(), "handleProductChange, snsId=" + str + ", component.size=" + jSONArrayOptJSONArray.length() + ", productId=" + strOptString, null);
                        xVar.j(d3Var, jSONArrayOptJSONArray);
                        concurrentHashMap.put(str, new mt3.w(str3, x8.F1(strOptString, 0L), jSONArrayOptJSONArray));
                        SnsMethodCalculate.markEndTimeMs("handleProductChange", "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager");
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$4$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$4$1");
        return f0Var;
    }
}
