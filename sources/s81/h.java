package s81;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;
import q51.f1;
import r51.k2;
import r51.s2;

/* loaded from: classes11.dex */
public class h implements s2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f353757a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f353758b;

    public h(m mVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f353757a = i16;
        this.f353758b = lVar;
    }

    @Override // r51.s2
    public void a(k2 k2Var) throws JSONException {
        f1 f1Var = new f1();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f353757a);
            jSONObject.put("latitude", k2Var.f342143a);
            jSONObject.put("longitude", k2Var.f342144b);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, k2Var.f342145c);
            if (!x8.K0(k2Var.f342146d)) {
                jSONObject.put("buildingId", k2Var.f342146d);
                jSONObject.put("floorName", k2Var.f342147e);
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
        }
        f1Var.f76779f = jSONObject.toString();
        this.f353758b.j(f1Var, null);
        jSONObject.toString();
    }
}
