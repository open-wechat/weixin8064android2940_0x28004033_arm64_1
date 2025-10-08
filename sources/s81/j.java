package s81;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q51.a1;
import r51.r2;
import r51.t1;
import r51.u1;

/* loaded from: classes11.dex */
public class j implements r2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f353766a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f353767b;

    public j(m mVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f353766a = i16;
        this.f353767b = lVar;
    }

    @Override // r51.r2
    public void a(t1 t1Var) throws JSONException {
        a1 a1Var = new a1();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f353766a);
            if (t1Var != null) {
                jSONObject.put("buildingId", t1Var.f342318a);
                jSONObject.put("buildingName", t1Var.f342319b);
                List list = t1Var.f342320c;
                if (list != null && list.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (u1 u1Var : t1Var.f342320c) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, u1Var.f342332a);
                        jSONArray.put(jSONObject2);
                    }
                    jSONObject.put("floorList", jSONArray);
                }
                jSONObject.put("floorIndex", t1Var.f342321d);
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
        }
        a1Var.f76779f = jSONObject.toString();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f353767b;
        lVar.j(a1Var, null);
        if (!(lVar instanceof p5)) {
            lVar.w(a1Var);
        }
        jSONObject.toString();
    }
}
