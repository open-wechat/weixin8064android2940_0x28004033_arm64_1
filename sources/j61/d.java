package j61;

import com.tencent.map.geolocation.sapp.internal.TencentExtraKeys;
import com.tencent.mm.plugin.appbrand.page.p5;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    public static int CTRL_INDEX = 71;
    public static String NAME = "getCurrentRoute";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put(TencentExtraKeys.LOCATION_KEY_ROUTE, ((p5) lVar).e1());
        return r("ok", map);
    }
}
