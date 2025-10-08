package q51;

import android.view.View;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONArray;
import org.json.JSONObject;
import r51.b3;
import r51.c3;
import r51.f3;
import r51.y2;

/* loaded from: classes11.dex */
public class e2 extends c41.h {
    public static final int CTRL_INDEX = 4;
    public static final String NAME = "updateMap";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        try {
            return jSONObject.optInt("mapId");
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiUpdateMap", "get mapId error, exception : %s", e16);
            return -1;
        }
    }

    @Override // c41.h
    public boolean K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        b3.a(3);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiUpdateMap", "data is null", null);
            return false;
        }
        String appId = tVar.getAppId();
        m2.j("MicroMsg.JsApiUpdateMap", "updateView appId:%s viewId:%d data:%s", appId, Integer.valueOf(i16), jSONObject);
        y2 y2VarB = f3.b(appId, c3.b(tVar, jSONObject));
        if (y2VarB == null) {
            m2.e("MicroMsg.JsApiUpdateMap", "mapView is null, return", null);
            return false;
        }
        if (jSONObject.has("enableZoom")) {
            ((r51.n1) y2VarB).f342200e.getUiSettings().setZoomGesturesEnabled(jSONObject.optBoolean("enableZoom", true));
        }
        if (jSONObject.has("enableScroll")) {
            ((r51.n1) y2VarB).f342200e.getUiSettings().setScrollGesturesEnabled(jSONObject.optBoolean("enableScroll", true));
        }
        if (jSONObject.has("enableRotate")) {
            ((r51.n1) y2VarB).f342200e.getUiSettings().setRotateGesturesEnabled(jSONObject.optBoolean("enableRotate", true));
        }
        if (jSONObject.has("showCompass")) {
            ((r51.n1) y2VarB).f342200e.getUiSettings().setCompassEnabled(jSONObject.optBoolean("showCompass", false));
        }
        if (jSONObject.has("enable3D")) {
            ((r51.n1) y2VarB).f342200e.getMap().setBuilding3dEffectEnable(jSONObject.optBoolean("enable3D", false));
        }
        if (jSONObject.has("enableOverlooking")) {
            ((r51.n1) y2VarB).f342200e.getUiSettings().setTiltGesturesEnabled(jSONObject.optBoolean("enableOverlooking", false));
        }
        if (jSONObject.has("enableAutoMaxOverlooking")) {
            ((r51.n1) y2VarB).f342200e.getMap().enableAutoMaxOverlooking(jSONObject.optBoolean("enableAutoMaxOverlooking", false));
        }
        if (jSONObject.has("enableSatellite")) {
            ((r51.n1) y2VarB).f342200e.getMap().setSatelliteEnabled(jSONObject.optBoolean("enableSatellite", false));
        }
        if (jSONObject.has("enableTraffic")) {
            ((r51.n1) y2VarB).f342200e.getMap().setTrafficEnabled(jSONObject.optBoolean("enableTraffic", false));
        }
        if (jSONObject.has("enableIndoor")) {
            ((r51.n1) y2VarB).f342200e.getMap().setIndoorEnabled(jSONObject.optBoolean("enableIndoor", false));
        }
        if (jSONObject.has("enableIndoorLevelPick")) {
            ((r51.n1) y2VarB).f342200e.getUiSettings().setIndoorLevelPickerEnabled(jSONObject.optBoolean("enableIndoorLevelPick", false));
        }
        if (jSONObject.has("showLocation")) {
            ((r51.n1) y2VarB).b0(jSONObject.optBoolean("showLocation", false));
        }
        if (jSONObject.has("showScale")) {
            ((r51.n1) y2VarB).f342200e.getUiSettings().setScaleControlsEnabled(jSONObject.optBoolean("showScale", true));
        }
        if (jSONObject.has("styleId")) {
            int iOptInt = jSONObject.optInt("styleId", 0);
            r51.n1 n1Var = (r51.n1) y2VarB;
            m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s setMapStyle: %d", n1Var, Integer.valueOf(iOptInt));
            n1Var.f342200e.getMap().setMapStyle(iOptInt);
        }
        if (jSONObject.has("maxScale")) {
            ((r51.n1) y2VarB).X((int) x8.K(jSONObject.optString("maxScale"), 20.0f));
        }
        if (jSONObject.has("minScale")) {
            ((r51.n1) y2VarB).Y((int) x8.K(jSONObject.optString("minScale"), 3.0f));
        }
        if (jSONObject.has("enablePoi")) {
            ((r51.n1) y2VarB).f342200e.getMap().setPoisEnabled(jSONObject.optBoolean("enablePoi", true));
        }
        if (jSONObject.has("enableBuilding")) {
            ((r51.n1) y2VarB).f342200e.getMap().showBuilding(jSONObject.optBoolean("enableBuilding", true));
        }
        try {
            if (jSONObject.has("covers")) {
                r51.n1 n1Var2 = (r51.n1) y2VarB;
                n1Var2.J();
                JSONArray jSONArray = new JSONArray(jSONObject.optString("covers"));
                int i17 = 0;
                while (i17 < jSONArray.length()) {
                    JSONObject jSONObject2 = (JSONObject) jSONArray.get(i17);
                    double dF = x8.F(jSONObject2.optString("latitude"), 0.0d);
                    JSONArray jSONArray2 = jSONArray;
                    double dF2 = x8.F(jSONObject2.optString("longitude"), 0.0d);
                    String strZ = ((l21.e) tVar.B(l21.e.class)).Z(tVar, jSONObject2.optString("iconPath"));
                    float fOptDouble = (float) jSONObject2.optDouble(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, 0.0d);
                    r51.q1 q1Var = new r51.q1();
                    q1Var.f342299a = dF;
                    q1Var.f342300b = dF2;
                    q1Var.f342301c = strZ;
                    q1Var.f342302d = fOptDouble;
                    n1Var2.l(q1Var, (l21.d) tVar.B(l21.d.class));
                    i17++;
                    jSONArray = jSONArray2;
                }
            }
            if (jSONObject.has("scale") || jSONObject.has(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION) || jSONObject.has("skew") || jSONObject.has("centerLatitude") || jSONObject.has("centerLongitude")) {
                float fOptDouble2 = (float) jSONObject.optDouble("scale", -1.0d);
                float fOptDouble3 = (float) jSONObject.optDouble(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, -1.0d);
                float fOptDouble4 = (float) jSONObject.optDouble("skew", -1.0d);
                r51.n1 n1Var3 = (r51.n1) y2VarB;
                n1Var3.D(x8.F(jSONObject.optString("centerLatitude", "-1"), -1.0d), x8.F(jSONObject.optString("centerLongitude", "-1"), -1.0d), -1.0f, -1.0f, -1.0f, false);
                n1Var3.D(-1.0d, -1.0d, fOptDouble2, fOptDouble3, fOptDouble4, true);
            }
            b3.a(4);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiUpdateMap", "parse covers error, exception : %s", e16);
            return false;
        }
    }
}
