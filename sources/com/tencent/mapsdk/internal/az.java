package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.mapsdk.core.MapDelegate;
import com.tencent.mapsdk.internal.qa;
import com.tencent.mapsdk.internal.ua;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.Marker;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaTileProvider;
import com.tencent.tencentmap.mapsdk.maps.model.TencentMapGestureListener;

/* loaded from: classes11.dex */
public interface az extends MapDelegate<ne, VectorMap, bu>, fa, oy, ua.m, TencentMap.OnIndoorStateChangeListener {

    /* renamed from: a */
    public static final int f30314a = 0;

    /* renamed from: b */
    public static final int f30315b = 1;

    void A();

    void B();

    boolean C();

    boolean D();

    ol E();

    void F();

    void G();

    void H();

    Context I();

    void J();

    @Deprecated
    boolean K();

    boolean L();

    TencentMapOptions M();

    qj N();

    boolean O();

    TencentMap.OnPolylineClickListener P();

    TencentMap.OnPolygonClickListener Q();

    TencentMap.InfoWindowAdapter R();

    TencentMap.OnMarkerCollisionStatusListener S();

    TencentMap.OnMarkerDragListener T();

    TencentMap.OnMarkerClickListener U();

    TencentMap.OnInfoWindowClickListener V();

    TencentMap.OnMapClickListener W();

    TencentMap.OnMapFrameFinishCallback X();

    CameraPosition a();

    void a(float f16);

    void a(float f16, float f17, float f18);

    void a(int i16);

    void a(int i16, int i17);

    void a(Handler handler, Bitmap.Config config, int i16);

    void a(bb bbVar);

    void a(fb fbVar);

    void a(fh fhVar);

    void a(fn fnVar);

    void a(ol olVar, lu luVar);

    void a(oq oqVar);

    void a(qa.b bVar);

    void a(qs qsVar);

    void a(sj sjVar);

    void a(TencentMap.InfoWindowAdapter infoWindowAdapter);

    void a(TencentMap.OnCameraChangeListener onCameraChangeListener);

    void a(TencentMap.OnDismissCallback onDismissCallback);

    void a(TencentMap.OnIndoorStateChangeListener onIndoorStateChangeListener);

    void a(TencentMap.OnInfoWindowClickListener onInfoWindowClickListener);

    void a(TencentMap.OnMapPoiClickListener onMapPoiClickListener);

    void a(TencentMap.OnMarkerClickListener onMarkerClickListener);

    void a(TencentMap.OnMarkerCollisionStatusListener onMarkerCollisionStatusListener);

    void a(TencentMap.OnMarkerDragListener onMarkerDragListener);

    void a(TencentMap.OnPolygonClickListener onPolygonClickListener);

    void a(TencentMap.OnPolylineClickListener onPolylineClickListener);

    void a(TencentMapOptions tencentMapOptions);

    void a(OverSeaTileProvider overSeaTileProvider);

    void a(TencentMapGestureListener tencentMapGestureListener);

    void a(String str);

    void a(boolean z16);

    boolean a(float f16, float f17);

    ne b();

    void b(float f16);

    void b(int i16, int i17);

    void b(fb fbVar);

    void b(fh fhVar);

    void b(qa.b bVar);

    void b(TencentMapGestureListener tencentMapGestureListener);

    void b(String str);

    void b(boolean z16);

    boolean b(float f16, float f17);

    nd c();

    po c(String str);

    void c(int i16, int i17);

    void c(boolean z16);

    boolean c(float f16, float f17);

    TencentMapOptions.MapUserSetting d();

    Marker d(float f16, float f17);

    void d(int i16, int i17);

    void d(boolean z16);

    boolean d(String str);

    so e();

    void e(boolean z16);

    boolean e(float f16, float f17);

    String f();

    void f(boolean z16);

    boolean f(float f16, float f17);

    void g(boolean z16);

    boolean g();

    @Override // com.tencent.mapsdk.internal.oy
    int getEGLContextHash();

    void h(boolean z16);

    boolean h();

    void i(boolean z16);

    boolean i();

    void j(boolean z16);

    boolean j();

    void k(boolean z16);

    boolean k();

    void l();

    void l(boolean z16);

    void m();

    void n();

    void o();

    boolean p();

    boolean q();

    qs r();

    ac s();

    GeoPoint t();

    int u();

    int v();

    int w();

    int x();

    TencentMap.OnMapPoiClickListener y();

    boolean z();
}
