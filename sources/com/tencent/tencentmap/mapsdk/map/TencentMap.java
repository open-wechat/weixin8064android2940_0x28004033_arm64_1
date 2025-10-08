package com.tencent.tencentmap.mapsdk.map;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.map.sdk.comps.vis.VisualLayerOptions;
import com.tencent.mapsdk.raster.model.CameraPosition;
import com.tencent.mapsdk.raster.model.Circle;
import com.tencent.mapsdk.raster.model.CircleOptions;
import com.tencent.mapsdk.raster.model.CustomLayer;
import com.tencent.mapsdk.raster.model.CustomLayerOptions;
import com.tencent.mapsdk.raster.model.IndoorBuilding;
import com.tencent.mapsdk.raster.model.Language;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.MapPoi;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mapsdk.raster.model.MarkerOptions;
import com.tencent.mapsdk.raster.model.Polygon;
import com.tencent.mapsdk.raster.model.PolygonOptions;
import com.tencent.mapsdk.raster.model.Polyline;
import com.tencent.mapsdk.raster.model.PolylineOptions;
import com.tencent.mapsdk.raster.model.TileOverlay;
import com.tencent.mapsdk.raster.model.TileOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.Arc;
import com.tencent.tencentmap.mapsdk.maps.model.ArcOptions;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.TencentMapGestureListener;

/* loaded from: classes11.dex */
public interface TencentMap extends MapController {

    @Deprecated
    public static final int MAP_STYLE_ID_NIGHT = 8;
    public static final int MAP_STYLE_ID_NORMAL = 0;
    public static final int MAP_TYPE_DARK = 1008;
    public static final int MAP_TYPE_NORMAL = 1000;
    public static final int MAP_TYPE_SATELLITE = 1011;

    public interface InfoWindowAdapter {
        View getInfoWindow(Marker marker);

        void onInfoWindowDettached(Marker marker, View view);
    }

    public interface OnErrorListener {
        void collectErrorInfo(String str);
    }

    public interface OnIndoorStateChangeListener {
        boolean onIndoorBuildingDeactivated();

        boolean onIndoorBuildingFocused();

        boolean onIndoorLevelActivated(IndoorBuilding indoorBuilding);
    }

    public interface OnInfoWindowClickListener {
        void onInfoWindowClick(Marker marker);
    }

    public interface OnMapCameraChangeListener {
        void onCameraChange(CameraPosition cameraPosition);

        void onCameraChangeFinish(CameraPosition cameraPosition);
    }

    public interface OnMapClickListener {
        void onMapClick(LatLng latLng);
    }

    public interface OnMapLoadedListener {
        void onMapLoaded();
    }

    public interface OnMapLongClickListener {
        void onMapLongClick(LatLng latLng);
    }

    public interface OnMapPoiClickListener {
        void onClicked(MapPoi mapPoi);
    }

    public interface OnMarkerClickListener {
        boolean onMarkerClick(Marker marker);
    }

    public interface OnMarkerDraggedListener {
        void onMarkerDrag(Marker marker);

        void onMarkerDragEnd(Marker marker);

        void onMarkerDragStart(Marker marker);
    }

    public interface OnScreenShotListener {
        void onMapScreenShot(Bitmap bitmap);
    }

    public interface TencentMapGestureListener {
        boolean onDoubleTap(float f16, float f17);

        boolean onDown(float f16, float f17);

        boolean onFling(float f16, float f17);

        boolean onLongPress(float f16, float f17);

        void onMapStable();

        boolean onScroll(float f16, float f17);

        boolean onSingleTap(float f16, float f17);

        boolean onTwoFingerMoveAgainst(TencentMapGestureListener.TwoFingerMoveAgainstStatus twoFingerMoveAgainstStatus, com.tencent.tencentmap.mapsdk.maps.model.CameraPosition cameraPosition);

        boolean onUp(float f16, float f17);
    }

    Arc addArc(ArcOptions arcOptions);

    Circle addCircle(CircleOptions circleOptions);

    CustomLayer addCustomLayer(CustomLayerOptions customLayerOptions);

    GroundOverlay addGroundOverlay(GroundOverlayOptions groundOverlayOptions);

    void addInfoWindowAdapter(InfoWindowAdapter infoWindowAdapter);

    Marker addMarker(MarkerOptions markerOptions);

    void addOnInfoWindowClickListener(OnInfoWindowClickListener onInfoWindowClickListener);

    void addOnMapCameraChangeListener(OnMapCameraChangeListener onMapCameraChangeListener);

    void addOnMapClickListener(OnMapClickListener onMapClickListener);

    void addOnMapLoadedListener(OnMapLoadedListener onMapLoadedListener);

    void addOnMapLongClickListener(OnMapLongClickListener onMapLongClickListener);

    void addOnMarkerClickListener(OnMarkerClickListener onMarkerClickListener);

    void addOnMarkerDraggedListener(OnMarkerDraggedListener onMarkerDraggedListener);

    Polygon addPolygon(PolygonOptions polygonOptions);

    Polyline addPolyline(PolylineOptions polylineOptions);

