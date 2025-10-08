package u51;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.SocketException;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 615;
    public static final String NAME = "checkNetworkAPIURL";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws SocketException {
        boolean zS;
        if (jSONObject == null) {
            lVar.a(i16, o("fail:data nil"));
            m2.s("MicroMsg.JsApiCheckNetworkAPIURL", "data is null", null);
            return;
        }
        HashMap map = new HashMap();
        String strOptString = jSONObject.optString(ProviderConstants.API_PATH, "");
        String strOptString2 = jSONObject.optString("url", "");
        if (x8.K0(strOptString) || x8.K0(strOptString2)) {
            m2.s("MicroMsg.JsApiCheckNetworkAPIURL", "invalid api:%s,url:%s", strOptString, strOptString2);
            map.put("isValid", Boolean.FALSE);
            lVar.a(i16, r("fail:api or url invalid", map));
            return;
        }
        ia1.a aVar = (ia1.a) lVar.b(ia1.a.class);
        int iT = 0;
        if (strOptString.equalsIgnoreCase("request")) {
            zS = ia1.j0.s(aVar.f268704q, strOptString2, false);
        } else if (strOptString.equalsIgnoreCase("websocket")) {
            zS = ia1.j0.s(aVar.f268705r, strOptString2, aVar.A);
        } else if (strOptString.equalsIgnoreCase("downloadFile")) {
            zS = ia1.j0.s(aVar.f268707t, strOptString2, false);
        } else if (strOptString.equalsIgnoreCase("uploadFile")) {
            zS = ia1.j0.s(aVar.f268706s, strOptString2, false);
        } else if (strOptString.equalsIgnoreCase("udp")) {
            zS = ia1.j0.s(aVar.f268708u, strOptString2, false);
        } else {
            if (!strOptString.equalsIgnoreCase("tcp")) {
                m2.s("MicroMsg.JsApiCheckNetworkAPIURL", "hy: unknown api: %s", strOptString);
                map.put("isValid", Boolean.FALSE);
                lVar.a(i16, r("fail:unknow api", map));
                return;
            }
            zS = ia1.j0.s(aVar.f268709v, strOptString2, false);
        }
        String str = (String) ia1.j0.B(strOptString2).get("host");
        if (!x8.K0(str)) {
            m2.j("MicroMsg.JsApiCheckNetworkAPIURL", "ipHost:%s", str);
            iT = ia1.j0.t(str);
        }
        m2.j("MicroMsg.JsApiCheckNetworkAPIURL", "checkRet:%b,ipCheckRet:%d,api:%s,url:%s", Boolean.valueOf(zS), Integer.valueOf(iT), strOptString, strOptString2);
        if (zS) {
            map.put("isInDomainList", Boolean.TRUE);
        } else {
            map.put("isInDomainList", Boolean.FALSE);
        }
        if (iT == 0) {
            Boolean bool = Boolean.FALSE;
            map.put("isInLAN", bool);
            map.put("isLocalHost", bool);
        } else if (iT == 1) {
            Boolean bool2 = Boolean.TRUE;
            map.put("isInLAN", bool2);
            map.put("isLocalHost", bool2);
        } else if (iT == 2) {
            map.put("isInLAN", Boolean.TRUE);
            map.put("isLocalHost", Boolean.FALSE);
        }
        lVar.a(i16, r("ok", map));
    }
}
