package pe;

import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class b extends f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "getSkylineInfo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        y yVar = (y) lVar;
        HashMap mapA = a.f326687a.a(yVar);
        m2.j("JsApiGetSkylineInfo", "getSkylineInfo: " + mapA, null);
        if (yVar != null) {
            String str = z.f182616a;
            mapA.put("errno", 0);
            yVar.a(i16, t("ok", mapA));
        }
    }
}
