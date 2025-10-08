package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f375962d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f375963e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f375964f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(d3 d3Var, h3 h3Var, JSONObject jSONObject) {
        super(1);
        this.f375962d = d3Var;
        this.f375963e = h3Var;
        this.f375964f = jSONObject;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createViewAndParams$1");
        String it = (String) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createViewAndParams$1");
        kotlin.jvm.internal.o.g(it, "it");
        d3 d3Var = this.f375962d;
        d3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("findAnimById", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        JSONObject jSONObject = null;
        JSONArray jSONArray = d3Var.f375732d;
        if (jSONArray != null) {
            int length = jSONArray.length();
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    SnsMethodCalculate.markEndTimeMs("findAnimById", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                    break;
                }
                Object obj2 = jSONArray.get(i16);
                JSONObject jSONObject2 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                String strOptString = jSONObject2 != null ? jSONObject2.optString("animationId") : null;
                if (strOptString == null) {
                    strOptString = "";
                }
                if (kotlin.jvm.internal.o.b(it, strOptString)) {
                    SnsMethodCalculate.markEndTimeMs("findAnimById", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                    jSONObject = jSONObject2;
                    break;
                }
                i16++;
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("findAnimById", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        }
        if (jSONObject != null) {
            SnsMethodCalculate.markStartTimeMs("getViewAnimations", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            List list = d3Var.V;
            SnsMethodCalculate.markEndTimeMs("getViewAnimations", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            ((ArrayList) list).add(new a1(this.f375963e.c(), jSONObject, this.f375964f, d3Var));
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createViewAndParams$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createViewAndParams$1");
        return f0Var;
    }
}
