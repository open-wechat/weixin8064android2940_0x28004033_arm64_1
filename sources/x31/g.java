package x31;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes6.dex */
public final class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1093;
    public static final String NAME = "releaseInferenceSession";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        if (lVar == null) {
            return;
        }
        int iOptInt = jSONObject != null ? jSONObject.optInt("sessionId", -1) : -1;
        String appId = lVar.getAppId();
        o.f(appId, "getAppId(...)");
        ((t0) t0.f344539d).b(new f(iOptInt, lVar, i16, this), "SessionRunnerGuard+" + appId + '+' + iOptInt);
    }
}
