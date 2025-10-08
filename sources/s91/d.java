package s91;

import ah0.v;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d extends f {
    public static final int CTRL_INDEX = 1277;
    public static final String NAME = "removeMagicBrushFrame";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject data, int i16) throws JSONException {
        y env = (y) lVar;
        o.g(env, "env");
        o.g(data, "data");
        this.f76531e = false;
        if (data.has("frameId")) {
            v.V(new c(data, env, this, i16));
            return;
        }
        String str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 101);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        env.a(i16, u(str, jSONObject));
    }
}
