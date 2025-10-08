package q51;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.location_soso.api.SoSoMapView;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import r51.b3;
import r51.c3;
import r51.f3;
import r51.y2;
import r51.z2;

/* loaded from: classes11.dex */
public class i1 extends c41.d {
    public static final int CTRL_INDEX = 2;
    public static final String NAME = "insertMap";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        try {
            return jSONObject.optInt("mapId");
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiInsertMap", "get mapId error, exception : %s", e16);
            return -1;
        }
    }

    @Override // c41.d
    public View K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject) throws JSONException {
        float fK = x8.K(jSONObject.optString("centerLatitude"), 0.0f);
        float fK2 = x8.K(jSONObject.optString("centerLongitude"), 0.0f);
        float fK3 = x8.K(jSONObject.optString("scale"), 16.0f);
        int iOptInt = jSONObject.optInt(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, 0);
        int iOptInt2 = jSONObject.optInt("skew", 0);
        int iK = (int) x8.K(jSONObject.optString("maxScale"), 20.0f);
        int iK2 = (int) x8.K(jSONObject.optString("minScale"), 3.0f);
        if (Math.abs(fK) > 90.0f || Math.abs(fK2) > 180.0f) {
            return null;
        }
        b3.a(0);
        String appId = tVar.getAppId();
        m2.j("MicroMsg.JsApiInsertMap", "insertMap appId:%s viewId:%d data:%s", appId, Integer.valueOf(H(jSONObject)), jSONObject);
        r81.i iVar = (r81.i) ((z2) uc.f.a(z2.class));
        iVar.getClass();
        try {
            jSONObject.put("mapType", 1);
            boolean zOptBoolean = jSONObject.optBoolean("enableDarkMode", false);
            ue.z zVar = ue.y.f372556b;
            if (!(zVar != null ? zVar.isDarkMode() : false)) {
                zOptBoolean = false;
            }
            jSONObject.put("enableDarkMode", zOptBoolean ? 1 : 0);
        } catch (JSONException e16) {
            m2.o("MicroMsg.WxaMapViewFactory", "", e16);
        }
        Context f139119d = tVar.getF139119d();
        String strOptString = jSONObject.optString("theme", "");
        int iOptInt3 = jSONObject.optInt("mapType", 1);
        String strOptString2 = jSONObject.optString("subKey", "");
        String appId2 = tVar.getAppId();
        String strOptString3 = jSONObject.optString("pluginId", "");
        if (TextUtils.isEmpty(strOptString3)) {
            strOptString3 = appId2;
        }
        int iOptInt4 = jSONObject.optInt("styleId", 0);
        String strB = c3.b(tVar, jSONObject);
        int iOptInt5 = jSONObject.optInt("enableDarkMode", 0);
        boolean zOptBoolean2 = jSONObject.optBoolean("enableMSAA", false);
        HashMap map = new HashMap(5);
        map.put("theme", strOptString);
        map.put("mapType", Integer.valueOf(iOptInt3));
        map.put("subKey", strOptString2);
        map.put("subId", strOptString3);
        map.put("styleId", Integer.valueOf(iOptInt4));
        map.put("enableDarkMode", Integer.valueOf(iOptInt5));
        map.put("isOverseasUser", Boolean.valueOf(iVar.a()));
        map.put("enableMSAA", Boolean.valueOf(zOptBoolean2));
        r51.n1 n1Var = new r51.n1(f139119d, strB, map);
        if (!f3.d(appId, c3.b(tVar, jSONObject), n1Var)) {
            m2.e("MicroMsg.JsApiInsertMap", "initMapView is false, return", null);
            b3.a(1);
            return null;
        }
        b3.a(2);
        boolean zOptBoolean3 = jSONObject.optBoolean("enableZoom", true);
        SoSoMapView soSoMapView = n1Var.f342200e;
        soSoMapView.getUiSettings().setZoomGesturesEnabled(zOptBoolean3);
        soSoMapView.getUiSettings().setScrollGesturesEnabled(jSONObject.optBoolean("enableScroll", true));
        soSoMapView.getUiSettings().setRotateGesturesEnabled(jSONObject.optBoolean("enableRotate", false));
        soSoMapView.getUiSettings().setCompassEnabled(jSONObject.optBoolean("showCompass", false));
        soSoMapView.getMap().setBuilding3dEffectEnable(jSONObject.optBoolean("enable3D", false));
        soSoMapView.getUiSettings().setTiltGesturesEnabled(jSONObject.optBoolean("enableOverlooking", false));
        soSoMapView.getMap().enableAutoMaxOverlooking(jSONObject.optBoolean("enableAutoMaxOverlooking", false));
        soSoMapView.getMap().setSatelliteEnabled(jSONObject.optBoolean("enableSatellite", false));
        soSoMapView.getMap().setIndoorEnabled(jSONObject.optBoolean("enableIndoor", true));
        soSoMapView.getUiSettings().setIndoorLevelPickerEnabled(jSONObject.optBoolean("enableIndoorLevelPick", false));
        soSoMapView.getUiSettings().setScaleControlsEnabled(jSONObject.optBoolean("showScale", true));
        if (jSONObject.has("enablePoi")) {
            soSoMapView.getMap().setPoisEnabled(jSONObject.optBoolean("enablePoi", true));
        }
        if (jSONObject.has("enableBuilding")) {
            soSoMapView.getMap().showBuilding(jSONObject.optBoolean("enableBuilding", true));
        }
        n1Var.X(iK);
        n1Var.Y(iK2);
        n1Var.D(fK, fK2, fK3, iOptInt, iOptInt2, false);
        tVar.x(new m0(this, n1Var));
        tVar.A(new n0(this, n1Var));
        tVar.f(new o0(this, tVar, appId, jSONObject));
        FrameLayout frameLayout = n1Var.f342196c;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(frameLayout, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/map/JsApiInsertMap", "inflateView", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponentView;Lorg/json/JSONObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        frameLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(frameLayout, "com/tencent/mm/plugin/appbrand/jsapi/map/JsApiInsertMap", "inflateView", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponentView;Lorg/json/JSONObject;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return new CoverViewContainer(tVar.getF139119d(), frameLayout);
    }

    @Override // c41.d
    public void N(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        y2 y2VarB = f3.b(tVar.getAppId(), c3.b(tVar, jSONObject));
        if (y2VarB == null) {
            m2.e("MicroMsg.JsApiInsertMap", "mapView is null, error, return", null);
            return;
        }
        r51.n1 n1Var = (r51.n1) y2VarB;
        n1Var.f342204g = new p0(this, i16, tVar);
        n1Var.f342206h = new q0(this, i16, tVar);
        n1Var.F = new r0(this, i16, tVar);
        n1Var.f342208i = new s0(this, i16, tVar);
        n1Var.G = new t0(this, i16, tVar);
        n1Var.b0(jSONObject.optBoolean("showLocation"));
        n1Var.Z(new u0(this, i16, tVar, y2VarB));
        n1Var.K = new h0(this, i16, tVar);
        n1Var.f342210j = new i0(this, i16, tVar);
        n1Var.T(new j0(this, i16, tVar));
        n1Var.f342238x = new k0(this, i16, tVar);
        n1Var.f342240y = new l0(this, i16, tVar);
    }
}
