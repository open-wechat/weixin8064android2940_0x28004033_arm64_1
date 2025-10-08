package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.tencentmap.mapsdk.maps.CameraUpdate;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.CustomLayer;
import com.tencent.tencentmap.mapsdk.maps.model.CustomLayerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorBuilding;
import com.tencent.tencentmap.mapsdk.maps.model.Language;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.TencentMapGestureListener;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlayOptions;
import java.util.List;

/* loaded from: classes11.dex */
public final class ab {

    /* renamed from: a, reason: collision with root package name */
    public static final int f30206a = 0;

    /* renamed from: b, reason: collision with root package name */
    public ai f30207b;

    /* renamed from: c, reason: collision with root package name */
    public TencentMap.SnapshotReadyCallback f30208c = null;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f30209d = new Handler(Looper.getMainLooper()) { // from class: com.tencent.mapsdk.internal.ab.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message == null || message.what != 0) {
                return;
            }
            TencentMap.SnapshotReadyCallback snapshotReadyCallback = ab.this.f30208c;
            if (snapshotReadyCallback != null) {
                snapshotReadyCallback.onSnapshotReady((Bitmap) message.obj);
            }
            ab.this.f30208c = null;
        }
    };

    public ab(ai aiVar) {
        this.f30207b = null;
        this.f30207b = aiVar;
    }

    private static /* synthetic */ TencentMap.SnapshotReadyCallback b(ab abVar) {
        abVar.f30208c = null;
        return null;
    }

    private void c() {
        if (this.f30207b != null) {
            this.f30207b = null;
        }
    }

    private float d() {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return -1.0f;
        }
        return aiVar.b();
    }

    private float e() {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return -1.0f;
        }
        return aiVar.c();
    }

    private void f() {
    }

    private void g() {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.d();
    }

    private int h() {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return 1000;
        }
        return aiVar.A();
    }

    private int i() {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return -1;
        }
        return aiVar.f();
    }

    private boolean j() {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return false;
        }
        return aiVar.h();
    }

    private void k() {
    }

    private void l() {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.j();
    }

    private void m() {
    }

    private void n() {
    }

    private void o() {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.n();
    }

    private void p() {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.m();
    }

    private String q() {
        ai aiVar = this.f30207b;
        return aiVar == null ? "" : aiVar.o();
    }

    private Language r() {
        ai aiVar = this.f30207b;
        return aiVar != null ? aiVar.p() : Language.zh;
    }

    private int s() {
        ai aiVar = this.f30207b;
        if (aiVar != null) {
            return aiVar.r();
        }
        return -1;
    }

    private String[] t() {
        ai aiVar = this.f30207b;
        if (aiVar != null) {
            return aiVar.s();
        }
        return null;
    }

    private boolean u() {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return false;
        }
        return aiVar.w();
    }

    private String v() {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return null;
        }
        return aiVar.z();
    }

    private void f(int i16) {
        ai aiVar = this.f30207b;
        if (aiVar != null) {
            aiVar.c(i16);
        }
    }

    public final CameraPosition a() {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return null;
        }
        return aiVar.a();
    }

    public final void b(int i16) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.e(i16);
    }

    private void c(int i16) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.f(i16);
    }

    private void d(int i16) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(i16);
    }

    private void e(int i16) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.b(i16);
    }

    private void g(boolean z16) {
        ai aiVar = this.f30207b;
        if (aiVar != null) {
            aiVar.h(z16);
        }
    }

    private void h(boolean z16) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.i(z16);
    }

    private void b(TencentMapGestureListener tencentMapGestureListener) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.b(tencentMapGestureListener);
    }

    private void f(boolean z16) {
        ai aiVar = this.f30207b;
        if (aiVar != null) {
            aiVar.g(z16);
        }
    }

    public final void a(int i16) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.d(i16);
    }

    private void c(boolean z16) {
        ai aiVar = this.f30207b;
        if (aiVar != null) {
            aiVar.c(z16);
        }
    }

    private void d(boolean z16) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.e(z16);
    }

    private void e(boolean z16) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.f(z16);
    }

    private void b(boolean z16) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.b(z16);
    }

    public final int a(CameraUpdate cameraUpdate) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return Integer.MIN_VALUE;
        }
        return aiVar.a(cameraUpdate);
    }

    private void b(TencentMap.OnMapLoadedCallback onMapLoadedCallback) {
        ai aiVar = this.f30207b;
        if (aiVar != null) {
            aiVar.b(onMapLoadedCallback);
        }
    }

    public final int a(CameraUpdate cameraUpdate, long j16, TencentMap.CancelableCallback cancelableCallback) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return Integer.MIN_VALUE;
        }
        return aiVar.a(cameraUpdate, j16, cancelableCallback);
    }

    private float a(LatLng latLng, LatLng latLng2) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return -1.0f;
        }
        return aiVar.a(latLng, latLng2);
    }

    private void b(Language language) {
        ai aiVar = this.f30207b;
        if (aiVar != null) {
            aiVar.a(language);
        }
    }

    private void a(boolean z16) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(z16);
    }

    @Deprecated
    private String b(LatLng latLng) {
        IndoorBuilding indoorBuildingU;
        ai aiVar = this.f30207b;
        if (aiVar == null || (indoorBuildingU = aiVar.u()) == null) {
            return null;
        }
        if (indoorBuildingU.getBuildingLatLng() != null && latLng != null) {
            latLng.latitude = indoorBuildingU.getBuildingLatLng().latitude;
            latLng.longitude = indoorBuildingU.getBuildingLatLng().longitude;
        }
        return indoorBuildingU.getBuildingName();
    }

    private void a(TencentMap.OnMapClickListener onMapClickListener) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(onMapClickListener);
    }

    private void a(TencentMap.OnMapLongClickListener onMapLongClickListener) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(onMapLongClickListener);
    }

    private void a(TencentMap.OnCameraChangeListener onCameraChangeListener) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(onCameraChangeListener);
    }

    public final boolean b() {
        ai aiVar = this.f30207b;
        if (aiVar != null) {
            return aiVar.x();
        }
        return false;
    }

    private void a(TencentMap.OnScaleViewChangedListener onScaleViewChangedListener) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(onScaleViewChangedListener);
    }

    private int b(String str) {
        if (this.f30207b == null || hr.a(str)) {
            return -1;
        }
        return this.f30207b.b(str);
    }

    private void a(Handler handler, Bitmap.Config config, int i16) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(handler, config, i16);
    }

    private void a(TencentMap.SnapshotReadyCallback snapshotReadyCallback, Bitmap.Config config, int i16) {
        ai aiVar = this.f30207b;
        if (aiVar == null || snapshotReadyCallback == null) {
            return;
        }
        this.f30208c = snapshotReadyCallback;
        Handler handler = this.f30209d;
        if (aiVar != null) {
            aiVar.a(handler, config, i16);
        }
    }

    private String a(LatLng latLng) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return null;
        }
        return aiVar.a(latLng);
    }

    private void a(TencentMapGestureListener tencentMapGestureListener) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(tencentMapGestureListener);
    }

    private void a(int i16, int i17) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(i16, i17);
    }

    private CameraPosition a(List<ez> list, List<LatLng> list2, int i16, int i17, int i18, int i19) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return null;
        }
        return aiVar.a(list, list2, i16, i17, i18, i19);
    }

    private void a(float f16, float f17, boolean z16) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(f16, f17, z16);
    }

    private void a(TencentMap.OnCompassClickedListener onCompassClickedListener) {
        ai aiVar = this.f30207b;
        if (aiVar != null) {
            aiVar.a(onCompassClickedListener);
        }
    }

    private void a(TencentMap.OnMapLoadedCallback onMapLoadedCallback) {
        ai aiVar = this.f30207b;
        if (aiVar != null) {
            aiVar.a(onMapLoadedCallback);
        }
    }

    private void a(TencentMap.OnIndoorStateChangeListener onIndoorStateChangeListener) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(onIndoorStateChangeListener);
    }

    private void a(String str) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(str);
    }

    private void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f30207b.a(str, str2);
    }

    public final void a(Language language) {
        ai aiVar = this.f30207b;
        if (aiVar != null) {
            aiVar.b(language);
        }
    }

    private TileOverlay a(TileOverlayOptions tileOverlayOptions) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return null;
        }
        return aiVar.a(tileOverlayOptions);
    }

    private CustomLayer a(CustomLayerOptions customLayerOptions) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return null;
        }
        return aiVar.a(customLayerOptions);
    }

    private void a(LatLngBounds latLngBounds, int i16) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(latLngBounds, i16);
    }

    private void a(TencentMap.OnTrafficEventClickListener onTrafficEventClickListener) {
        ai aiVar = this.f30207b;
        if (aiVar == null) {
            return;
        }
        aiVar.a(onTrafficEventClickListener);
    }
}
