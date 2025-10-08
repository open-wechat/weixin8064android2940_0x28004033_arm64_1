package m94;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import kotlin.Metadata;
import mh4.l2;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lm94/d;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-topstory_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class d extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("MicroMsg.LiteAppJsApiGetNetworkType", jSONObject != null ? jSONObject.toString() : null, null);
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("retCode", 0);
                jSONObject2.put("networkType", y());
                this.f134947f.d(jSONObject2, false);
            } catch (Exception unused) {
                this.f134947f.a("Error");
            }
        }
    }

    public final String y() {
        return w4.y(a3.f181960a) ? "wifi" : l2.k() ? "wangka" : w4.r(a3.f181960a) ? "5g" : w4.q(a3.f181960a) ? "4g" : w4.p(a3.f181960a) ? "3g" : w4.o(a3.f181960a) ? "2g" : !w4.s(a3.f181960a) ? "fail" : LiteAppCenter.FRAMEWORK_TYPE_NONE;
    }
}
