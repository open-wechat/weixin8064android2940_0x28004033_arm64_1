package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.map.sdk.comps.offlinemap.OfflineMapComponent;
import com.tencent.mapsdk.core.MapDelegate;
import com.tencent.mapsdk.internal.fs;
import com.tencent.mapsdk.internal.gl;
import com.tencent.mapsdk.internal.gn;
import com.tencent.mapsdk.internal.gn.AnonymousClass1;
import com.tencent.mapsdk.internal.gn.AnonymousClass2;
import com.tencent.tencentmap.mapsdk.maps.TencentMapComponent;
import com.tencent.tencentmap.mapsdk.maps.TencentMapContext;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.TencentMapProtocol;
import com.tencent.tencentmap.mapsdk.maps.TencentMapResource;
import com.tencent.tencentmap.mapsdk.maps.TencentMapServiceProtocol;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import com.tencent.tencentmap.mapsdk.maps.model.MapViewType;
import com.tencent.tencentmap.mapsdk.maps.model.MyLocationStyle;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaSource;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public abstract class bn implements TencentMapContext {

    /* renamed from: i, reason: collision with root package name */
    private static final Map<Class<? extends TencentMapComponent.Component>, TencentMapComponent.Component> f30431i = new ConcurrentHashMap();

    /* renamed from: j, reason: collision with root package name */
    private static final Set<a> f30432j;

    /* renamed from: k, reason: collision with root package name */
    private static final String f30433k = "map-context.cache";

    /* renamed from: l, reason: collision with root package name */
    private static final String f30434l = "navi_marker_location.png";

    /* renamed from: m, reason: collision with root package name */
    private static final String f30435m = "color_texture_flat_style.png";

    /* renamed from: a, reason: collision with root package name */
    final Context f30436a;

    /* renamed from: b, reason: collision with root package name */
    public final TencentMapOptions f30437b;

    /* renamed from: c, reason: collision with root package name */
    public final bo f30438c;

    /* renamed from: d, reason: collision with root package name */
    gn f30439d;

    /* renamed from: e, reason: collision with root package name */
    public hg f30440e;

    /* renamed from: f, reason: collision with root package name */
    public gm f30441f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f30442g = false;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f30443h = true;

    /* renamed from: n, reason: collision with root package name */
    private mz f30444n;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        Class<? extends TencentMapComponent.Component> f30445a;

        /* renamed from: b, reason: collision with root package name */
        Class<? extends TencentMapComponent.Component> f30446b;

        public a(Class<? extends TencentMapComponent.Component> cls, Class<? extends TencentMapComponent.Component> cls2) {
            this.f30445a = cls;
            this.f30446b = cls2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                Class<? extends TencentMapComponent.Component> cls = this.f30445a;
                if (cls == null ? aVar.f30445a != null : !cls.equals(aVar.f30445a)) {
                    return false;
                }
                Class<? extends TencentMapComponent.Component> cls2 = this.f30446b;
                Class<? extends TencentMapComponent.Component> cls3 = aVar.f30446b;
                if (cls2 != null) {
                    return cls2.equals(cls3);
                }
                if (cls3 == null) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Class<? extends TencentMapComponent.Component> cls = this.f30445a;
            int iHashCode = (cls != null ? cls.hashCode() : 0) * 31;
            Class<? extends TencentMapComponent.Component> cls2 = this.f30446b;
            return iHashCode + (cls2 != null ? cls2.hashCode() : 0);
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public String f30447a;

        /* renamed from: c, reason: collision with root package name */
        public String f30449c;

        /* renamed from: d, reason: collision with root package name */
        public String f30450d;

        /* renamed from: f, reason: collision with root package name */
        String f30452f;

        /* renamed from: b, reason: collision with root package name */
        public String f30448b = hn.m();

        /* renamed from: e, reason: collision with root package name */
        String f30451e = hn.n();

        public b(TencentMapOptions tencentMapOptions) {
            this.f30452f = "undefined";
            this.f30447a = hn.a();
            if (tencentMapOptions != null) {
                if (!TextUtils.isEmpty(tencentMapOptions.getMapKey())) {
                    this.f30447a = tencentMapOptions.getMapKey();
                }
                if (!TextUtils.isEmpty(tencentMapOptions.getSubKey())) {
                    this.f30449c = tencentMapOptions.getSubKey();
                }
                if (!TextUtils.isEmpty(tencentMapOptions.getSubId())) {
                    this.f30450d = tencentMapOptions.getSubId();
                }
                this.f30452f = tencentMapOptions.getCustomUserId();
            }
        }

        private String d() {
            return this.f30447a;
        }

        private String e() {
            return this.f30448b;
        }

        private String f() {
            return this.f30449c;
        }

        private String g() {
            return this.f30450d;
        }

        private String h() {
            return this.f30451e;
        }

        private String i() {
            return this.f30452f;
        }

        private String j() {
            return this.f30447a + "-" + this.f30448b + "-" + this.f30449c + "-" + this.f30450d;
        }

        private String k() {
            return li.a(a());
        }

        public final String a() {
            return this.f30451e + "-" + this.f30447a + "-" + this.f30448b + "-" + this.f30449c + "-" + this.f30450d;
        }

        public final String b() {
            return TextUtils.isEmpty(this.f30449c) ? this.f30447a : this.f30449c;
        }

        public final String c() {
            return li.a(this.f30447a + "-" + this.f30448b + "-" + this.f30449c + "-" + this.f30450d);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        f30432j = hashSet;
        hashSet.add(new a(TencentMapProtocol.class, cp.class));
        hashSet.add(new a(OfflineMapComponent.class, ca.class));
    }

    public bn(Context context, TencentMapOptions tencentMapOptions, bo boVar) {
        this.f30436a = context.getApplicationContext();
        this.f30437b = tencentMapOptions;
        this.f30438c = boVar;
        BitmapDescriptorFactory.attachMapContext(this);
        mw.a(tencentMapOptions);
    }

    public static Bundle B() {
        byte[] bArrC;
        File file = new File(ks.f31624d, f30433k);
        if (!file.exists() || (bArrC = ks.c(file)) == null || bArrC.length <= 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArrC, 0, bArrC.length);
        Bundle bundle = new Bundle();
        bundle.readFromParcel(parcelObtain);
        ks.b(file);
        parcelObtain.recycle();
        return bundle;
    }

    private void a() {
        b bVarF = F();
        hn.a(this.f30436a, bVarF.f30447a, bVarF.f30448b, bVarF.f30452f);
        gn gnVar = new gn(this);
        this.f30439d = gnVar;
        if (gnVar.f31054a == 0) {
            gnVar.a(gnVar.new AnonymousClass1(gnVar.new AnonymousClass2()));
        }
        gnVar.f31054a++;
        long jCurrentTimeMillis = System.currentTimeMillis();
        gn.e.a(gn.c.CREATE).f31089e = Long.valueOf(jCurrentTimeMillis);
        this.f30440e = new hg(jCurrentTimeMillis);
        gn gnVar2 = this.f30439d;
        String str = gnVar2.f31056c;
        String str2 = gnVar2.f31057d;
        String strM = hn.m();
        String str3 = gnVar2.f31058e;
        String strH = hn.h();
        String strD = hn.d();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hn.j());
        this.f30441f = new gm(new gl.b(str, str2, strM, str3, strH, strD, sb6.toString(), hn.k(), hn.n(), hn.c(), hn.g()));
        C();
    }

    private void b() {
        gn gnVar = new gn(this);
        this.f30439d = gnVar;
        if (gnVar.f31054a == 0) {
            gnVar.a(gnVar.new AnonymousClass1(gnVar.new AnonymousClass2()));
        }
        gnVar.f31054a++;
        this.f30440e = gn.a(System.currentTimeMillis());
        gn gnVar2 = this.f30439d;
        String str = gnVar2.f31056c;
        String str2 = gnVar2.f31057d;
        String strM = hn.m();
        String str3 = gnVar2.f31058e;
        String strH = hn.h();
        String strD = hn.d();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hn.j());
        this.f30441f = new gm(new gl.b(str, str2, strM, str3, strH, strD, sb6.toString(), hn.k(), hn.n(), hn.c(), hn.g()));
    }

    private hg c() {
        return this.f30440e;
    }

    private gm e() {
        return this.f30441f;
    }

    private void f() throws Throwable {
        gn gnVar = this.f30439d;
        hg hgVar = this.f30440e;
        hgVar.f31183b = System.currentTimeMillis() - hgVar.f31182a;
        gnVar.a(hgVar, this.f30441f);
        Bundle bundle = new Bundle();
        if (bundle.size() > 0) {
            Parcel parcelObtain = Parcel.obtain();
            bundle.writeToParcel(parcelObtain, 0);
            ks.a(ks.b(ks.f31624d, f30433k), parcelObtain.marshall());
            parcelObtain.recycle();
        }
        D();
        BitmapDescriptorFactory.detachMapContext(this);
        hn.r();
    }

    private boolean g() {
        return this.f30442g;
    }

    private boolean h() {
        return this.f30443h;
    }

    private void i() throws Throwable {
        gn gnVar = this.f30439d;
        hg hgVar = this.f30440e;
        hgVar.f31183b = System.currentTimeMillis() - hgVar.f31182a;
        gnVar.a(hgVar, this.f30441f);
        Bundle bundle = new Bundle();
        if (bundle.size() > 0) {
            Parcel parcelObtain = Parcel.obtain();
            bundle.writeToParcel(parcelObtain, 0);
            ks.a(ks.b(ks.f31624d, f30433k), parcelObtain.marshall());
            parcelObtain.recycle();
        }
        D();
        BitmapDescriptorFactory.detachMapContext(this);
        hn.r();
    }

    private void j() {
        Iterator<Map.Entry<Class<? extends TencentMapComponent.Component>, TencentMapComponent.Component>> it = f30431i.entrySet().iterator();
        while (it.hasNext()) {
            TencentMapComponent.Component value = it.next().getValue();
            if (value instanceof bm) {
                ((bm) value).b(this);
            }
        }
    }

    private void k() {
        Iterator<Map.Entry<Class<? extends TencentMapComponent.Component>, TencentMapComponent.Component>> it = f30431i.entrySet().iterator();
        while (it.hasNext()) {
            TencentMapComponent.Component value = it.next().getValue();
            if (value instanceof bm) {
                ((bm) value).c(this);
            }
        }
    }

    private TencentMapProtocol l() {
        return (TencentMapProtocol) getMapComponent(TencentMapProtocol.class);
    }

    private TencentMapOptions m() {
        return this.f30437b;
    }

    private File n() {
        return E().c();
    }

    private OverSeaSource p() {
        return this.f30437b.getOverSeaSource();
    }

    private MapViewType q() {
        return this.f30437b.getMapViewType();
    }

    public Map<Class<? extends TencentMapComponent.Component>, Class<? extends TencentMapComponent.Component>> A() {
        return null;
    }

    public final void C() {
        Map<Class<? extends TencentMapComponent.Component>, Class<? extends TencentMapComponent.Component>> mapA = A();
        if (mapA != null) {
            for (Map.Entry<Class<? extends TencentMapComponent.Component>, Class<? extends TencentMapComponent.Component>> entry : mapA.entrySet()) {
                f30432j.add(new a(entry.getKey(), entry.getValue()));
            }
        }
        for (a aVar : f30432j) {
            Class<? extends TencentMapComponent.Component> cls = aVar.f30445a;
            Map<Class<? extends TencentMapComponent.Component>, TencentMapComponent.Component> map = f30431i;
            TencentMapComponent.Component component = map.get(cls);
            Class<? extends TencentMapComponent.Component> cls2 = aVar.f30446b;
            if (component == null && cls2 != null && cls.isAssignableFrom(cls2)) {
                component = (TencentMapComponent.Component) hp.a(cls2, new Object[0]);
                if (component instanceof bm) {
                    ((bm) component).a(getContext());
                }
                map.put(cls, component);
            }
            if (component instanceof bm) {
                ((bm) component).a(this);
            }
        }
    }

    public final void D() {
        for (Map.Entry<Class<? extends TencentMapComponent.Component>, TencentMapComponent.Component> entry : f30431i.entrySet()) {
            TencentMapComponent.Component value = entry.getValue();
            if (value instanceof bm) {
                bm bmVar = (bm) value;
                bmVar.d(this);
                if (bmVar.f30429a.size() == 0) {
                    f30431i.remove(entry.getKey());
                    bmVar.b_();
                }
            }
        }
    }

    public final mz E() {
        if (this.f30444n == null) {
            this.f30444n = mz.a(this.f30436a, this.f30437b);
        }
        return this.f30444n;
    }

    public final b F() {
        return new b(this.f30437b);
    }

    public abstract String G();

    public abstract String H();

    public abstract String I();

    public abstract bs J();

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapResource
    public BitmapDescriptor createBitmapDescriptor(int i16, int i17) {
        fs fsVar = new fs(getContext(), i17);
        fsVar.f30874a = i16;
        return new BitmapDescriptor(fsVar);
    }

    public final MapDelegate d() {
        return this.f30438c;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapContext
    public final Context getContext() {
        return this.f30436a;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapResource
    public MyLocationStyle getDefaultMyLocationStyle() {
        MyLocationStyle myLocationStyle = new MyLocationStyle();
        myLocationStyle.icon(createBitmapDescriptor(f30434l, 2));
        return myLocationStyle;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapContext
    public TencentMapComponent getMapComponent() {
        return this;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapContext
    public TencentMapResource getMapResource() {
        return this;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapComponent
    public TencentMapServiceProtocol getMapServiceProtocol() {
        return (TencentMapServiceProtocol) getMapComponent(TencentMapProtocol.class);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapResource
    public int getScreenPixels() {
        return hn.f();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapResource
    public Typeface getTypeface() {
        return this.f30437b.getTypeface();
    }

    public abstract boolean o();

    public final cr w() {
        TencentMapProtocol tencentMapProtocolL = l();
        return tencentMapProtocolL instanceof cp ? ((cp) tencentMapProtocolL).e().f30570b : cp.f();
    }

    public abstract void x();

    public final void y() {
        Iterator<Map.Entry<Class<? extends TencentMapComponent.Component>, TencentMapComponent.Component>> it = f30431i.entrySet().iterator();
        while (it.hasNext()) {
            TencentMapComponent.Component value = it.next().getValue();
            if (value instanceof bm) {
                ((bm) value).b(this);
            }
        }
    }

    public final void z() {
        Iterator<Map.Entry<Class<? extends TencentMapComponent.Component>, TencentMapComponent.Component>> it = f30431i.entrySet().iterator();
        while (it.hasNext()) {
            TencentMapComponent.Component value = it.next().getValue();
            if (value instanceof bm) {
                ((bm) value).c(this);
            }
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapComponent
    public <T extends TencentMapComponent.Component> T getMapComponent(Class<T> cls) {
        T t16 = (T) f30431i.get(cls);
        if (t16 instanceof bm) {
            ((bm) t16).a(this, null);
        }
        return t16;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapResource
    public BitmapDescriptor createBitmapDescriptor(String str, int i16) {
        fs fsVar = new fs(getContext(), i16);
        if (i16 == 2) {
            fsVar.f30875b = str;
            return new BitmapDescriptor(fsVar);
        }
        if (i16 == 3) {
            fsVar.f30876c = str;
            return new BitmapDescriptor(fsVar);
        }
        if (i16 == 4) {
            fsVar.f30877d = str;
            return new BitmapDescriptor(fsVar);
        }
        if (i16 != 8) {
            return null;
        }
        fsVar.f30879f = str;
        return new BitmapDescriptor(fsVar);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapResource
    public BitmapDescriptor createBitmapDescriptor(float f16, int i16) {
        fs fsVar = new fs(getContext(), i16);
        fsVar.f30878e = f16;
        return new BitmapDescriptor(fsVar);
    }

    private void b(boolean z16) {
        this.f30443h = z16;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapResource
    public BitmapDescriptor createBitmapDescriptor(Parcelable parcelable, int i16) {
        fs fsVar = new fs(getContext(), i16);
        if (i16 == 9) {
            if (!(parcelable instanceof fs.a)) {
                return null;
            }
            fsVar.f30880g = (fs.a) parcelable;
            return new BitmapDescriptor(fsVar);
        }
        if (i16 == 7 && (parcelable instanceof Bitmap)) {
            return new BitmapDescriptor(fsVar.a((Bitmap) parcelable));
        }
        return null;
    }

    private void a(boolean z16) {
        this.f30442g = z16;
    }

    private static void a(Bundle bundle) throws Throwable {
        if (bundle.size() > 0) {
            Parcel parcelObtain = Parcel.obtain();
            bundle.writeToParcel(parcelObtain, 0);
            ks.a(ks.b(ks.f31624d, f30433k), parcelObtain.marshall());
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapResource
    public BitmapDescriptor createBitmapDescriptor(Bitmap bitmap, int i16) {
        return new BitmapDescriptor(new fs(getContext(), i16).a(bitmap));
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapResource
    public BitmapDescriptor createBitmapDescriptor(Bitmap[] bitmapArr, int i16) throws Throwable {
        fs fsVar = new fs(getContext(), i16);
        fsVar.f30881h = bitmapArr;
        fsVar.getBitmap(fsVar.f30882i);
        return new BitmapDescriptor(fsVar);
    }

    private <T extends TencentMapComponent.Component> T a(Class<T> cls) {
        T t16 = (T) f30431i.get(cls);
        if (t16 instanceof bm) {
            ((bm) t16).a(this, null);
        }
        return t16;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMapResource
    public BitmapDescriptor createBitmapDescriptor(int i16) {
        fs fsVar = new fs(getContext(), i16);
        if (i16 == 5) {
            return new BitmapDescriptor(fsVar);
        }
        return null;
    }
}
