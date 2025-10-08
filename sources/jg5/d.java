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
import com.tencent.tencentmap.mapsdk.maps.MapView;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import com.tencent.tencentmap.mapsdk.maps.model.LoggerConfig;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes11.dex */
public class d implements IMapView {

    /* renamed from: d, reason: collision with root package name */
    public final MapView f279857d;

    /* renamed from: e, reason: collision with root package name */
    public final TencentMap f279858e;

    public d(Context context, TencentMapOptions tencentMapOptions) {
        com.tencent.tencentmap.mapsdk.maps.TencentMapOptions tencentMapOptions2;
        LogHelper.v("vector MapView construct function start");
        if (tencentMapOptions != null) {
            tencentMapOptions2 = new com.tencent.tencentmap.mapsdk.maps.TencentMapOptions();
            tencentMapOptions2.setCustomCacheRootPath(MapProvider.getMapSdkPath());
            if (tencentMapOptions.getExtSurface() != null) {
                tencentMapOptions2.setExtSurface(tencentMapOptions.getExtSurface());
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
                m2.j("MicroMsg.Map.VectorMapView", "initLogger", null);
                LoggerConfig.Builder builderNewBuilder = LoggerConfig.newBuilder();
                builderNewBuilder.toFile(false);
                builderNewBuilder.toConsole(false);
                builderNewBuilder.level(4);
                builderNewBuilder.logCallback(new LoggerConfig.LogCallback() { // from class: jg5.d$$a
                    @Override // com.tencent.tencentmap.mapsdk.maps.model.LoggerConfig.LogCallback
                    public final void onLog(String str) {
                        this.f279859a.getClass();
                        m2.j("MicroMsg.Map.VectorMapView", "" + str, null);
                    }
                });
                tencentMapOptions2.initLogger(builderNewBuilder.build());
            }
        } else {
            tencentMapOptions2 = new com.tencent.tencentmap.mapsdk.maps.TencentMapOptions();
            tencentMapOptions2.setCustomCacheRootPath(MapProvider.getMapSdkPath());
        }
        MapView mapView = new MapView(context, tencentMapOptions2);
        this.f279857d = mapView;
        this.f279858e = new r(mapView.getMap());
        mapView.getMap().getUiSettings().setZoomControlsEnabled(false);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void addView(View view, MapView.LayoutParams layoutParams) {
        com.tencent.tencentmap.mapsdk.maps.MapView mapView = this.f279857d;
        if (mapView.getMap() != null) {
            mapView.getMap().addMarker(new MarkerOptions().icon(BitmapDescriptorFactory.fromView(view)).position(x.f(layoutParams.point)));
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.tencent.tencentmap.mapsdk.maps.MapView mapView = this.f279857d;
        if (mapView == null) {
            return false;
        }
        return mapView.dispatchTouchEvent(motionEvent) || mapView.onTouchEvent(motionEvent);
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public TencentMap getMap() {
        return this.f279858e;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public MapController getMapController() {
        return this.f279858e;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public View getMapView() {
        return this.f279857d;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public Projection getProjection() {
        TencentMap tencentMap = this.f279858e;
        if (tencentMap != null) {
            return ((r) tencentMap).getProjection();
        }
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public UiSettings getUiSettings() {
        com.tencent.tencentmap.mapsdk.maps.MapView mapView = this.f279857d;
        if (mapView.getMap() != null) {
            return new y(mapView.getMap().getUiSettings());
        }
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onDestroy() {
        this.f279857d.onDestroy();
        TencentMap tencentMap = this.f279858e;
        if (tencentMap instanceof r) {
            r rVar = (r) tencentMap;
            List list = rVar.f279882m;
            if (list != null) {
                ((LinkedList) list).clear();
            }
            List list2 = rVar.f279884o;
            if (list2 != null) {
                ((LinkedList) list2).clear();
            }
            List list3 = rVar.f279886q;
            if (list3 != null) {
                ((LinkedList) list3).clear();
            }
            List list4 = rVar.f279888s;
            if (list4 != null) {
                ((LinkedList) list4).clear();
            }
            List list5 = rVar.f279890u;
            if (list5 != null) {
                ((LinkedList) list5).clear();
            }
            List list6 = rVar.f279892w;
            if (list6 != null) {
                ((LinkedList) list6).clear();
            }
            List list7 = rVar.f279894y;
            if (list7 != null) {
                ((LinkedList) list7).clear();
            }
            List list8 = rVar.A;
            if (list8 != null) {
                ((LinkedList) list8).clear();
            }
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onDestroyView() {
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onLowMemory() {
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onPause() {
        this.f279857d.onPause();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onRestart() {
        this.f279857d.onRestart();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onResume() {
        this.f279857d.onResume();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        com.tencent.tencentmap.mapsdk.maps.MapView mapView = this.f279857d;
        if (mapView != null) {
            mapView.onSizeChanged(i16, i17, i18, i19);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onStart() {
        this.f279857d.onStart();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onStop() {
        this.f279857d.onStop();
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public void onSurfaceChanged(Object obj, int i16, int i17) {
        com.tencent.tencentmap.mapsdk.maps.MapView mapView = this.f279857d;
        if (mapView != null) {
            mapView.onSurfaceChanged(obj, i16, i17);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return motionEvent.getAction() == 0;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.IMapView, android.view.ViewManager
    public void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
        com.tencent.tencentmap.mapsdk.maps.MapView mapView = this.f279857d;
        if (mapView != null) {
            mapView.updateViewLayout(view, layoutParams);
        }
    }
}
