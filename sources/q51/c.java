package q51;

import android.graphics.Color;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class c extends b {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "addMapArc";

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        String str3;
        int i17;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObjectOptJSONObject;
        int color;
        c cVar = this;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = lVar;
        int i18 = i16;
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiAddMapArc", "data is null", null);
            lVar2.a(i18, cVar.o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiAddMapArc", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiAddMapArc", "mapView is null, return", null);
            lVar2.a(i18, cVar.o("fail:mapview is null"));
            return;
        }
        if (!jSONObject.has(d4.COL_ID) || !jSONObject.has("start") || !jSONObject.has("end")) {
            m2.e("MicroMsg.JsApiAddMapArc", "id or start or end point is empty", null);
            lVar2.a(i18, cVar.o("fail:invalid data"));
            return;
        }
        try {
            i17 = jSONObject.getInt(d4.COL_ID);
            jSONObject2 = jSONObject.getJSONObject("start");
            jSONObject3 = jSONObject.getJSONObject("end");
            jSONObjectOptJSONObject = jSONObject.optJSONObject(StateEvent.ActionValue.STAGE_PASS);
        } catch (Exception e16) {
            e = e16;
            str = "fail:invalid data";
            str2 = "MicroMsg.JsApiAddMapArc";
        }
        try {
            double dOptDouble = jSONObject.optDouble("angle", 0.0d);
            str = "fail:invalid data";
            try {
                double dOptDouble2 = jSONObject.optDouble("width", 0.0d);
                try {
                    color = zc1.z.l(jSONObject.optString("color", ""));
                } catch (Exception unused) {
                    color = Color.parseColor("#000000");
                }
                try {
                    str3 = "";
                    try {
                        if (!((r51.n1) y2VarE).q(i17, new r51.w1(jSONObject2.optDouble("latitude", 0.0d), jSONObject2.optDouble("longitude", 0.0d)), new r51.w1(jSONObject3.optDouble("latitude", 0.0d), jSONObject3.optDouble("longitude", 0.0d)), jSONObjectOptJSONObject != null ? new r51.w1(jSONObjectOptJSONObject.optDouble("latitude", 0.0d), jSONObjectOptJSONObject.optDouble("longitude", 0.0d)) : null, (float) dOptDouble, (float) dOptDouble2, color)) {
                            cVar = this;
                            lVar2 = lVar;
                            i18 = i16;
                            str2 = "MicroMsg.JsApiAddMapArc";
                            try {
                                m2.e(str2, "add fail", null);
                                lVar2.a(i18, cVar.o("fail:addMapArc is invalid"));
                                return;
                            } catch (Exception e17) {
                                e = e17;
                                m2.n(str2, e, str3, new Object[0]);
                                m2.e(str2, "handle data has exception", null);
                                lVar2.a(i18, cVar.o(str));
                            }
                        }
                        cVar = this;
                        try {
                            lVar2 = lVar;
                            i18 = i16;
                            try {
                                lVar2.a(i18, cVar.o("ok"));
                            } catch (Exception e18) {
                                e = e18;
                                str2 = "MicroMsg.JsApiAddMapArc";
                                m2.n(str2, e, str3, new Object[0]);
                                m2.e(str2, "handle data has exception", null);
                                lVar2.a(i18, cVar.o(str));
                            }
                        } catch (Exception e19) {
                            e = e19;
                            lVar2 = lVar;
                            i18 = i16;
                            str2 = "MicroMsg.JsApiAddMapArc";
                            m2.n(str2, e, str3, new Object[0]);
                            m2.e(str2, "handle data has exception", null);
                            lVar2.a(i18, cVar.o(str));
                        }
                    } catch (Exception e26) {
                        e = e26;
                        cVar = this;
                    }
                } catch (Exception e27) {
                    e = e27;
                    cVar = this;
                    lVar2 = lVar;
                    i18 = i16;
                    str3 = "";
                    str2 = "MicroMsg.JsApiAddMapArc";
                    m2.n(str2, e, str3, new Object[0]);
                    m2.e(str2, "handle data has exception", null);
                    lVar2.a(i18, cVar.o(str));
                }
            } catch (Exception e28) {
                e = e28;
            }
        } catch (Exception e29) {
            e = e29;
            str = "fail:invalid data";
            str2 = "MicroMsg.JsApiAddMapArc";
            str3 = "";
            m2.n(str2, e, str3, new Object[0]);
            m2.e(str2, "handle data has exception", null);
            lVar2.a(i18, cVar.o(str));
        }
    }
}
