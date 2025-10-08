package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import android.util.Pair;
import com.tencent.map.tools.IndexCallback;
import com.tencent.tencentmap.mapsdk.maps.model.ArcOptions;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.Polyline;
import com.tencent.tencentmap.mapsdk.maps.model.PolylineOptions;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class pl extends po<ag> implements ag {

    /* renamed from: b, reason: collision with root package name */
    aq f32067b;

    /* renamed from: d, reason: collision with root package name */
    private final ne f32068d;

    /* renamed from: p, reason: collision with root package name */
    private LatLng f32069p;

    /* renamed from: q, reason: collision with root package name */
    private LatLng f32070q;

    /* renamed from: r, reason: collision with root package name */
    private LatLng f32071r;

    /* renamed from: s, reason: collision with root package name */
    private float f32072s;

    /* renamed from: t, reason: collision with root package name */
    private LatLng f32073t;

    /* renamed from: u, reason: collision with root package name */
    private double f32074u;

    /* renamed from: v, reason: collision with root package name */
    private double f32075v;

    /* renamed from: w, reason: collision with root package name */
    private int f32076w;

    /* renamed from: x, reason: collision with root package name */
    private float f32077x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f32078y;

    public pl(ArcOptions arcOptions, az azVar) {
        super(azVar);
        this.f32076w = -16776961;
        this.f32077x = 10.0f;
        ne neVarB = azVar.b();
        this.f32068d = neVarB;
        if (neVarB == null || arcOptions == null) {
            return;
        }
        LatLng startLatLng = arcOptions.getStartLatLng();
        LatLng passLatLng = arcOptions.getPassLatLng();
        LatLng endLatLng = arcOptions.getEndLatLng();
        float angle = arcOptions.getAngle() >= 0.0f ? arcOptions.getAngle() % 360.0f : (arcOptions.getAngle() % 360.0f) + 360.0f;
        if (startLatLng == null || endLatLng == null || startLatLng.equals(endLatLng)) {
            return;
        }
        if (passLatLng == null && (angle == 0.0f || angle == 180.0f)) {
            return;
        }
        if (passLatLng == null || !(passLatLng.equals(startLatLng) || passLatLng.equals(endLatLng))) {
            if (this.f32069p != startLatLng) {
                this.f32069p = startLatLng;
                w();
            }
            if (this.f32070q != endLatLng) {
                this.f32070q = endLatLng;
                w();
            }
            if (this.f32071r != passLatLng) {
                this.f32071r = passLatLng;
                w();
            }
            if (this.f32072s != angle) {
                this.f32072s = angle;
                w();
            }
            setColor(arcOptions.getColor());
            setWidth(arcOptions.getWidth());
            setStrokeWidth(arcOptions.getStrokeWidth());
            setStrokeColor(arcOptions.getStrokeColor());
            this.f32078y = arcOptions.isShowArrow();
            if (v()) {
                e();
            }
        }
    }

    private void b(LatLng latLng) {
        if (this.f32070q != latLng) {
            this.f32070q = latLng;
            w();
        }
    }

    private void c(LatLng latLng) {
        if (this.f32071r != latLng) {
            this.f32071r = latLng;
            w();
        }
    }

    private ag d() {
        return this;
    }

    private void e() {
        double dA;
        boolean z16;
        LatLng latLng = this.f32069p;
        LatLng latLng2 = this.f32071r;
        LatLng latLng3 = this.f32070q;
        float f16 = this.f32072s;
        gc gcVarB = this.f32068d.f31954p.b(latLng);
        gc gcVarB2 = this.f32068d.f31954p.b(latLng3);
        gc gcVar = new gc(0.0d, 0.0d);
        if (f16 == 0.0f) {
            gc gcVarB3 = this.f32068d.f31954p.b(latLng2);
            double dA2 = li.a(gcVarB, gcVarB3, gcVarB2, gcVar);
            z16 = li.a(gcVarB.x(), gcVarB.y(), gcVarB2.x(), gcVarB2.y(), gcVarB3.x(), gcVarB3.y()) > 0.0d;
            dA = dA2;
        } else {
            boolean z17 = f16 < 180.0f;
            if (f16 > 180.0f) {
                f16 = 360.0f - f16;
            }
            dA = li.a(gcVarB, gcVarB2, f16 * 2.0f, z17, gcVar);
            z16 = z17;
        }
        this.f32073t = this.f32068d.f31954p.a(gcVar);
        this.f32074u = li.b(gcVarB, gcVarB2, gcVar);
        this.f32075v = li.a(gcVarB, gcVar);
        final LatLng[] latLngArr = new LatLng[v2helper.VOIP_ENC_HEIGHT_LV1];
        li.a(gcVar, dA, gcVarB, gcVarB2, z16, new IndexCallback<Pair<Double, Double>>() { // from class: com.tencent.mapsdk.internal.pl.1
            private void a(int i16, Pair<Double, Double> pair) {
                latLngArr[i16] = pl.this.f32068d.f31954p.a(new gc(((Double) pair.first).doubleValue(), ((Double) pair.second).doubleValue()));
            }

            @Override // com.tencent.map.tools.IndexCallback
            public final /* synthetic */ void callback(int i16, Pair<Double, Double> pair) {
                Pair<Double, Double> pair2 = pair;
                latLngArr[i16] = pl.this.f32068d.f31954p.a(new gc(((Double) pair2.first).doubleValue(), ((Double) pair2.second).doubleValue()));
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f32069p);
        for (int i16 = 0; i16 < 360; i16++) {
            LatLng latLng4 = latLngArr[i16];
            if (latLng4 != null) {
                arrayList.add(latLng4);
            }
        }
        arrayList.add(this.f32070q);
        aq aqVar = this.f32067b;
        if (aqVar != null) {
            aqVar.remove();
        }
        Polyline polylineA = this.f32068d.a(new PolylineOptions().addAll(arrayList).color(this.f32076w).width(this.f32077x).borderWidth(getStrokeWidth()).borderColor(getStrokeColor()).zIndex(getZIndex()).level(getLevel()).arrow(this.f32078y).lineCap(true));
        if (polylineA instanceof ax) {
            this.f32067b = ((ax) polylineA).f30312j;
        }
        this.f32068d.f31963y = true;
    }

    @Override // com.tencent.mapsdk.internal.au
    public final /* bridge */ /* synthetic */ ao f_() {
        return this;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Arc
    public final LatLng getCenter() {
        return this.f32073t;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Colorable
    public final int getColor() {
        return this.f32076w;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Arc
    public final double getLength() {
        return this.f32074u;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Arc
    public final double getRadius() {
        return this.f32075v;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Widthable
    public final float getWidth() {
        return this.f32077x;
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void h_() {
        super.h_();
        aq aqVar = this.f32067b;
        if (aqVar != null) {
            aqVar.remove();
            this.f32067b = null;
        }
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void j_() {
        if (this.f32068d == null || this.f32067b == null) {
            return;
        }
        if (!isVisible()) {
            this.f32067b.remove();
            return;
        }
        if (v()) {
            e();
            aq aqVar = this.f32067b;
            if (aqVar instanceof ev) {
                ev evVar = (ev) aqVar;
                if (a() == -1) {
                    this.f32114m = evVar.a();
                } else {
                    evVar.p();
                }
            }
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Colorable
    public final void setColor(int i16) {
        if (this.f32076w != i16) {
            this.f32076w = i16;
            w();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Widthable
    public final void setWidth(float f16) {
        if (this.f32077x != f16) {
            this.f32077x = f16;
            w();
        }
    }

    private void a(LatLng latLng) {
        if (this.f32069p != latLng) {
            this.f32069p = latLng;
            w();
        }
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable
    /* renamed from: b */
    public final Rect getBound(ey eyVar) {
        LatLng latLng = this.f32073t;
        if (latLng != null) {
            gc gcVarB = eyVar.b(latLng);
            double d16 = gcVarB.f31003c;
            double d17 = this.f32075v;
            gc gcVar = new gc(d16 - d17, gcVarB.f31002b - d17);
            double d18 = gcVarB.f31003c;
            double d19 = this.f32075v;
            gc gcVar2 = new gc(d18 + d19, gcVarB.f31002b + d19);
            LatLng latLngA = eyVar.a(gcVar);
            LatLng latLngA2 = eyVar.a(gcVar2);
            Rect rect = new Rect();
            rect.left = (int) (latLngA.longitude * 1000000.0d);
            rect.top = (int) (latLngA.latitude * 1000000.0d);
            rect.right = (int) (latLngA2.longitude * 1000000.0d);
            rect.bottom = (int) (latLngA2.latitude * 1000000.0d);
            return rect;
        }
        return super.getBound(eyVar);
    }

    private void a(float f16) {
        if (this.f32072s != f16) {
            this.f32072s = f16;
            w();
        }
    }

    @Override // com.tencent.mapsdk.internal.ag
    public final void a(ArcOptions arcOptions) {
        if (this.f32068d == null || arcOptions == null) {
            return;
        }
        LatLng startLatLng = arcOptions.getStartLatLng();
        LatLng passLatLng = arcOptions.getPassLatLng();
        LatLng endLatLng = arcOptions.getEndLatLng();
        float angle = arcOptions.getAngle() >= 0.0f ? arcOptions.getAngle() % 360.0f : (arcOptions.getAngle() % 360.0f) + 360.0f;
        if (startLatLng == null || endLatLng == null || startLatLng.equals(endLatLng)) {
            return;
        }
        if (passLatLng == null && (angle == 0.0f || angle == 180.0f)) {
            return;
        }
        if (passLatLng == null || !(passLatLng.equals(startLatLng) || passLatLng.equals(endLatLng))) {
            if (this.f32069p != startLatLng) {
                this.f32069p = startLatLng;
                w();
            }
            if (this.f32070q != endLatLng) {
                this.f32070q = endLatLng;
                w();
            }
            if (this.f32071r != passLatLng) {
                this.f32071r = passLatLng;
                w();
            }
            if (this.f32072s != angle) {
                this.f32072s = angle;
                w();
            }
            setColor(arcOptions.getColor());
            setWidth(arcOptions.getWidth());
            setStrokeWidth(arcOptions.getStrokeWidth());
            setStrokeColor(arcOptions.getStrokeColor());
            this.f32078y = arcOptions.isShowArrow();
            if (v()) {
                e();
            }
        }
    }

    private void a(boolean z16) {
        this.f32078y = z16;
    }
}
