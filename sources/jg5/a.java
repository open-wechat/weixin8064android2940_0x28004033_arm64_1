package jg5;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mapsdk.rastercore.LogHelper;
import com.tencent.mapsdk.rastercore.MapProvider;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tencentmap.mapsdk.map.IMapView;
import com.tencent.tencentmap.mapsdk.map.MapController;
import com.tencent.tencentmap.mapsdk.map.MapView;
import com.tencent.tencentmap.mapsdk.map.Projection;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import com.tencent.tencentmap.mapsdk.map.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.map.UiSettings;
import com.tencent.tencentmap.mapsdk.maps.MapRenderLayer;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import com.tencent.tencentmap.mapsdk.maps.model.LoggerConfig;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;

/* loaded from: classes11.dex */
public class a implements IMapView {

    /* renamed from: d, reason: collision with root package name */
    public final MapRenderLayer f279852d;

    /* renamed from: e, reason: collision with root package name */
    public final TencentMap f279853e;

    public a(Context context, TencentMapOptions tencentMapOptions) {
        com.tencent.tencentmap.mapsdk.maps.TencentMapOptions tencentMapOptions2;
        LogHelper.v("VecotrMapRenderLayer construct function start");
        if (tencentMapOptions != null) {
            tencentMapOptions2 = new com.tencent.tencentmap.mapsdk.maps.TencentMapOptions();
            tencentMapOptions2.setCustomCacheRootPath(MapProvider.getMapSdkPath());
            if (tencentMapOptions.getExtSurface() != null) {
                tencentMapOptions2.setExtSurface(tencentMapOptions.getExtSurface());
                tencentMapOptions2.setExtSurfaceDimension(tencentMapOptions.getExtSurfaceWidth(), tencentMapOptions.getExtSurfaceHeight());
            }
            tencentMapOptions2.setHandDrawMapEnable(tencentMapOptions.isHandDrawMapEnable());
            tencentMapOptions2.setSubInfo(tencentMapOptions.getSubKey(), tencentMapOptions.getSubId());
            tencentMapOptions2.setMultipleInfoWindowEnable(tencentMapOptions.isMutipleInfowindowEnabled());
            tencentMapOptions2.enableMSAA(tencentMapOptions.enableMSAA());
            if (tencentMapOptions.getProtocolDataDesc() != null) {
                tencentMapOptions2.setServiceProtocol(tencentMapOptions.getProtocolFrom(), tencentMapOptions.getProtocolDataDesc());
            }
            if (tencentMapOptions.getOnAuthResultCallback() != null) {
                tencentMapOptions2.setOnAuthCallback(tencentMapOptions.getOnAuthResultCallback());
            }
            if (tencentMapOptions.isEnableLogger()) {
                m2.j("MicroMsg.Map.VecotrMapRenderLayer", "initLogger", null);
                LoggerConfig.Builder builderNewBuilder = LoggerConfig.newBuilder();
                builderNewBuilder.toFile(false);
                builderNewBuilder.toConsole(false);
                builderNewBuilder.level(4);
                builderNewBuilder.logCallback(new LoggerConfig.LogCallback() { // from class: jg5.a$$a
                    @Override // com.tencent.tencentmap.mapsdk.maps.model.LoggerConfig.LogCallback
                    public final void onLog(String str) {
                        this.f279854a.getClass();
                        m2.j("MicroMsg.Map.VecotrMapRenderLayer", "" + str, null);
                    }
                });
                tencentMapOptions2.initLogger(builderNewBuilder.build());
            }
        } else {
            tencentMapOptions2 = new com.tencent.tencentmap.mapsdk.maps.TencentMapOptions();
            tencentMapOptions2.setCustomCacheRootPath(MapProvider.getMapSdkPath());
        }
        MapRenderLayer mapRenderLayer = new MapRenderLayer(context, tencentMapOptions2);
        this.f279852d = mapRenderLayer;
        this.f279853e = new r(mapRenderLayer.getMap());
        mapRenderLayer.getMap().getUiSettings().setZoomControlsEnabled(false);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void addView(View view, MapView.LayoutParams layoutParams) {
        MapRenderLayer mapRenderLayer = this.f279852d;
        if (mapRenderLayer.getMap() != null) {
            mapRenderLayer.getMap().addMarker(new MarkerOptions().icon(BitmapDescriptorFactory.fromView(view)).position(x.f(layoutParams.point)));
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        MapRenderLayer mapRenderLayer = this.f279852d;
        if (mapRenderLayer == null) {
            return false;
        }
        return mapRenderLayer.dispatchTouchEvent(motionEvent) || mapRenderLayer.onTouchEvent(motionEvent);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public TencentMap getMap() {
        return this.f279853e;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public MapController getMapController() {
        return this.f279853e;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public View getMapView() {
        return this.f279852d;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public Projection getProjection() {
        TencentMap tencentMap = this.f279853e;
        if (tencentMap != null) {
            return ((r) tencentMap).getProjection();
        }
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public UiSettings getUiSettings() {
        MapRenderLayer mapRenderLayer = this.f279852d;
        if (mapRenderLayer.getMap() != null) {
            return new y(mapRenderLayer.getMap().getUiSettings());
        }
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onDestroy() {
        this.f279852d.onDestroy();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onDestroyView() {
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onLowMemory() {
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onPause() {
        this.f279852d.onPause();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onRestart() {
        this.f279852d.onRestart();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onResume() {
        this.f279852d.onResume();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        MapRenderLayer mapRenderLayer = this.f279852d;
        if (mapRenderLayer != null) {
            mapRenderLayer.onSizeChanged(i16, i17, i18, i19);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onStart() {
        this.f279852d.onStart();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onStop() {
        this.f279852d.onStop();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onSurfaceChanged(Object obj, int i16, int i17) {
        MapRenderLayer mapRenderLayer = this.f279852d;
        if (mapRenderLayer != null) {
            mapRenderLayer.onSurfaceChanged(obj, i16, i17);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f279852d.onTouchEvent(motionEvent);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView, android.view.ViewManager
    public void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
        MapRenderLayer mapRenderLayer = this.f279852d;
        if (mapRenderLayer != null) {
            mapRenderLayer.updateViewLayout(view, layoutParams);
        }
    }
}
