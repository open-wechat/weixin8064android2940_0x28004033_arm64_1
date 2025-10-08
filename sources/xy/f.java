package xy;

import java.util.List;
import org.json.JSONObject;
import zx.u0;

/* loaded from: classes7.dex */
public final class f extends c {

    /* renamed from: d, reason: collision with root package name */
    public final d f428261d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(JSONObject jSONObject, JSONObject params, List list, wy.p callback) {
        super(list, callback);
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(callback, "callback");
        d dVar = new d();
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("productParams");
        if (jSONObjectOptJSONObject == null) {
            dVar = null;
        } else {
            dVar.f428244a = jSONObject != null ? jSONObject.optString("sourceAppID") : null;
            dVar.f428245b = jSONObjectOptJSONObject.optString("finderUsername");
            dVar.f428246c = jSONObjectOptJSONObject.optString("entranceGMsgId");
            dVar.f428247d = jSONObjectOptJSONObject.optString("passBuffer");
            dVar.f428248e = jSONObjectOptJSONObject.optString("productId");
            dVar.f428249f = jSONObjectOptJSONObject.optLong("cpsProductId");
            dVar.f428250g = jSONObjectOptJSONObject.optString("realProductId");
            dVar.f428251h = jSONObjectOptJSONObject.optString("ecSource");
            dVar.f428252i = jSONObjectOptJSONObject.optString("promoterkey");
            dVar.f428253j = jSONObjectOptJSONObject.optString("finderLiveToken");
        }
        if (dVar == null) {
            ((u0) callback).a("model is null");
        }
        this.f428261d = dVar;
    }
}
