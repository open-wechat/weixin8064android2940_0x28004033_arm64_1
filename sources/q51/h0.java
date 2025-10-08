package q51;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.r2;

/* loaded from: classes11.dex */
public class h0 implements r2 {

    /* renamed from: a */
    public final /* synthetic */ int f333138a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f333139b;

    public h0(i1 i1Var, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f333138a = i16;
        this.f333139b = tVar;
    }

    @Override // r51.r2
    public void a(r51.t1 t1Var) throws JSONException {
        a1 a1Var = new a1();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f333138a);
            if (t1Var != null) {
                jSONObject.put("buildingId", t1Var.f342318a);
                jSONObject.put("buildingName", t1Var.f342319b);
                List list = t1Var.f342320c;
                if (list != null && list.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (r51.u1 u1Var : t1Var.f342320c) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, u1Var.f342332a);
                        jSONArray.put(jSONObject2);
                    }
                    jSONObject.put("floorList", jSONArray);
                }
                jSONObject.put("floorIndex", t1Var.f342321d);
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertMap", "put JSON data error : %s", e16);
        }
        a1Var.f76779f = jSONObject.toString();
        this.f333139b.j(a1Var, null);
        jSONObject.toString();
    }
}
