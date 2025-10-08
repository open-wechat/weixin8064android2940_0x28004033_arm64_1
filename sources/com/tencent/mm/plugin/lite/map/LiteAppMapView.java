package com.tencent.mm.plugin.lite.map;

import android.content.Context;
import android.graphics.Color;
import android.location.Location;
import android.view.View;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mapsdk.raster.model.CameraPosition;
import com.tencent.mapsdk.raster.model.IndoorInfo;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mapsdk.raster.model.MarkerOptions;
import com.tencent.mapsdk.raster.model.OverlayLevel;
import com.tencent.mapsdk.raster.model.Polyline;
import com.tencent.mapsdk.raster.model.PolylineOptions;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tencentmap.mapsdk.map.CameraUpdateFactory;
import com.tencent.tencentmap.mapsdk.map.MapView;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import com.tencent.tencentmap.mapsdk.map.UiSettings;
import com.tencent.tencentmap.mapsdk.maps.CustomLocationProvider;
import com.tencent.tencentmap.mapsdk.maps.TencentMapInitializer;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import g70.f;
import gl.d4;
import h03.a;
import h03.b;
import h03.c;
import h03.h;
import h03.i;
import h03.k;
import h03.l;
import h03.m;
import h03.n;
import h03.o;
import h03.q;
import h03.r;
import h70.j;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import io.flutter.plugin.editing.SpellCheckPlugin;
import io.flutter.plugin.platform.PlatformView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import o20.g;
import r51.y1;
import r51.z1;
import ru0.e;
import ru0.p;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BG\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0018\u0010\f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/lite/map/LiteAppMapView;", "Lio/flutter/plugin/platform/PlatformView;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Landroidx/lifecycle/v;", "Lio/flutter/plugin/common/PluginRegistry$RequestPermissionsResultListener;", "Landroid/content/Context;", "context", "", d4.COL_ID, "", "", "", "creationParams", "Lio/flutter/plugin/common/MethodChannel;", "channel", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "activityPluginBinding", "<init>", "(Landroid/content/Context;ILjava/util/Map;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class LiteAppMapView implements PlatformView, MethodChannel.MethodCallHandler, v, PluginRegistry.RequestPermissionsResultListener {
    public boolean A;
    public boolean B;
    public boolean C;
    public Location D;
    public e E;
    public a F;
    public boolean G;
    public final HashMap H = new HashMap();
    public final HashMap I = new HashMap();

    /* renamed from: J */
    public final q f135473J;
    public final r K;

    /* renamed from: d */
    public final Context f135474d;

    /* renamed from: e */
    public final MethodChannel f135475e;

    /* renamed from: f */
    public ActivityPluginBinding f135476f;

    /* renamed from: g */
    public MapView f135477g;

    /* renamed from: h */
    public boolean f135478h;

    /* renamed from: i */
    public double f135479i;

    /* renamed from: m */
    public double f135480m;

    /* renamed from: n */
    public double f135481n;

    /* renamed from: o */
    public double f135482o;

    /* renamed from: p */
    public double f135483p;

    /* renamed from: q */
    public lf0.e f135484q;

    /* renamed from: r */
    public String f135485r;

    /* renamed from: s */
    public lf0.e f135486s;

    /* renamed from: t */
    public double f135487t;

    /* renamed from: u */
    public double f135488u;

    /* renamed from: v */
    public boolean f135489v;

    /* renamed from: w */
    public boolean f135490w;

    /* renamed from: x */
    public boolean f135491x;

    /* renamed from: y */
    public boolean f135492y;

    /* renamed from: z */
    public boolean f135493z;

    public LiteAppMapView(Context context, int i16, Map<String, ? extends Object> map, MethodChannel methodChannel, ActivityPluginBinding activityPluginBinding) {
        UiSettings uiSettings;
        UiSettings uiSettings2;
        UiSettings uiSettings3;
        UiSettings uiSettings4;
        UiSettings uiSettings5;
        this.f135474d = context;
        this.f135475e = methodChannel;
        this.f135476f = activityPluginBinding;
        this.f135481n = 16.0d;
        this.f135482o = 3.0d;
        this.f135483p = 20.0d;
        this.f135484q = new lf0.e();
        this.f135485r = "standard";
        this.f135486s = new lf0.e();
        this.f135489v = true;
        this.f135490w = true;
        this.f135493z = true;
        this.A = true;
        o oVar = new o(this);
        q qVar = new q(this);
        this.f135473J = qVar;
        r rVar = new r(this);
        this.K = rVar;
        ActivityPluginBinding activityPluginBinding2 = this.f135476f;
        if ((activityPluginBinding2 != null ? activityPluginBinding2.getLifecycle() : null) instanceof HiddenLifecycleReference) {
            ActivityPluginBinding activityPluginBinding3 = this.f135476f;
            Object lifecycle = activityPluginBinding3 != null ? activityPluginBinding3.getLifecycle() : null;
            kotlin.jvm.internal.o.e(lifecycle, "null cannot be cast to non-null type io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference");
            ((HiddenLifecycleReference) lifecycle).getLifecycle().a(this);
        }
        ActivityPluginBinding activityPluginBinding4 = this.f135476f;
        if (activityPluginBinding4 != null) {
            activityPluginBinding4.addRequestPermissionsResultListener(this);
        }
        j jVar = (j) n0.c(j.class);
        ActivityPluginBinding activityPluginBinding5 = this.f135476f;
        kotlin.jvm.internal.o.d(activityPluginBinding5);
        m2.j("MicroMsg.LiteAppMapView", "checkPermission checkLocation: " + ((f) jVar).ga(activityPluginBinding5.getActivity(), new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 156, null, null), null);
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(this);
        }
        TencentMapInitializer.setAgreePrivacy(true);
        CustomLocationProvider.getInstance().setMyLocationSource(null, oVar);
        ((n20.e) ((g) n0.c(g.class))).getClass();
        this.E = p.d();
        MapView mapView = new MapView(context);
        this.f135477g = mapView;
        mapView.onCreate(null);
        MapView mapView2 = this.f135477g;
        if (mapView2 != null) {
            mapView2.onResume();
        }
        MapView mapView3 = this.f135477g;
        TencentMap map2 = mapView3 != null ? mapView3.getMap() : null;
        Boolean bool = (Boolean) (map != null ? map.get("showLocation") : null);
        this.f135478h = bool != null ? bool.booleanValue() : false;
        Double d16 = (Double) (map != null ? map.get("longitude") : null);
        this.f135479i = d16 != null ? d16.doubleValue() : 0.0d;
        Double d17 = (Double) (map != null ? map.get("latitude") : null);
        this.f135480m = d17 != null ? d17.doubleValue() : 0.0d;
        Double d18 = (Double) (map != null ? map.get(V2TXJSAdapterConstants.PUSHER_KEY_ZOOM) : null);
        this.f135481n = d18 != null ? d18.doubleValue() : 0.0d;
        Double d19 = (Double) (map != null ? map.get("minZoom") : null);
        this.f135482o = d19 != null ? d19.doubleValue() : 0.0d;
        Double d26 = (Double) (map != null ? map.get("maxZoom") : null);
        this.f135483p = d26 != null ? d26.doubleValue() : 0.0d;
        String str = (String) (map != null ? map.get("initialMarkers") : null);
        this.f135484q = new lf0.e(str == null ? "[]" : str);
        String str2 = (String) (map != null ? map.get("mapType") : null);
        this.f135485r = str2 == null ? "standard" : str2;
        String str3 = (String) (map != null ? map.get("initialPolylines") : null);
        this.f135486s = new lf0.e(str3 != null ? str3 : "[]");
        Double d27 = (Double) (map != null ? map.get("rotation") : null);
        this.f135487t = d27 != null ? d27.doubleValue() : 0.0d;
        Double d28 = (Double) (map != null ? map.get("overlooking") : null);
        this.f135488u = d28 != null ? d28.doubleValue() : 0.0d;
        Boolean bool2 = (Boolean) (map != null ? map.get("enableZoom") : null);
        this.f135489v = bool2 != null ? bool2.booleanValue() : true;
        Boolean bool3 = (Boolean) (map != null ? map.get("enableScroll") : null);
        this.f135490w = bool3 != null ? bool3.booleanValue() : true;
        Boolean bool4 = (Boolean) (map != null ? map.get("enableRotation") : null);
        this.f135491x = bool4 != null ? bool4.booleanValue() : false;
        Boolean bool5 = (Boolean) (map != null ? map.get("enableTraffic") : null);
        this.f135492y = bool5 != null ? bool5.booleanValue() : false;
        Boolean bool6 = (Boolean) (map != null ? map.get("enablePOI") : null);
        this.f135493z = bool6 != null ? bool6.booleanValue() : true;
        Boolean bool7 = (Boolean) (map != null ? map.get("enableBuilding") : null);
        this.A = bool7 != null ? bool7.booleanValue() : true;
        Boolean bool8 = (Boolean) (map != null ? map.get("showScale") : null);
        this.B = bool8 != null ? bool8.booleanValue() : false;
        Boolean bool9 = (Boolean) (map != null ? map.get("showCompass") : null);
        this.C = bool9 != null ? bool9.booleanValue() : false;
        if (this.f135485r.equals("standard")) {
            if (map2 != null) {
                map2.setMapType(1000);
            }
        } else if (this.f135485r.equals("satellite")) {
            if (map2 != null) {
                map2.setMapType(1011);
            }
        } else if (this.f135485r.equals("dark") && map2 != null) {
            map2.setMapType(1008);
        }
        if (map2 != null) {
            map2.setTrafficEnabled(this.f135492y);
        }
        a(this.f135484q);
        b(this.f135486s);
        MapView mapView4 = this.f135477g;
        if (mapView4 != null && (uiSettings5 = mapView4.getUiSettings()) != null) {
            uiSettings5.setScrollGesturesEnabled(this.f135490w);
        }
        MapView mapView5 = this.f135477g;
        if (mapView5 != null && (uiSettings4 = mapView5.getUiSettings()) != null) {
            uiSettings4.setZoomGesturesEnabled(this.f135489v);
        }
        MapView mapView6 = this.f135477g;
        if (mapView6 != null && (uiSettings3 = mapView6.getUiSettings()) != null) {
            uiSettings3.setCompassEnabled(this.C);
        }
        MapView mapView7 = this.f135477g;
        if (mapView7 != null && (uiSettings2 = mapView7.getUiSettings()) != null) {
            uiSettings2.setRotateGesturesEnabled(this.f135491x);
        }
        MapView mapView8 = this.f135477g;
        if (mapView8 != null && (uiSettings = mapView8.getUiSettings()) != null) {
            uiSettings.setScaleControlsEnabled(this.B);
        }
        if (map2 != null) {
            map2.setPoisEnabled(this.f135493z);
        }
        if (map2 != null) {
            map2.showBuilding(this.A);
        }
        if (map2 != null) {
            map2.setMinZoomLevel((int) this.f135482o);
        }
        if (map2 != null) {
            map2.setMaxZoomLevel((int) this.f135483p);
        }
        if (this.f135478h) {
            e eVar = this.E;
            if (eVar != null) {
                ((p) eVar).h(qVar, true);
            }
            h03.f.f257246a.a(rVar);
        }
        if (map2 != null) {
            map2.moveCamera(CameraUpdateFactory.newCameraPosition(new CameraPosition(new LatLng(this.f135480m, this.f135479i), (float) this.f135481n, (float) this.f135488u, (float) this.f135487t)));
        }
        if (map2 != null) {
            map2.setOnMapLoadedListener(h.f257251a);
        }
        if (map2 != null) {
            map2.setErrorListener(new i(this));
        }
        if (map2 != null) {
            map2.setOnMapCameraChangeListener(new h03.j(this));
        }
        if (map2 != null) {
            map2.setOnMapClickListener(new k(this));
        }
        if (map2 != null) {
            map2.setOnMapPoiClickListener(new l(this));
        }
        if (map2 != null) {
            map2.setOnPolylineClickListener(new m(this));
        }
        if (map2 != null) {
            map2.setOnMarkerClickListener(new n(this));
        }
    }

    public final void a(lf0.e eVar) {
        int length = eVar.length();
        for (int i16 = 0; i16 < length; i16++) {
            lf0.g jSONObject = eVar.getJSONObject(i16);
            Context context = this.f135474d;
            kotlin.jvm.internal.o.d(context);
            b bVar = new b(context);
            MapView mapView = this.f135477g;
            kotlin.jvm.internal.o.d(mapView);
            TencentMap map = mapView.getMap();
            kotlin.jvm.internal.o.d(map);
            m2.j("MicroMsg.LiteAppMapMarkerPoint", "attachMarker", null);
            double dOptDouble = jSONObject.optDouble("longitude", 0.0d);
            double dOptDouble2 = jSONObject.optDouble("latitude", 0.0d);
            int iOptInt = jSONObject.optInt(d4.COL_ID, 0);
            String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.anchor(0.5f, 0.5f);
            markerOptions.position(new LatLng(dOptDouble2, dOptDouble));
            markerOptions.markerView(bVar.f257240e);
            markerOptions.zIndex(Integer.MAX_VALUE);
            markerOptions.flat(false);
            markerOptions.tag(bVar.f257237b);
            markerOptions.title(strOptString);
            bVar.f257238c = iOptInt;
            bVar.f257237b = "MarkerPoint" + iOptInt;
            bVar.f257239d = map.addMarker(markerOptions);
            this.H.put(Integer.valueOf(bVar.f257238c), bVar);
            MethodChannel methodChannel = this.f135475e;
            if (methodChannel != null) {
                methodChannel.invokeMethod("update", null);
            }
        }
    }

    public final void b(lf0.e eVar) {
        int i16;
        String str;
        int i17;
        double d16;
        z1 z1Var;
        int i18;
        ArrayList arrayList;
        LiteAppMapView liteAppMapView = this;
        int length = eVar.length();
        int i19 = 0;
        int i26 = 0;
        while (i26 < length) {
            lf0.g jSONObject = eVar.getJSONObject(i26);
            Context context = liteAppMapView.f135474d;
            kotlin.jvm.internal.o.d(context);
            c cVar = new c(context);
            MapView mapView = liteAppMapView.f135477g;
            kotlin.jvm.internal.o.d(mapView);
            TencentMap map = mapView.getMap();
            kotlin.jvm.internal.o.d(map);
            m2.j("MicroMsg.LiteAppMapPolyline", "attachPolyline", null);
            lf0.e jSONArray = jSONObject.getJSONArray("points");
            int iOptInt = jSONObject.optInt(d4.COL_ID, i19);
            int iOptInt2 = jSONObject.optInt("style", -1);
            double dOptDouble = a3.f181960a.getResources().getDisplayMetrics().density * jSONObject.optDouble("arrowGap", 0.0d);
            int color = Color.parseColor(jSONObject.optString("color", "#000000"));
            lf0.e eVarF = jSONObject.f("colorList");
            ArrayList arrayList2 = new ArrayList();
            if (eVarF == null || eVarF.length() <= 0) {
                i16 = length;
            } else {
                i16 = length;
                int i27 = 0;
                for (int length2 = eVarF.length(); i27 < length2; length2 = length2) {
                    arrayList2.add(Integer.valueOf(Color.parseColor(eVarF.getString(i27))));
                    i27++;
                }
            }
            boolean zOptBoolean = jSONObject.optBoolean("enableGradient", false);
            String strOptString = jSONObject.optString("buildingId", "");
            String strOptString2 = jSONObject.optString("floorName", "");
            int i28 = i26;
            double dOptDouble2 = a3.f181960a.getResources().getDisplayMetrics().density * jSONObject.optDouble("width", 1.0d);
            int color2 = Color.parseColor(jSONObject.optString("borderColorStr", "#00000000"));
            double dOptDouble3 = jSONObject.optDouble("borderWidth", 1.0d) * a3.f181960a.getResources().getDisplayMetrics().density;
            boolean zOptBoolean2 = jSONObject.optBoolean("dotLine", false);
            jSONObject.optBoolean("arrowLine", false);
            jSONObject.optString("arrowIconPath", "");
            String strOptString3 = jSONObject.optString(oa.b.LEVEL, "aboveroads");
            int i29 = OverlayLevel.OverlayLevelAboveRoads;
            if (strOptString3.equals("aboveroads")) {
                i29 = OverlayLevel.OverlayLevelAboveRoads;
            } else if (strOptString3.equals("abovebuildings")) {
                i29 = OverlayLevel.OverlayLevelAboveBuildings;
            } else if (strOptString3.equals("abovelabels")) {
                i29 = OverlayLevel.OverlayLevelAboveLabels;
            }
            int i36 = i29;
            lf0.g gVarB = jSONObject.b("textStyle");
            if (gVarB != null) {
                i17 = i36;
                z1Var = new z1();
                str = strOptString;
                String strOptString4 = gVarB.optString("textColor", "#000000");
                d16 = dOptDouble3;
                String strOptString5 = gVarB.optString("strokeColor", "#FFFFFF");
                int iOptInt3 = gVarB.optInt("fontSize", 14);
                z1Var.f342369a = Color.parseColor(strOptString4);
                z1Var.f342370b = Color.parseColor(strOptString5);
                z1Var.f342371c = iOptInt3;
            } else {
                str = strOptString;
                i17 = i36;
                d16 = dOptDouble3;
                z1Var = null;
            }
            lf0.e eVarF2 = jSONObject.f("segmentTexts");
            if (eVarF2 != null) {
                arrayList = new ArrayList();
                int i37 = 0;
                for (int length3 = eVarF2.length(); i37 < length3; length3 = length3) {
                    lf0.g jSONObject2 = eVarF2.getJSONObject(i37);
                    y1 y1Var = new y1();
                    y1Var.f342365a = jSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "");
                    y1Var.f342366b = jSONObject2.optInt(SpellCheckPlugin.START_INDEX_KEY, 0);
                    y1Var.f342367c = jSONObject2.optInt(SpellCheckPlugin.END_INDEX_KEY, 0);
                    arrayList.add(y1Var);
                    i37++;
                    eVarF2 = eVarF2;
                }
                i18 = 0;
            } else {
                i18 = 0;
                arrayList = null;
            }
            ArrayList arrayList3 = new ArrayList();
            int length4 = jSONArray.length();
            int i38 = i18;
            while (i38 < length4) {
                lf0.g jSONObject3 = jSONArray.getJSONObject(i38);
                arrayList3.add(new LatLng(jSONObject3.optDouble("latitude", 0.0d), jSONObject3.optDouble("longitude", 0.0d)));
                i38++;
                z1Var = z1Var;
                arrayList = arrayList;
                length4 = length4;
                dOptDouble2 = dOptDouble2;
            }
            z1 z1Var2 = z1Var;
            ArrayList arrayList4 = arrayList;
            double d17 = dOptDouble2;
            PolylineOptions polylineOptions = new PolylineOptions();
            polylineOptions.addAll(arrayList3);
            if (!arrayList2.isEmpty()) {
                int size = arrayList2.size();
                int[] iArr = new int[size];
                int[] iArr2 = new int[size];
                int size2 = arrayList2.size();
                for (int i39 = 0; i39 < size2; i39++) {
                    Object obj = arrayList2.get(i39);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    iArr[i39] = ((Number) obj).intValue();
                    iArr2[i39] = i39;
                }
                polylineOptions.colors(iArr, iArr2);
            } else if (iOptInt2 != -1) {
                polylineOptions.color(iOptInt2);
            } else {
                polylineOptions.color(color);
            }
            polylineOptions.setEnableGradient(zOptBoolean);
            polylineOptions.width((float) d17);
            polylineOptions.setDottedLine(zOptBoolean2);
            polylineOptions.edgeColor(color2);
            polylineOptions.edgeWidth((float) d16);
            polylineOptions.zIndex(1.0f);
            if (!x8.K0(str) && !x8.K0(strOptString2)) {
                polylineOptions.indoorInfo(new IndoorInfo(str, strOptString2));
            }
            polylineOptions.arrowGap((float) dOptDouble);
            polylineOptions.level(i17);
            polylineOptions.lineCap(true);
            polylineOptions.setTextStyle(z1Var2);
            polylineOptions.setSegmentTexts(arrayList4);
            cVar.f257242b = iOptInt;
            cVar.f257243c = map.addPolyline(polylineOptions);
            this.I.put(Integer.valueOf(cVar.f257242b), cVar);
            MethodChannel methodChannel = this.f135475e;
            if (methodChannel != null) {
                methodChannel.invokeMethod("update", null);
            }
            i26 = i28 + 1;
            liteAppMapView = this;
            length = i16;
            i19 = 0;
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
        this.f135477g = null;
        this.f135476f = null;
        a aVar = this.F;
        if (aVar != null) {
            m2.j("MicroMsg.LiteAppMapLocationPoint", "detachPoint", null);
            Marker marker = aVar.f257227b;
            if (marker != null) {
                marker.remove();
            }
            aVar.f257227b = null;
        }
        this.F = null;
        e eVar = this.E;
        if (eVar != null) {
            ((p) eVar).k(this.f135473J);
        }
        this.E = null;
        h03.f.f257246a.b(this.K);
        HashMap map = this.H;
        Collection<b> collectionValues = map.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (b bVar : collectionValues) {
            bVar.getClass();
            m2.j("MicroMsg.LiteAppMapMarkerPoint", "detachMarker", null);
            Marker marker2 = bVar.f257239d;
            if (marker2 != null) {
                marker2.remove();
            }
            bVar.f257239d = null;
        }
        map.clear();
        HashMap map2 = this.I;
        Collection<c> collectionValues2 = map2.values();
        kotlin.jvm.internal.o.f(collectionValues2, "<get-values>(...)");
        for (c cVar : collectionValues2) {
            cVar.getClass();
            m2.j("MicroMsg.LiteAppMapPolyline", "detachPolyline", null);
            Polyline polyline = cVar.f257243c;
            if (polyline != null) {
                polyline.remove();
            }
            cVar.f257243c = null;
        }
        map2.clear();
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        return this.f135477g;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:437:0x00e7  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r17, io.flutter.plugin.common.MethodChannel.Result r18) {
        /*
            Method dump skipped, instructions count: 1706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.map.LiteAppMapView.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public boolean onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        if (grantResults.length == 0) {
            m2.j("MicroMsg.LiteAppMapView", "onRequestPermissionsResult grantResults length 0. requestCode: " + i16, null);
            return true;
        }
        m2.j("MicroMsg.LiteAppMapView", "onRequestPermissionsResult requestCode: " + i16 + ", grantResults: " + grantResults[0], null);
        if (i16 == 156) {
            int i17 = grantResults[0];
        }
        return true;
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, androidx.lifecycle.m event) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("MicroMsg.LiteAppMapView", "onStateChanged source: " + source + ", event: " + event.name(), null);
        int i16 = h03.g.f257250a[event.ordinal()];
        r rVar = this.K;
        q qVar = this.f135473J;
        switch (i16) {
            case 1:
                MapView mapView = this.f135477g;
                if (mapView != null) {
                    mapView.onCreate(null);
                    break;
                }
                break;
            case 2:
                MapView mapView2 = this.f135477g;
                if (mapView2 != null) {
                    mapView2.onResume();
                }
                if (this.f135478h) {
                    e eVar = this.E;
                    if (eVar != null) {
                        ((p) eVar).h(qVar, true);
                    }
                    h03.f.f257246a.a(rVar);
                }
                this.G = false;
                break;
            case 3:
                MapView mapView3 = this.f135477g;
                if (mapView3 != null) {
                    mapView3.onPause();
                }
                e eVar2 = this.E;
                if (eVar2 != null) {
                    ((p) eVar2).k(qVar);
                }
                h03.f.f257246a.b(rVar);
                this.G = true;
                break;
            case 4:
                MapView mapView4 = this.f135477g;
                if (mapView4 != null) {
                    mapView4.onDestroy();
                    break;
                }
                break;
            case 5:
                MapView mapView5 = this.f135477g;
                if (mapView5 != null) {
                    mapView5.onStart();
                    break;
                }
                break;
            case 6:
                MapView mapView6 = this.f135477g;
                if (mapView6 != null) {
                    mapView6.onStop();
                    break;
                }
                break;
        }
    }
}
