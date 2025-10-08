package com.tencent.map.lib;

import android.graphics.Rect;
import com.tencent.map.lib.callbacks.TileOverlayCallback;
import com.tencent.map.lib.models.AggregationOverlayInfo;
import com.tencent.map.lib.models.AnnocationText;
import com.tencent.map.lib.models.AnnocationTextResult;
import com.tencent.map.lib.models.ArcLineOverlayInfo;
import com.tencent.map.lib.models.CircleInfo;
import com.tencent.map.lib.models.CityTrafficInfo;
import com.tencent.map.lib.models.GLModelInfo;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.lib.models.GroundOverlayInfo;
import com.tencent.map.lib.models.HeatmapInfo;
import com.tencent.map.lib.models.IndoorCellInfo;
import com.tencent.map.lib.models.IntersectionOverlayInfo;
import com.tencent.map.lib.models.MarkerInfo;
import com.tencent.map.lib.models.MaskLayer;
import com.tencent.map.lib.models.PolygonInfo;
import com.tencent.map.lib.models.ScatterPlotInfo;
import com.tencent.map.lib.models.TrailOverlayInfo;
import com.tencent.mapsdk.shell.events.EngineWriteDataModel;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.PolylineOptions;
import com.tencent.tencentmap.mapsdk.maps.model.TrafficStyle;
import com.tencent.tencentmap.mapsdk.maps.model.VectorHeatAggregationUnit;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class JNIInterface implements JNIInterfaceCallback {
    private final JNIInterfaceCallback mCallback;

    public JNIInterface(JNIInterfaceCallback jNIInterfaceCallback) {
        this.mCallback = jNIInterfaceCallback;
    }

    public static native synchronized void nativeEndProfile();

    public static native synchronized void nativeStartProfile();

    public native int addLineText(long j16, GeoPoint[] geoPointArr, PolylineOptions.Text text);

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public Object callback(int i16, int i17, String str, byte[] bArr, Object obj) {
        JNIInterfaceCallback jNIInterfaceCallback = this.mCallback;
        if (jNIInterfaceCallback != null) {
            return jNIInterfaceCallback.callback(i16, i17, str, bArr, obj);
        }
        return null;
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public int callbackGetGLContext() {
        JNIInterfaceCallback jNIInterfaceCallback = this.mCallback;
        if (jNIInterfaceCallback != null) {
            return jNIInterfaceCallback.callbackGetGLContext();
        }
        return 0;
    }

    public native boolean checkMapLoadFinishedTask(long j16, int i16);

    public native int getIndoorOutlineZoom(long j16, String str);

    public native String getMapEngineRenderStatus(long j16);

    public native long nativeAddAggregationOverlay(long j16, AggregationOverlayInfo aggregationOverlayInfo);

    public native long nativeAddArcLineOverlay(long j16, ArcLineOverlayInfo arcLineOverlayInfo);

    public native int nativeAddCircle(long j16, CircleInfo circleInfo);

    public native long nativeAddGLModel(long j16, GLModelInfo gLModelInfo);

    public native long nativeAddGroundOverlay(long j16, GroundOverlayInfo groundOverlayInfo);

    public native long nativeAddHeatmapOverlay(long j16, HeatmapInfo heatmapInfo);

    public native long nativeAddIntersectionOverlay(long j16, IntersectionOverlayInfo intersectionOverlayInfo);

    public native int nativeAddMarker(long j16, String str, String str2, double d16, double d17, float f16, float f17, float f18, float f19, float f26, float f27, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, int i16, int i17);

    public native long nativeAddMarker2(long j16, MarkerInfo markerInfo);

    public native int nativeAddMaskLayer(long j16, MaskLayer maskLayer);

    public native int nativeAddPolygon(long j16, PolygonInfo polygonInfo);

    public native void nativeAddRouteNameSegments(long j16, byte[][] bArr, int i16, GeoPoint[] geoPointArr, int i17);

    public native long nativeAddScatterPlotOverlay(long j16, ScatterPlotInfo scatterPlotInfo);

    public native int nativeAddTileOverlay(long j16, TileOverlayCallback tileOverlayCallback, boolean z16, boolean z17, int i16);

    public native long nativeAddTrailOverlay(long j16, TrailOverlayInfo trailOverlayInfo);

    public native void nativeBringElementAbove(long j16, int i16, int i17);

    public native void nativeBringElementBelow(long j16, int i16, int i17);

    public native CameraPosition nativeCalcMapOverLook(long j16, double d16, double d17, double d18, double d19, double d26, double d27, double d28, double d29, float f16, float f17);

    public native void nativeCheckTrafficBlockCache(long j16, int i16, int i17, int i18, int i19, int i26);

    public native void nativeCheckTrafficBlockCacheForReplay(long j16, int i16, int i17, int i18, int i19, int i26);

    public native int nativeClearCache(long j16);

    public native void nativeClearDownloadURLCache(long j16);

    public native void nativeClearRouteNameSegments(long j16);

    public native AnnocationTextResult nativeCreateAnnotationText(long j16, AnnocationText annocationText);

    public native int nativeCreateOrUpdateLine(long j16, int i16, int[] iArr, int[] iArr2, GeoPoint[] geoPointArr, String str, float f16, int i17, boolean z16, boolean z17, boolean z18, boolean z19, int i18, boolean z26, int[] iArr3, int[] iArr4, float f17, int[] iArr5, float f18, int i19, boolean z27);

    public native void nativeDeleteCircle(long j16, int i16);

    public native void nativeDeleteIcons(long j16, int[] iArr, int i16);

    public native void nativeDeleteLine(long j16, long j17, boolean z16);

    public native void nativeDeletePolygon(long j16, int i16, int i17, int[] iArr);

    public native void nativeDestroyEngine(long j16);

    public native boolean nativeDrawFrame(long j16);

    public native void nativeEnableBaseMap(long j16, boolean z16);

    public native void nativeEnableBuilding(long j16, boolean z16);

    public native void nativeEnablePOI(long j16, boolean z16);

    public native int[] nativeFetchLackedTrafficBlocks(long j16);

    public native void nativeFromMapSight(long j16, double[] dArr);

    public native void nativeFromScreenLocation(long j16, byte[] bArr, float f16, float f17, double[] dArr);

    public native float[] nativeGLProjectMatrix();

    public native double[] nativeGLViewMatrix();

    public native float nativeGLViewScaleRatio();

    public native int[] nativeGLViewport();

    public native boolean nativeGenerateTextures(long j16);

    public native String nativeGetActiveIndoorBuildingGUID(long j16);

    public native VectorHeatAggregationUnit nativeGetAggregationUnit(long j16, long j17, LatLng latLng);

    public native boolean nativeGetAndResetDirty(long j16);

    public native String nativeGetBlockRouteInfo(long j16, int i16, int i17);

    public native void nativeGetCenterMapPoint(long j16, GeoPoint geoPoint);

    public native byte[] nativeGetCityName(long j16, GeoPoint geoPoint);

    public native String nativeGetCurIndoorName(long j16, GeoPoint geoPoint);

    public native int nativeGetCurrentMaterialVariant(long j16, long j17);

    public native String nativeGetDataEngineVersion(long j16);

    public native int nativeGetEngineId(long j16);

    public native String nativeGetEngineLogInfo(long j16);

    public native int nativeGetGLModelSkeletonAnimationCount(long j16, long j17);

    public native float[] nativeGetGLModelSkeletonAnimationDuration(long j16, long j17);

    public native String[] nativeGetGLModelSkeletonAnimationName(long j16, long j17);

    public native Rect nativeGetIndoorBound(long j16);

    public native int nativeGetIndoorCurrentFloorId(long j16);

    public native String[] nativeGetIndoorFloorNames(long j16);

    public native int nativeGetLanguage(long j16);

    public native String nativeGetMapEngineVersion(long j16);

    public native int nativeGetMapStyle(long j16);

    public native ArrayList nativeGetPoisInScreen(long j16);

    public native float nativeGetRotate(long j16);

    public native double nativeGetScale(long j16);

    public native int nativeGetScaleLevel(long j16);

    public native float nativeGetSkew(long j16);

    public native double nativeGetTargetScale(long j16, Rect rect, Rect rect2);

    public native boolean nativeGetTrafficCityInfo(long j16, String str, CityTrafficInfo cityTrafficInfo);

    public native String[] nativeGetVariantNames(long j16, long j17);

    public native boolean nativeHasStreetRoad(long j16, String str);

    public native void nativeHideCompass(long j16);

    public native void nativeHideIcons(long j16, int[] iArr, int i16);

    public native void nativeHideStreetRoad(long j16);

    public native void nativeHideTraffic(long j16);

    public native void nativeIndoorBuildingEnabled(long j16, boolean z16);

    public native long nativeInitEngine(String str, String str2, String str3, float f16, int i16, float f17, int[] iArr, boolean z16, int i17);

    public native int nativeIsCityHasTraffic(long j16, String str);

    @Deprecated
    public native boolean nativeIsMapDrawFinished(long j16);

    public native boolean nativeIsTileOverlayEnabled(long j16);

    public native void nativeLandMarkEnabled(long j16, boolean z16);

    public native void nativeLineClearPoint(long j16, long j17, GeoPoint geoPoint, int i16);

    public native void nativeLineInsertPoint(long j16, long j17, GeoPoint geoPoint, int i16);

    public native void nativeLoadBlockRouteCityList(long j16, int[] iArr, int[] iArr2, int i16);

    public native void nativeLockEngine(long j16);

    public native void nativeMapLoadKMLFile(long j16, String str);

    public native void nativeMapResumeRenderMsgQueue(long j16);

    public native void nativeMapSetSatelliteServerFullUrl(long j16, String str);

    public native float nativeMapSightGetOnScreenHeight(long j16);

    public native void nativeMoveBy(long j16, float f16, float f17, boolean z16);

    public native boolean nativeNeedDispaly(long j16);

    public native boolean nativeNeedRedraw(long j16);

    public native byte[] nativeOnTap(long j16, float f16, float f17);

    public native boolean nativeOnTapLine(long j16, float f16, float f17);

    public native int nativeQueryCityCodeList(long j16, Rect rect, int i16, int[] iArr, int i17);

    public native int nativeRefreshTrafficData(long j16, byte[] bArr, int i16, boolean z16, boolean z17);

    public native void nativeReloadTileOverlay(long j16, int i16);

    public native void nativeRemoveEngineOverlay(long j16);

    public native void nativeRemoveGLVisualizationOverlay(long j16, long j17);

    public native void nativeRemoveMaskLayer(long j16, int i16);

    public native void nativeRemoveTileOverlay(long j16, int i16);

    public native void nativeResetEnginePath(long j16, String str, String str2, String str3);

    public native void nativeResetIndoorCellInfo(long j16);

    public native void nativeResetMonoColor(long j16, long j17);

    public native void nativeScheduleClickOnNextRender(long j16, float f16, float f17);

    public native void nativeSetAmbientLight(long j16, float f16, float f17, float f18, float f19);

    public native void nativeSetBlockRouteVisible(long j16, boolean z16);

    public native void nativeSetBuilding3DEffect(long j16, boolean z16);

    public native void nativeSetBuildingBlackList(long j16, LatLngBounds[] latLngBoundsArr);

    public native void nativeSetBuildingToSpecificFloor(long j16, String str, String str2);

    public native void nativeSetCallback(long j16);

    public native void nativeSetCenter(long j16, GeoPoint geoPoint, boolean z16);

    public native void nativeSetCenterMapPointAndScaleLevel(long j16, GeoPoint geoPoint, int i16, boolean z16);

    public native void nativeSetCompassImage(long j16, String str);

    public native void nativeSetCompassPosition(long j16, int i16, int i17);

    public native void nativeSetCompassVisible(long j16, boolean z16);

    public native void nativeSetDrawCap(long j16, long j17, boolean z16);

    public native void nativeSetFlagOfZoomToSpanForLocation(long j16, float f16, float f17, float f18, float f19);

    public native void nativeSetIconsHidden(long j16, int[] iArr, int i16, boolean z16);

    public native void nativeSetIndoorActiveScreenArea(long j16, float f16, float f17, float f18, float f19);

    public native void nativeSetIndoorBuildingPickEnabled(long j16, boolean z16);

    public native void nativeSetIndoorBuildingStyle(long j16, int i16);

    public native void nativeSetIndoorCellInfo(long j16, IndoorCellInfo[] indoorCellInfoArr);

    public native void nativeSetIndoorConfigType(long j16, int i16);

    public native void nativeSetIndoorFloor(long j16, int i16);

    public native void nativeSetIndoorMaskColor(long j16, int i16);

    public native void nativeSetLanguage(long j16, int i16);

    public native void nativeSetLineArrowSpacing(long j16, int i16, float f16);

    public native void nativeSetLineDirectionArrowTextureName(long j16, long j17, String str);

    public native void nativeSetLineDrawArrow(long j16, long j17, boolean z16);

    public native void nativeSetLineFootPrintSpacing(long j16, int i16, float f16);

    public native void nativeSetLineSelected(long j16, long j17, boolean z16);

    public native void nativeSetLocationCircleColor(long j16, int i16);

    public native void nativeSetLocationCircleHidden(long j16, boolean z16);

    public native void nativeSetLocationCompassGroupImages(long j16, String str, String str2, String str3, String str4, String str5);

    public native void nativeSetLocationCompassMarkerHidden(long j16, boolean z16);

    public native void nativeSetLocationCompassMarkerImage(long j16, String str);

    public native void nativeSetLocationFollow(long j16, boolean z16, boolean z17, boolean z18, boolean z19);

    public native void nativeSetLocationHeading(long j16, float f16);

    public native void nativeSetLocationInfo(long j16, double d16, double d17, float f16, float f17, boolean z16);

    public native void nativeSetLocationMarkerHidden(long j16, boolean z16);

    public native int nativeSetLocationMarkerImage(long j16, String str, float f16, float f17);

    public native void nativeSetLocationMarkerLevel(long j16, int i16);

    public native void nativeSetLocationMarkerZIndex(long j16, int i16);

    public native void nativeSetLocationRedLineHidden(long j16, boolean z16);

    public native void nativeSetLocationRedLineInfo(long j16, float f16, int i16, LatLng latLng);

    public native void nativeSetMapFontSize(long j16, int i16);

    public native void nativeSetMapParam(long j16, byte[] bArr);

    public native void nativeSetMapStyle(long j16, int i16, boolean z16);

    public native void nativeSetMarkerMainSubRelation(long j16, int i16, int i17, boolean z16);

    public native void nativeSetMarkerScaleLevelRange(long j16, int i16, int i17, int i18);

    public native void nativeSetMarsXLogLevel(int i16, boolean z16, boolean z17);

    public native void nativeSetMaterialVariant(long j16, long j17, int i16);

    public native void nativeSetMaxScaleLevel(long j16, int i16);

    public native void nativeSetMinScaleLevel(long j16, int i16);

    public native void nativeSetMonoColor(long j16, long j17, float f16, float f17, float f18);

    public native void nativeSetNeedDisplay(long j16, boolean z16);

    public native void nativeSetPriority(long j16, int i16, float f16);

    public native void nativeSetRotate(long j16, float f16, boolean z16);

    public native void nativeSetSatelliteEnabled(long j16, boolean z16);

    public native void nativeSetScale(long j16, double d16, boolean z16);

    public native void nativeSetScaleLevel(long j16, int i16, boolean z16);

    public native void nativeSetScreenCenterOffset(long j16, float f16, float f17, boolean z16);

    public native void nativeSetServerHost(long j16, String str);

    public native void nativeSetShowIndoorBuildingWhiteList(long j16, String[] strArr);

    public native void nativeSetSkew(long j16, float f16, boolean z16);

    public native void nativeSetSkyBoxTexture(long j16, String str);

    public native void nativeSetSpotOrDirectionalLight(long j16, int i16, float f16, float f17, float f18, float f19, float f26, float f27, float f28);

    public native void nativeSetTileOverlayDataLevelRange(long j16, int i16, int i17, int i18);

    public native void nativeSetTileOverlayEnabled(long j16, boolean z16);

    public native void nativeSetTileOverlayPriority(long j16, int i16, int i17);

    public native void nativeSetTileOverlayVisibleLevelRange(long j16, int i16, int i17, int i18);

    public native void nativeSetTrafficColor(long j16, int i16, int i17, int i18, int i19);

    public native void nativeSetTrafficMode(long j16, int i16, int i17);

    public native void nativeSetTrafficStyle(long j16, TrafficStyle trafficStyle);

    public native void nativeSetTurnArrow(long j16, long j17, GeoPoint[] geoPointArr, int i16, int i17);

    public native void nativeSetTurnArrowStyle(long j16, long j17, int i16, int i17);

    public native void nativeSetViewport(long j16, int i16, int i17, int i18, int i19);

    public native void nativeShowStreetRoad(long j16);

    public native void nativeShowTraffic(long j16);

    public native void nativeStartGLModelSkeletonAnimation(long j16, long j17, int i16, float f16, boolean z16);

    public native void nativeStopGLModelSkeletonAnimation(long j16, long j17);

    public native void nativeSwitchEngineForeGround(long j16, boolean z16);

    public native void nativeToScreenLocation(long j16, byte[] bArr, double d16, double d17, float[] fArr);

    public native void nativeUnlockEngine(long j16);

    public native void nativeUpdateAggregationOverlay(long j16, long j17, AggregationOverlayInfo aggregationOverlayInfo);

    public native void nativeUpdateArcLineOverlay(long j16, long j17, ArcLineOverlayInfo arcLineOverlayInfo);

    public native void nativeUpdateCircle(long j16, int i16, CircleInfo circleInfo);

    public native void nativeUpdateFrame(long j16, double d16);

    public native void nativeUpdateGLModel(long j16, long j17, GLModelInfo gLModelInfo);

    public native void nativeUpdateGroundOverlay(long j16, long j17, GroundOverlayInfo groundOverlayInfo);

    public native void nativeUpdateHeatmapOverlay(long j16, long j17, HeatmapInfo heatmapInfo);

    public native void nativeUpdateIntersectionOverlay(long j16, IntersectionOverlayInfo intersectionOverlayInfo);

    public native void nativeUpdateMapResource(long j16, String str);

    public native void nativeUpdateMarker(long j16, MarkerInfo markerInfo);

    public native void nativeUpdateMarkerInfo(long j16, int i16, String str, double d16, double d17, float f16, float f17, float f18, float f19, float f26, float f27, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, int i17, int i18, boolean z27);

    public native void nativeUpdateMaskLayer(long j16, int i16, int i17);

    public native void nativeUpdatePolygon(long j16, int i16, int i17, PolygonInfo polygonInfo);

    public native void nativeUpdateScatterPlotOverlay(long j16, long j17, ScatterPlotInfo scatterPlotInfo);

    public native void nativeUpdateTrailOverlay(long j16, long j17, TrailOverlayInfo trailOverlayInfo);

    public native EngineWriteDataModel nativeWriteMapDataBlock(long j16, String str, byte[] bArr);

    public native void nativeZoomIn(long j16, float f16, float f17);

    public native void nativeZoomOut(long j16);

    public native void nativeZoomToSpan(long j16, Rect rect, Rect rect2, boolean z16);

    public native void nativeZoomToSpanForNavigation(long j16, GeoPoint geoPoint, int i16, int i17, boolean z16);

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public boolean onJniCallbackRenderMapFrame(int i16) {
        JNIInterfaceCallback jNIInterfaceCallback = this.mCallback;
        if (jNIInterfaceCallback != null) {
            return jNIInterfaceCallback.onJniCallbackRenderMapFrame(i16);
        }
        return false;
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public void onMapCameraChangeStopped() {
        JNIInterfaceCallback jNIInterfaceCallback = this.mCallback;
        if (jNIInterfaceCallback != null) {
            jNIInterfaceCallback.onMapCameraChangeStopped();
        }
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public void onMapCameraChanged() {
        JNIInterfaceCallback jNIInterfaceCallback = this.mCallback;
        if (jNIInterfaceCallback != null) {
            jNIInterfaceCallback.onMapCameraChanged();
        }
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public void onMapLoaded() {
        JNIInterfaceCallback jNIInterfaceCallback = this.mCallback;
        if (jNIInterfaceCallback != null) {
            jNIInterfaceCallback.onMapLoaded();
        }
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public void onMarkerCollisionCallback(int[] iArr, int[] iArr2) {
        JNIInterfaceCallback jNIInterfaceCallback = this.mCallback;
        if (jNIInterfaceCallback != null) {
            jNIInterfaceCallback.onMarkerCollisionCallback(iArr, iArr2);
        }
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public void onVisualLayerClickResult(float f16, float f17, long j16, String str, String str2) {
        JNIInterfaceCallback jNIInterfaceCallback = this.mCallback;
        if (jNIInterfaceCallback != null) {
            jNIInterfaceCallback.onVisualLayerClickResult(f16, f17, j16, str, str2);
        }
    }

    public native void removeLineText(long j16, int i16);

    public native void setLineTextStyle(long j16, int i16, PolylineOptions.Text text);

    public native void setRestrictBounds(long j16, double[] dArr, double[] dArr2, int i16);
}
