package r81;

import android.content.Context;
import android.text.TextUtils;
import android.view.Surface;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONObject;
import q51.i1;
import r51.c3;
import r51.f3;
import r51.n1;
import r51.z2;
import s81.j;
import s81.k;
import s81.m;
import ue.y;
import zc1.z;

/* loaded from: classes11.dex */
public class b extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f343110h;

    public b(c cVar) {
        this.f343110h = cVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        n1 n1Var;
        n1 hVar;
        c cVar = this.f343110h;
        g gVar = cVar.f343115h;
        m mVar = (m) cVar.f343111d;
        l lVar = cVar.f343112e;
        JSONObject jSONObject = cVar.f343113f;
        Surface surface = gVar.f343124i;
        mVar.getClass();
        m2.j("MicroMsg.JsApiInsertXWebMap", "insertXwebMap:%s", jSONObject);
        double dF = x8.F(jSONObject.optString("centerLatitude"), 0.0d);
        double dF2 = x8.F(jSONObject.optString("centerLongitude"), 0.0d);
        float fOptDouble = (float) jSONObject.optDouble("scale", 16.0d);
        int iOptInt = jSONObject.optInt(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, 0);
        int iOptInt2 = jSONObject.optInt("skew", 0);
        int iK = (int) x8.K(jSONObject.optString("maxScale"), 20.0f);
        int iK2 = (int) x8.K(jSONObject.optString("minScale"), 3.0f);
        if (Math.abs(dF) > 90.0d || Math.abs(dF2) > 180.0d) {
            n1Var = null;
        } else {
            String appId = lVar.getAppId();
            String strOptString = jSONObject.optString("theme", "");
            String strOptString2 = jSONObject.optString("subKey", "");
            String appId2 = lVar.getAppId();
            String strOptString3 = jSONObject.optString("pluginId", "");
            if (TextUtils.isEmpty(strOptString3)) {
                strOptString3 = appId2;
            }
            int iOptInt3 = jSONObject.optInt("styleId", 0);
            boolean zOptBoolean = jSONObject.optBoolean("enableDarkMode", false);
            boolean zOptBoolean2 = jSONObject.optBoolean("enableMSAA", false);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("position");
            if (jSONObjectOptJSONObject == null) {
                m2.e("MicroMsg.JsApiInsertXWebMap", "positionObj is null, err, return", null);
                n1Var = null;
            } else {
                int iJ = z.j(jSONObjectOptJSONObject, "width", 0);
                int iJ2 = z.j(jSONObjectOptJSONObject, "height", 0);
                String strB = c3.b(lVar, jSONObject);
                HashMap map = new HashMap(5);
                map.put("theme", strOptString);
                map.put("subKey", strOptString2);
                map.put("subId", strOptString3);
                map.put("styleId", Integer.valueOf(iOptInt3));
                map.put("surface", surface);
                map.put("width", Integer.valueOf(iJ));
                map.put("height", Integer.valueOf(iJ2));
                map.put("mapType", 2);
                map.put("enableDarkMode", Integer.valueOf(zOptBoolean ? 1 : 0));
                map.put("enableMSAA", Boolean.valueOf(zOptBoolean2));
                z2 z2Var = (z2) uc.f.a(z2.class);
                Context f139119d = lVar.getF139119d();
                i iVar = (i) z2Var;
                iVar.getClass();
                if (f139119d == null) {
                    hVar = null;
                } else {
                    int iD = c3.d(map, "mapType", 1);
                    int iD2 = c3.d(map, "enableDarkMode", 0);
                    ue.z zVar = y.f372556b;
                    if (!(zVar != null ? zVar.isDarkMode() : false)) {
                        iD2 = 0;
                    }
                    map.put("enableDarkMode", Integer.valueOf(iD2));
                    map.put("isOverseasUser", Boolean.valueOf(iVar.a()));
                    hVar = iD == 2 ? new h(f139119d, strB, map) : new n1(f139119d, strB, map);
                }
                if (hVar == null) {
                    n1Var = null;
                    m2.e("MicroMsg.JsApiInsertXWebMap", "mapView is null, return", null);
                } else {
                    n1Var = null;
                    if (f3.d(appId, c3.b(lVar, jSONObject), hVar)) {
                        hVar.f342200e.getUiSettings().setZoomGesturesEnabled(jSONObject.optBoolean("enableZoom", true));
                        hVar.f342200e.getUiSettings().setScrollGesturesEnabled(jSONObject.optBoolean("enableScroll", true));
                        hVar.f342200e.getUiSettings().setRotateGesturesEnabled(jSONObject.optBoolean("enableRotate", false));
                        hVar.f342200e.getUiSettings().setCompassEnabled(jSONObject.optBoolean("showCompass", false));
                        hVar.f342200e.getMap().setBuilding3dEffectEnable(jSONObject.optBoolean("enable3D", false));
                        hVar.f342200e.getUiSettings().setTiltGesturesEnabled(jSONObject.optBoolean("enableOverlooking", false));
                        hVar.f342200e.getMap().enableAutoMaxOverlooking(jSONObject.optBoolean("enableAutoMaxOverlooking", false));
                        hVar.f342200e.getMap().setSatelliteEnabled(jSONObject.optBoolean("enableSatellite", false));
                        hVar.f342200e.getMap().setIndoorEnabled(jSONObject.optBoolean("enableIndoor", true));
                        hVar.f342200e.getUiSettings().setIndoorLevelPickerEnabled(jSONObject.optBoolean("enableIndoorLevelPick", false));
                        hVar.f342200e.getUiSettings().setScaleControlsEnabled(jSONObject.optBoolean("showScale", true));
                        if (jSONObject.has("enablePoi")) {
                            hVar.f342200e.getMap().setPoisEnabled(jSONObject.optBoolean("enablePoi", true));
                        }
                        if (jSONObject.has("enableBuilding")) {
                            hVar.f342200e.getMap().showBuilding(jSONObject.optBoolean("enableBuilding", true));
                        }
                        hVar.X(iK);
                        hVar.Y(iK2);
                        hVar.D(dF, dF2, fOptDouble, iOptInt, iOptInt2, false);
                        FrameLayout frameLayout = hVar.f342196c;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(frameLayout, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/xwebplugin/map/jsapi/JsApiInsertXWebMap", i1.NAME, "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponent;Lorg/json/JSONObject;Landroid/view/Surface;)Lcom/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/IMapView;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        frameLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(frameLayout, "com/tencent/mm/plugin/appbrand/jsapi/xwebplugin/map/jsapi/JsApiInsertXWebMap", i1.NAME, "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponent;Lorg/json/JSONObject;Landroid/view/Surface;)Lcom/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/IMapView;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        int iC = c3.c(jSONObject);
                        hVar.f342204g = new s81.d(mVar, iC, lVar);
                        hVar.f342206h = new s81.e(mVar, iC, lVar);
                        hVar.F = new s81.f(mVar, iC, lVar);
                        hVar.f342208i = new s81.g(mVar, iC, lVar);
                        hVar.G = new s81.h(mVar, iC, lVar);
                        hVar.b0(jSONObject.optBoolean("showLocation"));
                        hVar.Z(new s81.i(mVar, iC, lVar, hVar));
                        hVar.K = new j(mVar, iC, lVar);
                        hVar.f342210j = new k(mVar, iC, lVar);
                        hVar.T(new s81.l(mVar, iC, lVar));
                        hVar.f342238x = new s81.b(mVar, iC, lVar);
                        hVar.f342240y = new s81.c(mVar, iC, lVar);
                        n1Var = hVar;
                    } else {
                        m2.e("MicroMsg.JsApiInsertXWebMap", "initMapView is false, return", null);
                    }
                }
            }
        }
        gVar.f343125m = n1Var;
        return Boolean.FALSE;
    }
}
