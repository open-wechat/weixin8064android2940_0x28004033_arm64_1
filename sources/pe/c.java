package pe;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c extends z0 {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "getSkylineInfoSync";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(l lVar, JSONObject jSONObject) throws JSONException {
        HashMap mapA = a.f326687a.a((y) lVar);
        m2.j("JsApiGetSkylineInfoSync", "getSkylineInfoSync: " + mapA, null);
        String str = z.f182616a;
        mapA.put("errno", 0);
        String strT = t("ok", mapA);
        o.f(strT, "makeReturnJson(...)");
        return strT;
    }
}
