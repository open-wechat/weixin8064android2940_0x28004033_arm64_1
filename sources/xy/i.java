package xy;

import java.util.List;
import org.json.JSONObject;
import zx.u0;

/* loaded from: classes7.dex */
public final class i extends c {

    /* renamed from: d, reason: collision with root package name */
    public final g f428268d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(JSONObject config, JSONObject params, List list, wy.p callback) {
        super(list, callback);
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(callback, "callback");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("shopParams");
        g gVar = jSONObjectOptJSONObject == null ? null : new g(jSONObjectOptJSONObject.optString("entranceGMsgID"), jSONObjectOptJSONObject.optString("appUin"));
        if (gVar == null) {
            ((u0) callback).a("model is null");
        }
        this.f428268d = gVar;
    }
}
