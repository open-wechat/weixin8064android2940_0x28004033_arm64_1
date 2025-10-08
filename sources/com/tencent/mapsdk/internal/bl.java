package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.tencent.map.lib.models.IndoorCellInfo;
import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.map.sdk.comps.vis.VisualLayerOptions;
import com.tencent.tencentmap.mapsdk.maps.CameraUpdate;
import com.tencent.tencentmap.mapsdk.maps.CustomRender;
import com.tencent.tencentmap.mapsdk.maps.LocationSource;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapComponent;
import com.tencent.tencentmap.mapsdk.maps.model.AoiLayer;
import com.tencent.tencentmap.mapsdk.maps.model.AoiLayerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.Arc;
import com.tencent.tencentmap.mapsdk.maps.model.ArcOptions;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.Circle;
import com.tencent.tencentmap.mapsdk.maps.model.CircleOptions;
import com.tencent.tencentmap.mapsdk.maps.model.CustomLayer;
import com.tencent.tencentmap.mapsdk.maps.model.CustomLayerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.IOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.Language;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.MapFontSize;
import com.tencent.tencentmap.mapsdk.maps.model.Marker;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.MyLocationConfig;
import com.tencent.tencentmap.mapsdk.maps.model.MyLocationStyle;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaTileProvider;
import com.tencent.tencentmap.mapsdk.maps.model.Polygon;
import com.tencent.tencentmap.mapsdk.maps.model.PolygonOptions;
import com.tencent.tencentmap.mapsdk.maps.model.Polyline;
import com.tencent.tencentmap.mapsdk.maps.model.PolylineOptions;
import com.tencent.tencentmap.mapsdk.maps.model.RestrictBoundsFitMode;
import com.tencent.tencentmap.mapsdk.maps.model.TencentMapGestureListener;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.VectorHeatOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.VectorHeatOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.VectorOverlayProvider;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class bl implements bt, TencentMap {
    public void a(Bundle bundle) {
    }

    public abstract void a(boolean z16);

    public abstract boolean a();

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public AoiLayer addAoiLayer(String str, AoiLayerOptions aoiLayerOptions, AoiLayer.OnAoiLayerLoadListener onAoiLayerLoadListener) {
        lb.a(la.f31696aa, "addAoiLayer", (Object) (str + "#" + aoiLayerOptions + "#" + onAoiLayerLoadListener), h());
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public Arc addArc(ArcOptions arcOptions) {
        lb.a(la.f31696aa, "addArc", arcOptions, h());
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public Circle addCircle(CircleOptions circleOptions) {
        lb.a(la.f31696aa, "addCircle", circleOptions, h());
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public CustomLayer addCustomLayer(CustomLayerOptions customLayerOptions) {
        lb.a(la.f31696aa, "addCustomLayer", customLayerOptions, h());
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public GroundOverlay addGroundOverlay(GroundOverlayOptions groundOverlayOptions) {
        lb.a(la.f31696aa, "addGroundOverlay", groundOverlayOptions, h());
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public Marker addMarker(MarkerOptions markerOptions) {
        lb.a(la.f31696aa, "addMarker", markerOptions, h());
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void addOnMapLoadedCallback(TencentMap.OnMapLoadedCallback onMapLoadedCallback) {
        lb.a(la.f31696aa, "addOnMapLoadedCallback", onMapLoadedCallback, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public Polygon addPolygon(PolygonOptions polygonOptions) {
        lb.a(la.f31696aa, "addPolygon", polygonOptions, h());
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public Polyline addPolyline(PolylineOptions polylineOptions) {
        lb.a(la.f31696aa, "addPolyline", polylineOptions, h());
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void addTencentMapGestureListener(TencentMapGestureListener tencentMapGestureListener) {
        lb.a(la.f31696aa, "addTencentMapGestureListener", tencentMapGestureListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public TileOverlay addTileOverlay(TileOverlayOptions tileOverlayOptions) {
        lb.a(la.f31696aa, "addTileOverlay", tileOverlayOptions, h());
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public VectorHeatOverlay addVectorHeatOverlay(VectorHeatOverlayOptions vectorHeatOverlayOptions) {
        lb.a(la.f31696aa, "addVectorHeatOverlay", vectorHeatOverlayOptions, h());
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public <L extends VectorOverlay> L addVectorOverlay(VectorOverlayProvider vectorOverlayProvider) {
        lb.a(la.f31696aa, "addVectorOverlay", vectorOverlayProvider, h());
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public VisualLayer addVisualLayer(VisualLayerOptions visualLayerOptions) {
        lb.a(la.f31696aa, "addVisualLayer", visualLayerOptions, h());
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void animateCamera(CameraUpdate cameraUpdate) {
        lb.a(la.f31696aa, "animateCamera", cameraUpdate, h());
    }

    public abstract void b();

    @Override // com.tencent.mapsdk.internal.bt
    public final void b(Bundle bundle) {
        lb.a(la.Q, h());
        a(bundle);
        lb.c(la.Q, h());
    }

    public abstract void c();

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public CameraPosition calculateZoomToSpanLevel(List<IOverlay> list, List<LatLng> list2, int i16, int i17, int i18, int i19) {
        lb.a(la.f31696aa, "calculateZoomToSpanLevel", (Object) (list + "#" + list2 + "#" + i16 + "#" + i17 + "#" + i18 + "#" + i19), h());
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void clear() {
        lb.a(la.f31696aa, "clear", Integer.valueOf(lb.e(la.f31696aa, "clear", h())), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void clearAllOverlays() {
        lb.a(la.f31696aa, "clearAllOverlays", Integer.valueOf(lb.e(la.f31696aa, "clearAllOverlays", h())), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void clearCache() {
        lb.a(la.f31696aa, "clearCache", Integer.valueOf(lb.e(la.f31696aa, "clearCache", h())), h());
    }

    public abstract void d();

    public abstract void e();

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void enableAutoMaxSkew(boolean z16) {
        lb.a(la.f31696aa, "enableAutoMaxSkew", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void enableMultipleInfowindow(boolean z16) {
        lb.a(la.f31696aa, "enableMultipleInfowindow", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public String executeVisualLayerCommand(VisualLayer visualLayer, String str) {
        lb.a(la.f31696aa, "executeVisualLayerCommand", (Object) (visualLayer + "#" + str), h());
        return null;
    }

    public abstract void f();

    public void g() {
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public <T extends TencentMapComponent.Component> T getMapComponent(Class<T> cls) {
        return (T) getMapContext().getMapComponent(cls);
    }

    public abstract int h();

    @Override // com.tencent.mapsdk.internal.bt
    public final void i() {
        lb.a(la.R, h());
        b();
        lb.c(la.R, h());
    }

    @Override // com.tencent.mapsdk.internal.bt
    public final void j() {
        lb.a(la.S, h());
        c();
        lb.c(la.S, h());
    }

    @Override // com.tencent.mapsdk.internal.bt
    public final void k() {
        lb.a(la.U, h());
        d();
        lb.c(la.U, h());
    }

    @Override // com.tencent.mapsdk.internal.bt
    public final void l() {
        lb.a(la.T, h());
        lb.c(la.T, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void loadKMLFile(String str) {
        lb.a(la.f31696aa, "loadKMLFile", (Object) str, h());
    }

    @Override // com.tencent.mapsdk.internal.bt
    public final void m() {
        lb.a(la.V, h());
        f();
        lb.c(la.V, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void moveCamera(CameraUpdate cameraUpdate) {
        lb.a(la.f31696aa, "moveCamera", cameraUpdate, h());
    }

    @Override // com.tencent.mapsdk.internal.bt
    public final void n() {
        lb.a(la.W, h());
        g();
        lb.c(la.W, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void removeOnMapLoadedCallback(TencentMap.OnMapLoadedCallback onMapLoadedCallback) {
        lb.a(la.f31696aa, "removeOnMapLoadedCallback", onMapLoadedCallback, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void removeTencentMapGestureListener(TencentMapGestureListener tencentMapGestureListener) {
        lb.a(la.f31696aa, "removeTencentMapGestureListener", tencentMapGestureListener, h());
    }

    @Override // com.tencent.map.sdk.comps.indoor.IIndoor
    public void resetIndoorCellInfo() {
        lb.a(la.f31696aa, "resetIndoorParkSpaceColors", (Object) "", h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setBaseMapEnabled(boolean z16) {
        lb.a(la.f31696aa, "setBaseMapEnabled", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setBlockRouteEnabled(boolean z16) {
        lb.a(la.f31696aa, "setBlockRouteEnabled", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setBuilding3dEffectEnable(boolean z16) {
        lb.a(la.f31696aa, "setBuilding3dEffectEnable", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setBuildingBlackList(List<LatLngBounds> list) {
        lb.a(la.f31696aa, "setBuildingBlackList", list, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setBuildingEnable(boolean z16) {
        lb.a(la.f31696aa, "setBuildingEnable", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setCameraCenterProportion(float f16, float f17) {
        lb.a(la.f31696aa, "setCameraCenterProportion", (Object) (f16 + "#" + f17), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setCustomRender(CustomRender customRender) {
        lb.a(la.f31696aa, "setCustomRender", customRender, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setDrawPillarWith2DStyle(boolean z16) {
        lb.a(la.f31696aa, "setDrawPillarWith2DStyle", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setForeignLanguage(Language language) {
        lb.a(la.f31696aa, "setForeignLanguage", language, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setHandDrawMapEnable(boolean z16) {
        lb.a(la.f31696aa, "setHandDrawMapEnable", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.map.sdk.comps.indoor.IIndoor
    public void setIndoorCellInfo(List<IndoorCellInfo> list) {
        lb.a(la.f31696aa, "setIndoorParkSpaceColors", list, h());
    }

    @Override // com.tencent.map.sdk.comps.indoor.IIndoor
    public void setIndoorEnabled(boolean z16) {
        lb.a(la.f31696aa, "setIndoorEnabled", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.map.sdk.comps.indoor.IIndoor
    public void setIndoorFloor(int i16) {
        lb.a(la.f31696aa, "setIndoorFloor", Integer.valueOf(i16), h());
    }

    @Override // com.tencent.map.sdk.comps.indoor.IIndoor
    public void setIndoorMaskColor(int i16) {
        lb.a(la.f31696aa, "setIndoorMaskColor", Integer.valueOf(i16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setInfoWindowAdapter(TencentMap.InfoWindowAdapter infoWindowAdapter) {
        lb.a(la.f31696aa, "setInfoWindowAdapter", infoWindowAdapter, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setLanguage(Language language) {
        lb.a(la.f31696aa, "setLanguage", language, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setLocationCompassHidden(boolean z16) {
        lb.a(la.f31696aa, "setLocationCompassEnabled", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setLocationNavigationGravityLineHidden(boolean z16) {
        lb.a(la.f31696aa, "setLocationNavigationGravityLineEnabled", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.map.sdk.comps.mylocation.IMyLocation
    public void setLocationSource(LocationSource locationSource) {
        lb.a(la.f31696aa, "setLocationSource", locationSource, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMapCenterAndScale(float f16, float f17, float f18) {
        lb.a(la.f31696aa, "setMapCenterAndScale", (Object) (f16 + "#" + f17 + "#" + f18), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMapFontSize(MapFontSize mapFontSize) {
        lb.a(la.f31696aa, "setMapFontSize", mapFontSize, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMapFrameRate(float f16) {
        lb.a(la.f31696aa, "setMapFrameRate", Float.valueOf(f16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMapStyle(int i16) {
        lb.a(la.f31696aa, "setMapStyle", Integer.valueOf(i16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMapType(int i16) {
        lb.a(la.f31696aa, "setMapType", Integer.valueOf(i16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMaxZoomLevel(int i16) {
        lb.a(la.f31696aa, "setMaxZoomLevel", Integer.valueOf(i16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setMinZoomLevel(int i16) {
        lb.a(la.f31696aa, "setMinZoomLevel", Integer.valueOf(i16), h());
    }

    @Override // com.tencent.map.sdk.comps.mylocation.IMyLocation
    public void setMyLocationClickListener(TencentMap.OnMyLocationClickListener onMyLocationClickListener) {
        lb.a(la.f31696aa, "setMyLocationClickListener", onMyLocationClickListener, h());
    }

    @Override // com.tencent.map.sdk.comps.mylocation.IMyLocation
    public void setMyLocationConfig(MyLocationConfig myLocationConfig) {
        lb.a(la.f31696aa, "setMyLocationConfig", myLocationConfig != null ? myLocationConfig.toString() : Boolean.FALSE, h());
    }

    @Override // com.tencent.map.sdk.comps.mylocation.IMyLocation
    public void setMyLocationEnabled(boolean z16) {
        lb.a(la.f31696aa, "setMyLocationEnabled", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap, com.tencent.map.sdk.comps.mylocation.IMyLocation
    public void setMyLocationStyle(MyLocationStyle myLocationStyle) {
        lb.a(la.f31696aa, "setMyLocationStyle", myLocationStyle, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnCameraChangeListener(TencentMap.OnCameraChangeListener onCameraChangeListener) {
        lb.a(la.f31696aa, "setOnCameraChangeListener", onCameraChangeListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnCompassClickedListener(TencentMap.OnCompassClickedListener onCompassClickedListener) {
        lb.a(la.f31696aa, "setOnCompassClickedListener", onCompassClickedListener, h());
    }

    @Override // com.tencent.map.sdk.comps.indoor.IIndoor
    public void setOnIndoorStateChangeListener(TencentMap.OnIndoorStateChangeListener onIndoorStateChangeListener) {
        lb.a(la.f31696aa, "setOnIndoorStateChangeListener", onIndoorStateChangeListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnInfoWindowClickListener(TencentMap.OnInfoWindowClickListener onInfoWindowClickListener) {
        lb.a(la.f31696aa, "OnInfoWindowClickListener", onInfoWindowClickListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMapClickListener(TencentMap.OnMapClickListener onMapClickListener) {
        lb.a(la.f31696aa, "setOnMapClickListener", onMapClickListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMapFrameFinished(TencentMap.OnMapFrameFinishCallback onMapFrameFinishCallback) {
        lb.a(la.f31696aa, "setOnMapFrameFinished", onMapFrameFinishCallback, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMapLoadedCallback(TencentMap.OnMapLoadedCallback onMapLoadedCallback) {
        addOnMapLoadedCallback(onMapLoadedCallback);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMapLongClickListener(TencentMap.OnMapLongClickListener onMapLongClickListener) {
        lb.a(la.f31696aa, "setOnMapLongClickListener", onMapLongClickListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMapPoiClickListener(TencentMap.OnMapPoiClickListener onMapPoiClickListener) {
        lb.a(la.f31696aa, "setOnMapPoiClickListener", onMapPoiClickListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMarkerClickListener(TencentMap.OnMarkerClickListener onMarkerClickListener) {
        lb.a(la.f31696aa, "setOnMarkerClickListener", onMarkerClickListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMarkerCollisionStatusListener(TencentMap.OnMarkerCollisionStatusListener onMarkerCollisionStatusListener) {
        lb.a(la.f31696aa, "OnMarkerCollisionStatusListener", onMarkerCollisionStatusListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnMarkerDragListener(TencentMap.OnMarkerDragListener onMarkerDragListener) {
        lb.a(la.f31696aa, "OnMarkerDragListener", onMarkerDragListener, h());
    }

    @Override // com.tencent.map.sdk.comps.mylocation.IMyLocation
    public void setOnMyLocationChangeListener(TencentMap.OnMyLocationChangeListener onMyLocationChangeListener) {
        lb.a(la.f31696aa, "setOnMyLocationChangeListener", onMyLocationChangeListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnPolygonClickListener(TencentMap.OnPolygonClickListener onPolygonClickListener) {
        lb.a(la.f31696aa, "setOnPolygonClickListener", onPolygonClickListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnPolylineClickListener(TencentMap.OnPolylineClickListener onPolylineClickListener) {
        lb.a(la.f31696aa, "setOnPolylineClickListener", onPolylineClickListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnScaleViewChangedListener(TencentMap.OnScaleViewChangedListener onScaleViewChangedListener) {
        lb.a(la.f31696aa, "setOnScaleViewChangedListener", onScaleViewChangedListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnTapMapViewInfoWindowHidden(boolean z16) {
        lb.a(la.f31696aa, "setOnTapMapViewInfoWindowHidden", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnTrafficEventClickListener(TencentMap.OnTrafficEventClickListener onTrafficEventClickListener) {
        lb.a(la.f31696aa, "setOnTrafficEventClickListener", Boolean.valueOf(onTrafficEventClickListener != null), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOnVectorOverlayClickListener(TencentMap.OnVectorOverlayClickListener onVectorOverlayClickListener) {
        lb.a(la.f31696aa, "setOnVectorOverlayClickListener", onVectorOverlayClickListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOverSeaEnable(boolean z16) {
        lb.a(la.f31696aa, "enableOverSea", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setOverSeaTileProvider(OverSeaTileProvider overSeaTileProvider) {
        lb.a(la.f31696aa, "setOverSeaTileProvider", overSeaTileProvider, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setPadding(int i16, int i17, int i18, int i19) {
        lb.a(la.f31696aa, "setPadding", (Object) (i16 + "#" + i17 + "#" + i18 + "#" + i19), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setPointToCenter(int i16, int i17) {
        lb.a(la.f31696aa, "setPointToCenter", (Object) (i16 + "#" + i17), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setPoisEnabled(boolean z16) {
        lb.a(la.f31696aa, "setPoisEnabled", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setRestrictBounds(LatLngBounds latLngBounds, RestrictBoundsFitMode restrictBoundsFitMode) {
        String str;
        if (latLngBounds == null) {
            str = "null restrictBounds";
        } else {
            str = latLngBounds.toString() + "#" + restrictBoundsFitMode;
        }
        lb.a(la.f31696aa, "setRestrictBounds", (Object) str, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setSatelliteEnabled(boolean z16) {
        lb.a(la.f31696aa, "setSatelliteEnabled", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setSceneByTag(String str) {
        lb.a(la.f31696aa, "setSceneByTag", (Object) str, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setTencentMapGestureListener(TencentMapGestureListener tencentMapGestureListener) {
        lb.a(la.f31696aa, "setTencentMapGestureListener", tencentMapGestureListener, h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setTrafficEnabled(boolean z16) {
        lb.a(la.f31696aa, "setTrafficEnabled", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setTrafficMode(int i16, int i17) {
        lb.a(la.f31696aa, "setTrafficMode", (Object) (i16 + "#" + i17), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void showBuilding(boolean z16) {
        lb.a(la.f31696aa, "showBuilding", Boolean.valueOf(z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void snapshot(TencentMap.SnapshotReadyCallback snapshotReadyCallback, Bitmap.Config config, int i16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(snapshotReadyCallback != null);
        sb6.append("#");
        sb6.append(config);
        sb6.append("#");
        sb6.append(i16);
        lb.a(la.f31696aa, "snapshot", (Object) sb6.toString(), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void stopAnimation() {
        lb.a(la.f31696aa, "stopAnimation", Integer.valueOf(lb.e(la.f31696aa, "stopAnimation", h())), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void updateVectorOverlay(VectorOverlay vectorOverlay, VectorOverlayProvider vectorOverlayProvider) {
        lb.a(la.f31696aa, "updateVectorOverlay", (Object) (vectorOverlay + "#" + vectorOverlayProvider), h());
    }

    public void a(int i16) {
        lb.a(la.f31696aa, "setIndoorConfigType", Integer.valueOf(i16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void animateCamera(CameraUpdate cameraUpdate, TencentMap.CancelableCallback cancelableCallback) {
        lb.a(la.f31696aa, "animateCamera", (Object) (cameraUpdate + "#" + cancelableCallback), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setCameraCenterProportion(float f16, float f17, boolean z16) {
        lb.a(la.f31696aa, "setCameraCenterProportion", (Object) (f16 + "#" + f17 + "#" + z16), h());
    }

    @Override // com.tencent.map.sdk.comps.indoor.IIndoor
    public void setIndoorFloor(String str, String str2) {
        lb.a(la.f31696aa, "setIndoorFloor", (Object) (str + "#" + str2), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void setPadding(int i16, int i17, int i18, int i19, boolean z16) {
        lb.a(la.f31696aa, "setPadding", (Object) (i16 + "#" + i17 + "#" + i18 + "#" + i19 + "#" + z16), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void snapshot(TencentMap.SnapshotReadyCallback snapshotReadyCallback, Bitmap.Config config) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(snapshotReadyCallback != null);
        sb6.append("#");
        sb6.append(config);
        lb.a(la.f31696aa, "snapshot", (Object) sb6.toString(), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void animateCamera(CameraUpdate cameraUpdate, long j16, TencentMap.CancelableCallback cancelableCallback) {
        lb.a(la.f31696aa, "animateCamera", (Object) (cameraUpdate + "#" + j16 + "#" + cancelableCallback), h());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap
    public void snapshot(TencentMap.SnapshotReadyCallback snapshotReadyCallback) {
        lb.a(la.f31696aa, "snapshot", Boolean.valueOf(snapshotReadyCallback != null), h());
    }
}
