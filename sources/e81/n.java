package e81;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 315;
    public static final String NAME = "stopWifi";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.JsApiStopWifi", "invoke registerHotspotHelper", null);
        Context context = lVar.getContext();
        if (context == null) {
            m2.e("MicroMsg.JsApiStopWifi", "mContext is null, invoke fail!", null);
            HashMap map = new HashMap();
            map.put("errCode", 12010);
            String str = z.f182616a;
            map.put("errno", 4);
            lVar.a(i16, t("fail:context is null", map));
            return;
        }
        if (!m.f219747g) {
            m2.e("MicroMsg.JsApiStopWifi", "not invoke startWifi", null);
            HashMap map2 = new HashMap();
            map2.put("errCode", 12000);
            String str2 = z.f182616a;
            map2.put("errno", 1505001);
            lVar.a(i16, t("fail:not invoke startWifi", map2));
            return;
        }
        f81.d.b(context);
        m.f219747g = false;
        HashMap map3 = new HashMap();
        map3.put("errCode", 0);
        String str3 = z.f182616a;
        map3.put("errno", 0);
        lVar.a(i16, t("ok", map3));
    }
}
