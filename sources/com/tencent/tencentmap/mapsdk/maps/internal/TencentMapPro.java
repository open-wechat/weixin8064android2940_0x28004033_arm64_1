package com.tencent.tencentmap.mapsdk.maps.internal;

import android.content.Context;
import com.tencent.map.lib.mapstructure.MapRouteSectionWithName;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.af;
import com.tencent.mapsdk.internal.al;
import com.tencent.mapsdk.internal.bg;
import com.tencent.mapsdk.internal.bi;
import com.tencent.mapsdk.internal.bu;
import com.tencent.mapsdk.internal.cp;
import com.tencent.mapsdk.internal.di;
import com.tencent.mapsdk.internal.dx;
import com.tencent.mapsdk.internal.ez;
import com.tencent.mapsdk.internal.gc;
import com.tencent.mapsdk.internal.hp;
import com.tencent.mapsdk.internal.ko;
import com.tencent.mapsdk.internal.ne;
import com.tencent.mapsdk.internal.ne.d;
import com.tencent.mapsdk.internal.ob;
import com.tencent.mapsdk.internal.om;
import com.tencent.mapsdk.internal.sm;
import com.tencent.mapsdk.internal.th;
import com.tencent.mapsdk.internal.tr;
import com.tencent.mapsdk.internal.ud;
import com.tencent.mapsdk.internal.y;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.CameraUpdate;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.IOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.IntersectionOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.IntersectionOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.MapRouteSection;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class TencentMapPro {
    private tr mVectorMapDelegate;
    private boolean mapDestroyed = false;
    private bg mapManager;
    private af viewControl;

    public TencentMapPro(bg bgVar, af afVar) {
        this.mapManager = bgVar;
        this.viewControl = afVar;
        this.mVectorMapDelegate = bgVar.f30343b;
    }

    public static final boolean isLocal(Context context, LatLng latLng) throws SecurityException {
        ko.a(ko.a());
        sm.a().a(context);
        sm.a();
        gc[] gcVarArrC = sm.c(sm.f32894a);
        gc gcVarB = y.b(GeoPoint.from(latLng));
        if (gcVarB == null || gcVarArrC == null) {
            return true;
        }
        boolean zA = sm.a(gcVarB, gcVarArrC);
        if (zA) {
            ko.a((ko.g) new ko.g<Boolean>() { // from class: com.tencent.tencentmap.mapsdk.maps.internal.TencentMapPro.1
                private static Boolean a() {
                    try {
                        dx dxVar = (dx) cp.a(dx.class);
                        if (dxVar == null) {
                            dxVar = (dx) hp.a(dx.class, new Object[0]);
                        }
                        NetResponse netResponseLocal = ((di) dxVar.i()).local(1);
                        if (netResponseLocal != null) {
                            LogUtil.b("data with response:".concat(new String(netResponseLocal.data, netResponseLocal.charset)));
                        }
                    } catch (Exception e16) {
                        LogUtil.d("err:" + e16.getMessage());
                    }
                    return Boolean.TRUE;
                }

                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return a();
                }
            }).a((ko.b.a) Boolean.FALSE);
        }
        return zA;
    }

    public final IntersectionOverlay addIntersectionEnlargeOverlay(IntersectionOverlayOptions intersectionOverlayOptions) {
        tr trVar;
        ne neVar;
        if (this.mapDestroyed || (trVar = this.mVectorMapDelegate) == null || (neVar = trVar.f33689as) == null || neVar.f31947i == null) {
            return null;
        }
        return (IntersectionOverlay) neVar.f31951m.a((bi) new ob(intersectionOverlayOptions));
    }

    public final void addRouteNameSegments(List<MapRouteSectionWithName> list, List<LatLng> list2) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (MapRouteSectionWithName mapRouteSectionWithName : list) {
                if (mapRouteSectionWithName != null) {
                    MapRouteSection mapRouteSection = new MapRouteSection();
                    mapRouteSection.color = mapRouteSectionWithName.color;
                    mapRouteSection.endNum = mapRouteSectionWithName.endNum;
                    mapRouteSection.roadName = mapRouteSectionWithName.roadName;
                    mapRouteSection.startNum = mapRouteSectionWithName.startNum;
                    arrayList.add(mapRouteSection);
                }
            }
            addSegmentsWithRouteName(arrayList, list2);
        }
    }

    public final void addSegmentsWithRouteName(List<MapRouteSection> list, List<LatLng> list2) {
        bg bgVar;
        VectorMap vectorMap;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null || bgVar.f30343b == null || (vectorMap = (VectorMap) bgVar.f30343b.e_) == null) {
            return;
        }
        List<GeoPoint> listFrom = GeoPoint.from(list2);
        ne neVar = vectorMap.f33928o;
        if (neVar.C == null) {
            neVar.C = neVar.new d();
        }
        ne.d dVar = neVar.C;
        dVar.f31976a = list;
        dVar.f31977b = listFrom;
        ne.this.f31947i.a(list, listFrom);
    }

    public final void animateToNaviPosition(LatLng latLng, float f16, float f17) {
        bg bgVar;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null) {
            return;
        }
        bgVar.a(latLng, f16, f17, 0.0f, true);
    }

    public final void animateToNaviPosition2(LatLng latLng, float f16, float f17, float f18, boolean z16) {
        bg bgVar;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null) {
            return;
        }
        th thVar = new th();
        thVar.b((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d));
        thVar.a(f18);
        thVar.c(f16);
        thVar.d(f17);
        thVar.f33024a = bgVar.f30351j;
        thVar.f33054g = true;
        thVar.a(1000L);
        ((VectorMap) bgVar.f30343b.e_).y();
        ((VectorMap) bgVar.f30343b.e_).a(thVar);
    }

    public final float calNaviLevel(LatLngBounds latLngBounds, float f16, int i16, boolean z16) {
        bg bgVar;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null || latLngBounds == null) {
            return 0.0f;
        }
        int i17 = z16 ? bgVar.f30343b.H : bgVar.f30343b.f33595J;
        float f17 = !z16 ? 0.0f : f16;
        if (i17 < 0) {
            i17 = bgVar.f30343b.Z / 2;
        }
        return bgVar.a(f17, 0, 0, i16, bgVar.f30343b.f33596aa - i17, latLngBounds.southwest, latLngBounds.northeast);
    }

    public final float calNaviLevel2(LatLng latLng, LatLng latLng2, float f16, float f17, int i16, boolean z16) {
        bg bgVar;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null || latLng == null || latLng2 == null) {
            return 0.0f;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(latLng);
        builder.include(latLng2);
        return bgVar.a(!z16 ? 0.0f : f16, 0, 0, i16, 0, builder.build().southwest, builder.build().northeast);
    }

    public final float calNaviLevel3(LatLng latLng, LatLng latLng2, float f16, int i16, int i17, int i18, int i19, boolean z16) {
        bg bgVar;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null || latLng == null || latLng2 == null) {
            return 0.0f;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(latLng);
        builder.include(latLng2);
        return bgVar.a(!z16 ? 0.0f : f16, i16, i17, i18, i19, builder.build().southwest, builder.build().northeast);
    }

    public final CameraPosition calculateZoomToSpanLevelAsync(List<IOverlay> list, List<LatLng> list2, int i16, int i17, int i18, int i19, TencentMap.AsyncOperateCallback<CameraPosition> asyncOperateCallback) {
        if (this.mapDestroyed || this.mapManager == null) {
            if (asyncOperateCallback != null) {
                asyncOperateCallback.onOperateFinished(null);
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (IOverlay iOverlay : list) {
                if (iOverlay instanceof ez) {
                    arrayList.add((ez) iOverlay);
                }
            }
        }
        return this.mapManager.a(arrayList, list2, i16, i17, i18, i19, asyncOperateCallback);
    }

    public final void clearRouteNameSegments() {
        bg bgVar;
        VectorMap vectorMap;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null || bgVar.f30343b == null || (vectorMap = (VectorMap) bgVar.f30343b.e_) == null) {
            return;
        }
        vectorMap.clearRouteNameSegments();
    }

    public final boolean isNaviStateEnabled() {
        bg bgVar;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null) {
            return false;
        }
        return bgVar.x();
    }

    public final void moveToNavPosition(CameraUpdate cameraUpdate, LatLng latLng) {
        bg bgVar;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null) {
            return;
        }
        bgVar.a(cameraUpdate);
        if (latLng != null) {
            setNavCenter((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d));
        }
    }

    public final void onDestroy() {
        this.mapDestroyed = true;
    }

    public final void setNavCenter(int i16, int i17) {
        af afVar = this.viewControl;
        if (afVar == null) {
            return;
        }
        al alVar = afVar.f30296a;
        WeakReference<bu> weakReferenceC = alVar == null ? null : alVar.C();
        if (weakReferenceC != null) {
            bu buVar = weakReferenceC.get();
            if (buVar instanceof ud) {
                ((ud) buVar).getVectorMapDelegate().b(i16, i17);
            }
        }
    }

    public final void setNaviFixingProportion(float f16, float f17) {
        bg bgVar;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null || bgVar.f30343b == null) {
            return;
        }
        if (f16 < 0.0f) {
            f16 = 0.0f;
        } else if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        if (f17 < 0.0f) {
            f17 = 0.0f;
        } else if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        bgVar.f30343b.c((int) (bgVar.f30343b.Z * f16), (int) (bgVar.f30343b.f33596aa * f17));
        bgVar.f30343b.K = f16;
        bgVar.f30343b.L = f17;
    }

    public final void setNaviFixingProportion2D(float f16, float f17) {
        bg bgVar;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null || bgVar.f30343b == null) {
            return;
        }
        if (f16 < 0.0f) {
            f16 = 0.0f;
        } else if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        if (f17 < 0.0f) {
            f17 = 0.0f;
        } else if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        bgVar.f30343b.d((int) (bgVar.f30343b.Z * f16), (int) (bgVar.f30343b.f33596aa * f17));
        bgVar.f30343b.M = f16;
        bgVar.f30343b.N = f17;
    }

    public final void setNaviStateEnabled(boolean z16) {
        bg bgVar;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null) {
            return;
        }
        bgVar.h(z16);
    }

    public final void setOnCameraChangeListener(TencentMap.OnCameraChangeListener onCameraChangeListener) {
        bg bgVar;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null || bgVar.f30343b == null) {
            return;
        }
        bgVar.f30343b.C = onCameraChangeListener;
    }

    public final void setOptionalResourcePath(String str) {
        tr trVar;
        ne neVar;
        om omVar;
        if (this.mapDestroyed || (trVar = this.mVectorMapDelegate) == null || (neVar = trVar.f33689as) == null || (omVar = neVar.A) == null) {
            return;
        }
        omVar.a(str);
    }

    public final void animateToNaviPosition(LatLng latLng, float f16, float f17, float f18) {
        bg bgVar;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null) {
            return;
        }
        bgVar.a(latLng, f16, f17, f18, true);
    }

    public final void animateToNaviPosition(LatLng latLng, float f16, float f17, float f18, boolean z16) {
        bg bgVar;
        if (this.mapDestroyed || (bgVar = this.mapManager) == null) {
            return;
        }
        bgVar.a(latLng, f16, f17, f18, z16);
    }
}
