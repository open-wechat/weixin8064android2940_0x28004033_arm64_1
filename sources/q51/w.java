package q51;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class w extends b {
    public static final int CTRL_INDEX = 525;
    public static final String NAME = "getMapIndoorFloor";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiGetMapActiveIndoorInfo", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiGetMapActiveIndoorInfo", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiGetMapActiveIndoorInfo", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        r51.n1 n1Var = (r51.n1) y2VarE;
        r51.t1 t1Var = n1Var.L;
        if (t1Var == null) {
            t1Var = new r51.t1();
            t1Var.f342318a = "";
            t1Var.f342319b = "";
            t1Var.f342320c = new LinkedList();
            t1Var.f342321d = -1;
        }
        HashMap map = new HashMap();
        try {
            map.put("buildingId", t1Var.f342318a);
            map.put("buildingName", t1Var.f342319b);
            List list = t1Var.f342320c;
            if (list != null && ((LinkedList) list).size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (r51.u1 u1Var : t1Var.f342320c) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, u1Var.f342332a);
                    jSONArray.put(jSONObject2);
                }
                map.put("floorList", jSONArray);
            }
            map.put("floorIndex", Integer.valueOf(t1Var.f342321d));
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiGetMapActiveIndoorInfo", "put JSON data error : %s", e16);
        }
        m2.j("MicroMsg.JsApiGetMapActiveIndoorInfo", "getMapActiveIndoorInfo ok, values:%s", map.toString());
        C(lVar, i16, r("ok", map), true, n1Var instanceof r81.h);
    }
}