    TileOverlay addTileOverlay(TileOverlayOptions tileOverlayOptions);

    VisualLayer addVisualLayer(VisualLayerOptions visualLayerOptions);

    void animateCamera(CameraUpdate cameraUpdate);

    void animateCamera(CameraUpdate cameraUpdate, long j16, CancelableCallback cancelableCallback);

    void clearAllOverlays();

    boolean clearCache();

    void enableAutoMaxOverlooking(boolean z16);

    void enableMultipleInfowindow(boolean z16);

    String executeMapVisualLayerCommand(VisualLayer visualLayer, String str);

    String getActivedIndoorBuilding(LatLng latLng);

    String[] getActivedIndoorFloorNames();

    CameraPosition getCameraPosition();

    String getDebugError();

    int getIndoorFloorId();

    LatLng getMapCenter();

    int getMapType();

    int getMaxZoomLevel();

    int getMinZoomLevel();

    Projection getProjection();

    void getScreenShot(OnScreenShotListener onScreenShotListener);

    void getScreenShot(OnScreenShotListener onScreenShotListener, Rect rect);

    String getVersion();

    int getZoomLevel();

    boolean isAppKeyAvailable();

    boolean isHandDrawMapEnable();

    boolean isSatelliteEnabled();

    boolean isTrafficEnabled();

    void moveCamera(CameraUpdate cameraUpdate);

    void remmoveOnInfoWindowClickListener(OnInfoWindowClickListener onInfoWindowClickListener);

    void removeInfoWindowAdapter(InfoWindowAdapter infoWindowAdapter);

    void removeOnMapCameraChangeListener(OnMapCameraChangeListener onMapCameraChangeListener);

    void removeOnMapClickListener(OnMapClickListener onMapClickListener);

    void removeOnMapLoadedListener(OnMapLoadedListener onMapLoadedListener);

    void removeOnMapLongClickListener(OnMapLongClickListener onMapLongClickListener);

    void removeOnMarkerClickListener(OnMarkerClickListener onMarkerClickListener);

    void removeOnMarkerDraggedListener(OnMarkerDraggedListener onMarkerDraggedListener);

    void removeTencentMapGestureListener(TencentMapGestureListener tencentMapGestureListener);

    void scrollBy(float f16, float f17);

    void scrollBy(float f16, float f17, long j16, CancelableCallback cancelableCallback);

    void set3DEnable(boolean z16);

    void setBuilding3dEffectEnable(boolean z16);

    void setErrorListener(OnErrorListener onErrorListener);

    void setForeignLanguage(Language language);

    void setHandDrawMapEnable(boolean z16);

    void setIndoorEnabled(boolean z16);

    void setIndoorFloor(int i16);

    void setIndoorFloor(String str, String str2);

    void setIndoorMaskColor(int i16);

    void setInfoWindowAdapter(InfoWindowAdapter infoWindowAdapter);

    void setMapAnchor(float f16, float f17);

    void setMapBoundary(LatLngBounds latLngBounds);

    void setMapStyle(int i16);

    void setMapType(int i16);

    void setMaxZoomLevel(int i16);

    void setMinZoomLevel(int i16);

    void setOnIndoorStateChangeListener(OnIndoorStateChangeListener onIndoorStateChangeListener);

    void setOnInfoWindowClickListener(OnInfoWindowClickListener onInfoWindowClickListener);

    void setOnMapCameraChangeListener(OnMapCameraChangeListener onMapCameraChangeListener);

    void setOnMapClickListener(OnMapClickListener onMapClickListener);

    void setOnMapLoadedListener(OnMapLoadedListener onMapLoadedListener);

    void setOnMapLongClickListener(OnMapLongClickListener onMapLongClickListener);

    void setOnMapPoiClickListener(OnMapPoiClickListener onMapPoiClickListener);

    void setOnMarkerClickListener(OnMarkerClickListener onMarkerClickListener);

    void setOnMarkerCollisionStatusListener(TencentMap.OnMarkerCollisionStatusListener onMarkerCollisionStatusListener);

    void setOnMarkerDraggedListener(OnMarkerDraggedListener onMarkerDraggedListener);

    void setOnPolylineClickListener(TencentMap.OnPolylineClickListener onPolylineClickListener);

    void setOnScaleViewChangedListener(TencentMap.OnScaleViewChangedListener onScaleViewChangedListener);

    void setPoisEnabled(boolean z16);

    void setSatelliteEnabled(boolean z16);

    void setTencentMapGestureListener(TencentMapGestureListener tencentMapGestureListener);

    void setTrafficEnabled(boolean z16);

    void showBuilding(boolean z16);

    void stopAnimation();

    void zoomIn();

    void zoomInFixing(int i16, int i17);

    void zoomOut();

    void zoomOutFixing(int i16, int i17);

    @Override // com.tencent.tencentmap.mapsdk.map.MapController
    void zoomToSpan(double d16, double d17);

    @Override // com.tencent.tencentmap.mapsdk.map.MapController
    void zoomToSpan(LatLng latLng, LatLng latLng2);
}
