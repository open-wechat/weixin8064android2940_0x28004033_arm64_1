package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import com.tencent.map.lib.models.CircleInfo;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass68;
import com.tencent.mapsdk.internal.tk.AnonymousClass79;
import com.tencent.mapsdk.internal.tk.AnonymousClass90;
import com.tencent.tencentmap.mapsdk.maps.model.CircleOptions;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class pm extends po<ah> implements ah, or {

    /* renamed from: b, reason: collision with root package name */
    private static final int f32081b = 128;

    /* renamed from: d, reason: collision with root package name */
    private GeoPoint f32082d;

    /* renamed from: p, reason: collision with root package name */
    private double f32083p;

    /* renamed from: q, reason: collision with root package name */
    private float f32084q;

    /* renamed from: r, reason: collision with root package name */
    private int f32085r;

    /* renamed from: s, reason: collision with root package name */
    private final ArrayList<Integer> f32086s;

    /* renamed from: t, reason: collision with root package name */
    private CircleOptions f32087t;

    /* renamed from: u, reason: collision with root package name */
    private final CircleInfo f32088u;

    /* renamed from: v, reason: collision with root package name */
    private final ne f32089v;

    public pm(az azVar) {
        super(azVar);
        this.f32082d = new GeoPoint(39909230, 116397428);
        this.f32083p = 0.0d;
        this.f32084q = 1000.0f;
        this.f32085r = 0;
        this.f32086s = new ArrayList<>();
        this.f32088u = new CircleInfo();
        this.f32089v = azVar.b();
    }

    private double d() {
        return this.f32084q;
    }

    private void e() {
        if (a() == -1) {
            tk tkVar = this.f32089v.f31947i;
            this.f32114m = ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass68>) tkVar.new AnonymousClass68(this.f32088u), (tk.AnonymousClass68) (-1))).intValue();
        } else if (v()) {
            tk tkVar2 = this.f32089v.f31947i;
            int iA = a();
            CircleInfo circleInfo = this.f32088u;
            if (tkVar2.f33082e != 0 && circleInfo != null) {
                tkVar2.a(tkVar2.new AnonymousClass79(iA, circleInfo));
            }
            this.f32089v.f31963y = true;
        }
    }

    private ah f() {
        return this;
    }

    public final void a(CircleOptions circleOptions) {
        if (circleOptions == null) {
            return;
        }
        this.f32087t = circleOptions;
        LatLng center = circleOptions.getCenter();
        if (center != null) {
            a(GeoPoint.from(center));
        }
        setRadius(circleOptions.getRadius());
        setStrokeWidth(circleOptions.getStrokeWidth());
        setStrokeColor(circleOptions.getStrokeColor());
        setFillColor(circleOptions.getFillColor());
        setZIndex(circleOptions.getZIndex());
        setVisible(circleOptions.isVisible());
        setLevel(circleOptions.getLevel());
        a(circleOptions.getBorderType().ordinal());
        a(circleOptions.getPattern());
        this.f32087t = circleOptions;
        w();
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable
    /* renamed from: b */
    public final Rect getBound(ey eyVar) {
        double dA = a(this.f32083p, this.f32082d.getLatitudeE6() / 1000000.0d);
        gc gcVarA = a(new LatLng(this.f32082d.getLatitudeE6() / 1000000.0d, this.f32082d.getLongitudeE6() / 1000000.0d));
        gc gcVar = new gc(gcVarA.f31003c - dA, gcVarA.f31002b + dA);
        gc gcVar2 = new gc(gcVarA.f31003c + dA, gcVarA.f31002b - dA);
        LatLng latLngA = a(gcVar);
        LatLng latLngA2 = a(gcVar2);
        Rect rect = new Rect();
        rect.left = (int) (latLngA.longitude * 1000000.0d);
        rect.top = (int) (latLngA.latitude * 1000000.0d);
        rect.right = (int) (latLngA2.longitude * 1000000.0d);
        rect.bottom = (int) (latLngA2.latitude * 1000000.0d);
        return rect;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Circle
    public final boolean contains(LatLng latLng) {
        LatLng center = getCenter();
        double d16 = center.longitude * 0.01745329251994329d;
        double d17 = center.latitude * 0.01745329251994329d;
        double d18 = latLng.longitude * 0.01745329251994329d;
        double d19 = latLng.latitude * 0.01745329251994329d;
        double dSin = Math.sin(d16);
        double dSin2 = Math.sin(d17);
        double dCos = Math.cos(d16);
        double dCos2 = Math.cos(d17);
        double dSin3 = Math.sin(d18);
        double dSin4 = Math.sin(d19);
        double dCos3 = Math.cos(d18);
        double dCos4 = Math.cos(d19);
        double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
        double d26 = dCos3 * dCos4;
        double d27 = dCos4 * dSin3;
        double d28 = dArr[0];
        double d29 = (d28 - d26) * (d28 - d26);
        double d36 = dArr[1];
        double d37 = d29 + ((d36 - d27) * (d36 - d27));
        double d38 = dArr[2];
        return Math.asin(Math.sqrt(d37 + ((d38 - dSin4) * (d38 - dSin4))) / 2.0d) * 1.27420015798544E7d < getRadius();
    }

    @Override // com.tencent.mapsdk.internal.au
    public final /* bridge */ /* synthetic */ ao f_() {
        return this;
    }

    @Override // com.tencent.mapsdk.internal.or
    public final boolean g_() {
        return false;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Circle
    public final LatLng getCenter() {
        GeoPoint geoPoint = this.f32082d;
        if (geoPoint != null) {
            return geoPoint.toLatLng();
        }
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Circle
    public final double getRadius() {
        return this.f32083p;
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void h_() {
        ne neVar;
        if (a() == -1 || (neVar = this.f32089v) == null) {
            return;
        }
        tk tkVar = neVar.f31947i;
        int iA = a();
        if (tkVar.f33082e != 0 && iA >= 0 && tkVar.f33087j != null) {
            tkVar.a(tkVar.new AnonymousClass90(iA));
        }
        this.f32114m = -1;
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void j_() {
        if (this.f32089v == null) {
            return;
        }
        p();
        if (a() == -1) {
            tk tkVar = this.f32089v.f31947i;
            this.f32114m = ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass68>) tkVar.new AnonymousClass68(this.f32088u), (tk.AnonymousClass68) (-1))).intValue();
        } else if (v()) {
            tk tkVar2 = this.f32089v.f31947i;
            int iA = a();
            CircleInfo circleInfo = this.f32088u;
            if (tkVar2.f33082e != 0 && circleInfo != null) {
                tkVar2.a(tkVar2.new AnonymousClass79(iA, circleInfo));
            }
            this.f32089v.f31963y = true;
        }
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Tappable
    public final boolean onTap(float f16, float f17) {
        ne neVar;
        if (this.f32082d != null && (neVar = this.f32089v) != null) {
            GeoPoint geoPointA = neVar.f31954p.a(new fu(f16, f17));
            if (Math.hypot(geoPointA.getLatitudeE6() - this.f32082d.getLatitudeE6(), geoPointA.getLongitudeE6() - this.f32082d.getLongitudeE6()) <= this.f32084q) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.ev
    public final void p() {
        GeoPoint geoPoint;
        if ((a() > 0 && !v()) || this.f32089v == null || (geoPoint = this.f32082d) == null) {
            return;
        }
        double d16 = this.f32083p;
        if (d16 <= 0.0d) {
            return;
        }
        CircleInfo circleInfo = this.f32088u;
        circleInfo.zIndex = (int) this.f32109h;
        circleInfo.borderColor = this.f32108g;
        circleInfo.borderWidth = this.f32106e;
        circleInfo.fillColor = this.f32107f;
        circleInfo.radius = (float) d16;
        circleInfo.centerX = geoPoint.getLongitudeE6();
        this.f32088u.centerY = this.f32082d.getLatitudeE6();
        CircleInfo circleInfo2 = this.f32088u;
        circleInfo2.isVisible = this.f32110i;
        circleInfo2.level = this.f32113l;
        circleInfo2.borderType = this.f32085r;
        circleInfo2.patterns = new int[this.f32086s.size()];
        for (int i16 = 0; i16 < this.f32086s.size(); i16++) {
            this.f32088u.patterns[i16] = this.f32086s.get(i16).intValue();
        }
        w();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Circle
    public final void setCenter(LatLng latLng) {
        a(GeoPoint.from(latLng));
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Circle
    public final void setOptions(CircleOptions circleOptions) {
        a(circleOptions);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Circle
    public final void setRadius(double d16) {
        if (d16 < 0.0d) {
            return;
        }
        if (d16 == 0.0d) {
            d16 = 1.0E-10d;
        }
        CircleOptions circleOptions = this.f32087t;
        if (circleOptions == null || circleOptions.getCenter() == null) {
            return;
        }
        this.f32083p = d16;
        this.f32084q = (float) hn.a(d16, this.f32087t.getCenter().latitude);
        w();
    }

    private void a(GeoPoint geoPoint) {
        if (geoPoint == null) {
            return;
        }
        GeoPoint geoPoint2 = this.f32082d;
        if (geoPoint2 == null) {
            this.f32082d = new GeoPoint(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6());
        } else {
            geoPoint2.setLatitudeE6(geoPoint.getLatitudeE6());
            this.f32082d.setLongitudeE6(geoPoint.getLongitudeE6());
        }
        w();
    }

    private void a(int i16) {
        this.f32085r = i16;
        w();
    }

    private void a(List<Integer> list) {
        if (list == null || list.size() != 2) {
            return;
        }
        this.f32086s.clear();
        this.f32086s.addAll(list);
        w();
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable
    /* renamed from: a */
    public final Rect getScreenBound(ey eyVar) {
        Rect bound = getBound(eyVar);
        int i16 = bound.left;
        int i17 = bound.right;
        int i18 = bound.top;
        int i19 = bound.bottom;
        GeoPoint geoPoint = new GeoPoint(i18, i16);
        GeoPoint geoPoint2 = new GeoPoint(i19, i16);
        GeoPoint geoPoint3 = new GeoPoint(i19, i17);
        GeoPoint geoPoint4 = new GeoPoint(i18, i17);
        fu fuVarA = eyVar.a(geoPoint);
        fu fuVarA2 = eyVar.a(geoPoint2);
        fu fuVarA3 = eyVar.a(geoPoint3);
        fu fuVarA4 = eyVar.a(geoPoint4);
        return new Rect((int) Math.min(Math.min(fuVarA.f30905a, fuVarA2.f30905a), Math.min(fuVarA3.f30905a, fuVarA4.f30905a)), (int) Math.min(Math.min(fuVarA.f30906b, fuVarA2.f30906b), Math.min(fuVarA3.f30906b, fuVarA4.f30906b)), (int) Math.max(Math.max(fuVarA.f30905a, fuVarA2.f30905a), Math.max(fuVarA3.f30905a, fuVarA4.f30905a)), (int) Math.max(Math.max(fuVarA.f30906b, fuVarA2.f30906b), Math.max(fuVarA3.f30906b, fuVarA4.f30906b)));
    }

    private static double a(double d16, double d17) {
        return d16 / Math.cos((d17 * 3.141592653589793d) / 180.0d);
    }

    private static gc a(LatLng latLng) {
        return new gc((latLng.longitude * 2.003750834E7d) / 180.0d, ((Math.log(Math.tan(((latLng.latitude + 90.0d) * 3.141592653589793d) / 360.0d)) / 0.017453292519943295d) * 2.003750834E7d) / 180.0d);
    }

    private static LatLng a(gc gcVar) {
        return new LatLng((float) (((Math.atan(Math.exp((((float) ((gcVar.f31002b * 180.0d) / 2.003750834E7d)) * 3.141592653589793d) / 180.0d)) * 2.0d) - 1.5707963267948966d) * 57.29577951308232d), (float) ((gcVar.f31003c * 180.0d) / 2.003750834E7d));
    }
}
