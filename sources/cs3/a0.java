package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f205734d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(c0 c0Var) {
        super(3);
        this.f205734d = c0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetLocationGeo$doAction$2$1");
        Map map = (Map) obj3;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetLocationGeo$doAction$2$1");
        if (map == null) {
            c0 c0Var = this.f205734d;
            c0Var.b(bs3.d.k(c0Var, -1, "there is something error!!", null, 4, null));
        } else {
            Object obj4 = map.get("ret");
            if ((obj4 instanceof Integer) && ((Number) obj4).intValue() == 0) {
                Object obj5 = map.get("latitude");
                Object obj6 = map.get("longitude");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("latitude", obj5);
                jSONObject.put("longitude", obj6);
                SnsMethodCalculate.markStartTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetLocationGeo");
                c0 c0Var2 = this.f205734d;
                c0Var2.m(jSONObject);
                SnsMethodCalculate.markEndTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetLocationGeo");
                c0Var2.b(jSONObject);
            } else {
                c0 c0Var3 = this.f205734d;
                c0Var3.b(bs3.d.k(c0Var3, -1, "there is something error!!", null, 4, null));
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetLocationGeo$doAction$2$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetLocationGeo$doAction$2$1");
        return f0Var;
    }
}
