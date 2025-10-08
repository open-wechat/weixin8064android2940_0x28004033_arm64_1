package com.tencent.mapsdk.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mapsdk.core.MapDelegate;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.bl;
import com.tencent.mapsdk.internal.bn;
import com.tencent.mapsdk.internal.gl;
import com.tencent.mapsdk.internal.gn;
import com.tencent.mapsdk.internal.gn.AnonymousClass1;
import com.tencent.mapsdk.internal.gn.AnonymousClass2;
import com.tencent.mapsdk.internal.ko;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapContext;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import com.tencent.tencentmap.mapsdk.maps.model.MapViewType;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public abstract class bo<C extends bn, M extends bl> implements MapDelegate<C, M, bu> {

    /* renamed from: c */
    public WeakReference<bu> f30453c;

    /* renamed from: d */
    protected final Context f30454d;
    public C d_;

    /* renamed from: e */
    protected final TencentMapOptions f30455e;
    public M e_;

    /* renamed from: f */
    public final int f30456f;

    /* renamed from: g */
    private WeakReference<ViewGroup> f30457g;

    /* renamed from: h */
    private ko.c f30458h;

    /* renamed from: i */
    private final kz f30459i;

    public bo(Context context, TencentMapOptions tencentMapOptions, ViewGroup viewGroup) {
        int iHashCode = hashCode();
        this.f30456f = iHashCode;
        this.f30454d = context;
        this.f30457g = new WeakReference<>(viewGroup);
        this.f30455e = tencentMapOptions;
        if (this.f30458h == null) {
            this.f30458h = ko.a();
        }
        ko.b();
        ko.a(this.f30458h);
        kz kzVar = new kz(context, tencentMapOptions, iHashCode);
        this.f30459i = kzVar;
        LogUtil.a(iHashCode, kzVar);
        LogUtil.a(new kw(context, tencentMapOptions));
        lb.a(la.f31696aa, iHashCode);
        lb.a(la.C, iHashCode);
        if (tencentMapOptions != null) {
            lb.a(la.f31696aa, "options", tencentMapOptions, iHashCode);
        }
    }

    private static void ad() {
    }

    private M af() {
        return this.e_;
    }

    private C ag() {
        return this.d_;
    }

    private int ah() {
        return this.f30456f;
    }

    private void c(float f16) {
        bu buVar;
        WeakReference<bu> weakReference = this.f30453c;
        if (weakReference == null || (buVar = weakReference.get()) == null) {
            return;
        }
        buVar.a(f16);
    }

    public void Y() {
        C c16 = this.d_;
        if (c16 != null) {
            bn.b bVarF = c16.F();
            hn.a(c16.f30436a, bVarF.f30447a, bVarF.f30448b, bVarF.f30452f);
            gn gnVar = new gn(c16);
            c16.f30439d = gnVar;
            if (gnVar.f31054a == 0) {
                gnVar.a(gnVar.new AnonymousClass1(gnVar.new AnonymousClass2()));
            }
            gnVar.f31054a++;
            long jCurrentTimeMillis = System.currentTimeMillis();
            gn.e.a(gn.c.CREATE).f31089e = Long.valueOf(jCurrentTimeMillis);
            c16.f30440e = new hg(jCurrentTimeMillis);
            gn gnVar2 = c16.f30439d;
            String str = gnVar2.f31056c;
            String str2 = gnVar2.f31057d;
            String strM = hn.m();
            String str3 = gnVar2.f31058e;
            String strH = hn.h();
            String strD = hn.d();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(hn.j());
            c16.f30441f = new gm(new gl.b(str, str2, strM, str3, strH, strD, sb6.toString(), hn.k(), hn.n(), hn.c(), hn.g()));
            c16.C();
        }
    }

    public void Z() {
    }

    public final M a(C c16) {
        return (M) createMap(c16);
    }

    public abstract C a(Context context, TencentMapOptions tencentMapOptions);

    public void aa() {
    }

    public final MapViewType ab() {
        return this.d_.f30437b.getMapViewType();
    }

    public final ViewGroup ac() {
        WeakReference<ViewGroup> weakReference = this.f30457g;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.tencent.mapsdk.core.MapDelegate
    /* renamed from: b */
    public abstract M createMap(C c16);

    @Override // com.tencent.mapsdk.core.MapDelegate
    /* renamed from: b */
    public abstract bu createMapView(C c16, ViewGroup viewGroup);

    @Override // com.tencent.mapsdk.core.MapDelegate, com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public /* bridge */ /* synthetic */ TencentMap getMap() {
        return this.e_;
    }

    @Override // com.tencent.mapsdk.core.MapDelegate
    public /* bridge */ /* synthetic */ TencentMapContext getMapContext() {
        return this.d_;
    }

    @Override // com.tencent.mapsdk.core.MapDelegate
    public WeakReference<bu> getMapRenderView() {
        return this.f30453c;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public boolean isOpaque() {
        bu buVar;
        WeakReference<bu> weakReference = this.f30453c;
        if (weakReference == null || (buVar = weakReference.get()) == null) {
            return true;
        }
        return buVar.e();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public boolean isTouchable() {
        M m16 = this.e_;
        return m16 != null && m16.a();
    }

    public void m(boolean z16) {
        C c16 = this.d_;
        if (c16 != null) {
            c16.f30443h = z16;
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onCreated() {
        lb.a(la.O, this.f30456f);
        this.d_ = (C) a(this.f30454d, this.f30455e);
        Y();
        lb.c(la.O, this.f30456f);
        lb.a(la.P, this.f30456f);
        bu buVarCreateMapView = createMapView(this.d_, this.f30457g.get());
        View view = buVarCreateMapView.getView();
        view.setEnabled(true);
        view.setClickable(true);
        this.f30453c = new WeakReference<>(buVarCreateMapView);
        lb.c(la.P, this.f30456f);
        lb.a(la.N, this.f30456f);
        this.e_ = (M) createMap(this.d_);
        Z();
        this.e_.b(bn.B());
        aa();
        lb.c(la.N, this.f30456f);
        lb.c(la.C, this.f30456f);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onDestroy() throws Throwable {
        WeakReference<ViewGroup> weakReference = this.f30457g;
        if (weakReference != null) {
            ViewGroup viewGroup = weakReference.get();
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
            this.f30457g.clear();
            this.f30457g = null;
        }
        M m16 = this.e_;
        if (m16 != null) {
            m16.n();
        }
        C c16 = this.d_;
        if (c16 != null) {
            gn gnVar = c16.f30439d;
            hg hgVar = c16.f30440e;
            hgVar.f31183b = System.currentTimeMillis() - hgVar.f31182a;
            gnVar.a(hgVar, c16.f30441f);
            Bundle bundle = new Bundle();
            if (bundle.size() > 0) {
                Parcel parcelObtain = Parcel.obtain();
                bundle.writeToParcel(parcelObtain, 0);
                ks.a(ks.b(ks.f31624d, "map-context.cache"), parcelObtain.marshall());
                parcelObtain.recycle();
            }
            c16.D();
            BitmapDescriptorFactory.detachMapContext(c16);
            hn.r();
        }
        ko.c();
        ko.d();
        lb.c(la.f31695J, this.f30456f);
        lb.c(la.f31696aa, this.f30456f);
        kz kzVar = this.f30459i;
        if (kzVar != null && !kzVar.f31672d) {
            kzVar.f31672d = true;
            kzVar.f31671c = null;
            kzVar.f31673e = null;
            Handler handler = kz.f31664f;
            if (handler != null) {
                handler.sendEmptyMessage(-102);
            }
        }
        LogUtil.b(this.f30456f);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onPause() {
        C c16 = this.d_;
        if (c16 != null) {
            c16.y();
        }
        M m16 = this.e_;
        if (m16 != null) {
            m16.k();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onRestart() {
        M m16 = this.e_;
        if (m16 != null) {
            m16.l();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onResume() {
        C c16 = this.d_;
        if (c16 != null) {
            c16.z();
        }
        M m16 = this.e_;
        if (m16 != null) {
            m16.j();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        bu buVar;
        WeakReference<bu> weakReference = this.f30453c;
        if (weakReference == null || (buVar = weakReference.get()) == null) {
            return;
        }
        buVar.onSizeChanged(i16, i17, i18, i19);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onStart() {
        M m16 = this.e_;
        if (m16 != null) {
            m16.i();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onStop() {
        M m16 = this.e_;
        if (m16 != null) {
            m16.m();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onSurfaceChanged(Object obj, int i16, int i17) {
        bu buVar;
        WeakReference<bu> weakReference = this.f30453c;
        if (weakReference == null || (buVar = weakReference.get()) == null) {
            return;
        }
        buVar.a(obj, i16, i17);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void onUpdateOptions(TencentMapOptions tencentMapOptions) {
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void setOnTop(boolean z16) {
        M m16 = this.e_;
        if (m16 != null) {
            m16.a(z16);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.BaseMapView.MapViewProxy
    public void setOpaque(boolean z16) {
        WeakReference<bu> weakReference = this.f30453c;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f30453c.get().setMapOpaque(z16);
    }

    public final bu a(C c16, ViewGroup viewGroup) {
        return createMapView(c16, viewGroup);
    }
}
