package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.lib.models.PolygonInfo;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Coordinate;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.PolygonOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public final class pq extends po<ap> implements ap, fm {
    private static final double M = 1.0E-10d;

    /* renamed from: d, reason: collision with root package name */
    private static final int f32145d = 180;

    /* renamed from: p, reason: collision with root package name */
    private static final int f32146p = 1;
    private String A;
    private GeoPoint B;
    private Rect C;
    private GeoPoint[] D;
    private boolean E;
    private boolean F;
    private ArrayList<qx> G;
    private ArrayList<qx> H;
    private PolygonOptions I;

    /* renamed from: J, reason: collision with root package name */
    private ne f32147J;
    private String K;
    private BitmapDescriptor L;

    /* renamed from: b, reason: collision with root package name */
    final PolygonInfo f32148b;

    /* renamed from: q, reason: collision with root package name */
    private List<GeoPoint> f32149q;

    /* renamed from: r, reason: collision with root package name */
    private List<LatLng> f32150r;

    /* renamed from: s, reason: collision with root package name */
    private List<List<LatLng>> f32151s;

    /* renamed from: t, reason: collision with root package name */
    private gc[] f32152t;

    /* renamed from: u, reason: collision with root package name */
    private GeoPoint f32153u;

    /* renamed from: v, reason: collision with root package name */
    private Rect f32154v;

    /* renamed from: w, reason: collision with root package name */
    private Rect f32155w;

    /* renamed from: x, reason: collision with root package name */
    private qx f32156x;

    /* renamed from: y, reason: collision with root package name */
    private final byte[] f32157y;

    /* renamed from: z, reason: collision with root package name */
    private b f32158z;

    public class a {

        /* renamed from: a, reason: collision with root package name */
        LatLng[] f32159a;

        public a(LatLng latLng, LatLng latLng2) {
            this.f32159a = new LatLng[]{latLng, latLng2};
        }

        public final String toString() {
            return this.f32159a[0].toString() + "    " + this.f32159a[1].toString();
        }
    }

    public pq(az azVar, PolygonOptions polygonOptions) {
        super(azVar);
        this.f32149q = new CopyOnWriteArrayList();
        this.f32157y = new byte[0];
        this.f32158z = new b((byte) 0);
        this.B = new GeoPoint();
        this.C = new Rect();
        this.E = false;
        this.F = false;
        PolygonInfo polygonInfo = new PolygonInfo();
        this.f32148b = polygonInfo;
        polygonInfo.polygonId = -1;
        this.I = polygonOptions;
        this.f32147J = azVar.b();
        if (polygonOptions != null && !hr.a(this.K)) {
            this.f32147J.f31949k.a(this);
        }
        a(polygonOptions);
    }

    private static double a(double d16, double d17, double d18, double d19, double d26, double d27) {
        return ((d18 - d16) * (d27 - d17)) - ((d26 - d16) * (d19 - d17));
    }

    private void e() {
        PolygonInfo polygonInfo = this.f32148b;
        if (-1 == polygonInfo.polygonId) {
            polygonInfo.polygonId = this.f32147J.a(polygonInfo);
        } else if (v()) {
            this.f32147J.b(this.f32148b);
        }
    }

    private Rect f() {
        Rect rect = this.f32154v;
        if (rect != null) {
            return rect;
        }
        List<GeoPoint> list = this.f32149q;
        if (list == null || list.isEmpty() || this.f32149q.size() < 3) {
            return null;
        }
        GeoPoint geoPoint = this.f32149q.get(0);
        int latitudeE6 = geoPoint.getLatitudeE6();
        int longitudeE6 = geoPoint.getLongitudeE6();
        int size = this.f32149q.size();
        int iMin = latitudeE6;
        int iMax = longitudeE6;
        int iMax2 = iMin;
        for (int i16 = 1; i16 < size; i16++) {
            GeoPoint geoPoint2 = this.f32149q.get(i16);
            int latitudeE62 = geoPoint2.getLatitudeE6();
            int longitudeE62 = geoPoint2.getLongitudeE6();
            longitudeE6 = Math.min(longitudeE6, longitudeE62);
            iMax = Math.max(iMax, longitudeE62);
            iMax2 = Math.max(iMax2, latitudeE62);
            iMin = Math.min(iMin, latitudeE62);
        }
        Rect rect2 = new Rect(longitudeE6, iMax2, iMax, iMin);
        this.f32154v = rect2;
        return rect2;
    }

    private Rect g() {
        Rect rect = this.f32155w;
        if (rect != null) {
            return rect;
        }
        List<GeoPoint> list = this.f32149q;
        if (list == null || list.isEmpty() || this.f32149q.size() < 3) {
            return null;
        }
        gc gcVarB = this.f32147J.f31954p.b(this.f32149q.get(0).toLatLng());
        int iX = (int) gcVarB.x();
        int iX2 = (int) gcVarB.x();
        int iY = (int) gcVarB.y();
        int iY2 = (int) gcVarB.y();
        int size = this.f32149q.size();
        for (int i16 = 1; i16 < size; i16++) {
            gc gcVarB2 = this.f32147J.f31954p.b(this.f32149q.get(i16).toLatLng());
            iX = (int) Math.min(iX, gcVarB2.x());
            iX2 = (int) Math.max(iX2, gcVarB2.x());
            iY = (int) Math.min(iY, gcVarB2.y());
            iY2 = (int) Math.max(iY2, gcVarB2.y());
        }
        Rect rect2 = new Rect(iX, iY, iX2, iY2);
        this.f32155w = rect2;
        return rect2;
    }

    private ap h() {
        return this;
    }

    private Rect i() {
        if (this.f32147J == null) {
            return null;
        }
        gc gcVarB = this.f32147J.f31954p.b(this.f32147J.f31954p.a(new fu(0.0d, 0.0d)).toLatLng());
        gc gcVarB2 = this.f32147J.f31954p.b(this.f32147J.f31954p.a(new fu(this.f32147J.f31956r.width(), this.f32147J.f31956r.height())).toLatLng());
        gc gcVarB3 = this.f32147J.f31954p.b(this.f32147J.f31954p.a(new fu(0.0d, this.f32147J.f31956r.height())).toLatLng());
        gc gcVarB4 = this.f32147J.f31954p.b(this.f32147J.f31954p.a(new fu(this.f32147J.f31956r.width(), 0.0d)).toLatLng());
        return new Rect((int) Math.min(Math.min(Math.min(gcVarB.x(), gcVarB3.x()), gcVarB2.x()), gcVarB4.x()), (int) Math.min(Math.min(Math.min(gcVarB.y(), gcVarB3.y()), gcVarB2.y()), gcVarB4.y()), (int) Math.max(Math.max(Math.max(gcVarB.x(), gcVarB3.x()), gcVarB2.x()), gcVarB4.x()), (int) Math.max(Math.max(Math.max(gcVarB.y(), gcVarB3.y()), gcVarB2.y()), gcVarB4.y()));
    }

    private static int j() {
        return 1;
    }

    private a[] k() {
        List<GeoPoint> list = this.f32149q;
        List<LatLng> listA = kr.a(list);
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (true) {
            int i17 = size - 1;
            if (i16 >= i17) {
                arrayList.add(new a(listA.get(i17), listA.get(0)));
                return (a[]) arrayList.toArray(new a[arrayList.size()]);
            }
            LatLng latLng = listA.get(i16);
            i16++;
            arrayList.add(new a(latLng, listA.get(i16)));
        }
    }

    @Override // com.tencent.mapsdk.internal.ap
    public final PolygonInfo b() {
        return this.f32148b;
    }

    @Override // com.tencent.mapsdk.internal.ap
    public final List<GeoPoint> c() {
        ArrayList arrayList = new ArrayList(49);
        Rect rectF = f();
        int i16 = rectF.left;
        int i17 = rectF.top;
        double d16 = i16;
        double dAbs = Math.abs(rectF.width());
        double d17 = d16 - (dAbs * 0.125d);
        double d18 = i17;
        double dAbs2 = Math.abs(rectF.height());
        double d19 = d18 - (0.125d * dAbs2);
        double d26 = d16 - (dAbs * 0.25d);
        double d27 = d18 - (0.25d * dAbs2);
        double d28 = d16 - (dAbs * 0.375d);
        double d29 = d18 - (0.375d * dAbs2);
        double d36 = d16 - (dAbs * 0.5d);
        double d37 = d18 - (0.5d * dAbs2);
        double d38 = d16 - (dAbs * 0.625d);
        double d39 = d18 - (0.625d * dAbs2);
        double d46 = d16 - (dAbs * 0.75d);
        double d47 = d18 - (0.75d * dAbs2);
        double d48 = d16 - (dAbs * 0.825d);
        double d49 = d18 - (dAbs2 * 0.825d);
        int i18 = (int) d19;
        int i19 = (int) d17;
        GeoPoint geoPoint = new GeoPoint(new GeoPoint(i18, i19));
        if (a(geoPoint)) {
            arrayList.add(geoPoint);
        }
        int i26 = (int) d27;
        GeoPoint geoPoint2 = new GeoPoint(new GeoPoint(i26, i19));
        if (a(geoPoint2)) {
            arrayList.add(geoPoint2);
        }
        int i27 = (int) d29;
        GeoPoint geoPoint3 = new GeoPoint(new GeoPoint(i27, i19));
        if (a(geoPoint3)) {
            arrayList.add(geoPoint3);
        }
        int i28 = (int) d37;
        GeoPoint geoPoint4 = new GeoPoint(new GeoPoint(i28, i19));
        if (a(geoPoint4)) {
            arrayList.add(geoPoint4);
        }
        int i29 = (int) d39;
        GeoPoint geoPoint5 = new GeoPoint(new GeoPoint(i29, i19));
        if (a(geoPoint5)) {
            arrayList.add(geoPoint5);
        }
        int i36 = (int) d47;
        GeoPoint geoPoint6 = new GeoPoint(new GeoPoint(i36, i19));
        if (a(geoPoint6)) {
            arrayList.add(geoPoint6);
        }
        int i37 = (int) d49;
        GeoPoint geoPoint7 = new GeoPoint(new GeoPoint(i37, i19));
        if (a(geoPoint7)) {
            arrayList.add(geoPoint7);
        }
        int i38 = (int) d26;
        GeoPoint geoPoint8 = new GeoPoint(new GeoPoint(i18, i38));
        if (a(geoPoint8)) {
            arrayList.add(geoPoint8);
        }
        GeoPoint geoPoint9 = new GeoPoint(new GeoPoint(i26, i38));
        if (a(geoPoint9)) {
            arrayList.add(geoPoint9);
        }
        GeoPoint geoPoint10 = new GeoPoint(new GeoPoint(i27, i38));
        if (a(geoPoint10)) {
            arrayList.add(geoPoint10);
        }
        GeoPoint geoPoint11 = new GeoPoint(new GeoPoint(i28, i38));
        if (a(geoPoint11)) {
            arrayList.add(geoPoint11);
        }
        GeoPoint geoPoint12 = new GeoPoint(new GeoPoint(i29, i38));
        if (a(geoPoint12)) {
            arrayList.add(geoPoint12);
        }
        GeoPoint geoPoint13 = new GeoPoint(new GeoPoint(i36, i38));
        if (a(geoPoint13)) {
            arrayList.add(geoPoint13);
        }
        GeoPoint geoPoint14 = new GeoPoint(new GeoPoint(i37, i38));
        if (a(geoPoint14)) {
            arrayList.add(geoPoint14);
        }
        int i39 = (int) d28;
        GeoPoint geoPoint15 = new GeoPoint(new GeoPoint(i18, i39));
        if (a(geoPoint15)) {
            arrayList.add(geoPoint15);
        }
        GeoPoint geoPoint16 = new GeoPoint(new GeoPoint(i26, i39));
        if (a(geoPoint16)) {
            arrayList.add(geoPoint16);
        }
        GeoPoint geoPoint17 = new GeoPoint(new GeoPoint(i27, i39));
        if (a(geoPoint17)) {
            arrayList.add(geoPoint17);
        }
        GeoPoint geoPoint18 = new GeoPoint(new GeoPoint(i28, i39));
        if (a(geoPoint18)) {
            arrayList.add(geoPoint18);
        }
        GeoPoint geoPoint19 = new GeoPoint(new GeoPoint(i29, i39));
        if (a(geoPoint19)) {
            arrayList.add(geoPoint19);
        }
        GeoPoint geoPoint20 = new GeoPoint(new GeoPoint(i36, i39));
        if (a(geoPoint20)) {
            arrayList.add(geoPoint20);
        }
        GeoPoint geoPoint21 = new GeoPoint(new GeoPoint(i37, i39));
        if (a(geoPoint21)) {
            arrayList.add(geoPoint21);
        }
        int i46 = (int) d36;
        GeoPoint geoPoint22 = new GeoPoint(new GeoPoint(i18, i46));
        if (a(geoPoint22)) {
            arrayList.add(geoPoint22);
        }
        GeoPoint geoPoint23 = new GeoPoint(new GeoPoint(i26, i46));
        if (a(geoPoint23)) {
            arrayList.add(geoPoint23);
        }
        GeoPoint geoPoint24 = new GeoPoint(new GeoPoint(i27, i46));
        if (a(geoPoint24)) {
            arrayList.add(geoPoint24);
        }
        GeoPoint geoPoint25 = new GeoPoint(new GeoPoint(i28, i46));
        if (a(geoPoint25)) {
            arrayList.add(geoPoint25);
        }
        GeoPoint geoPoint26 = new GeoPoint(new GeoPoint(i29, i46));
        if (a(geoPoint26)) {
            arrayList.add(geoPoint26);
        }
        GeoPoint geoPoint27 = new GeoPoint(new GeoPoint(i36, i46));
        if (a(geoPoint27)) {
            arrayList.add(geoPoint27);
        }
        GeoPoint geoPoint28 = new GeoPoint(new GeoPoint(i37, i46));
        if (a(geoPoint28)) {
            arrayList.add(geoPoint28);
        }
        int i47 = (int) d38;
        GeoPoint geoPoint29 = new GeoPoint(new GeoPoint(i18, i47));
        if (a(geoPoint29)) {
            arrayList.add(geoPoint29);
        }
        GeoPoint geoPoint30 = new GeoPoint(new GeoPoint(i26, i47));
        if (a(geoPoint30)) {
            arrayList.add(geoPoint30);
        }
        GeoPoint geoPoint31 = new GeoPoint(new GeoPoint(i27, i47));
        if (a(geoPoint31)) {
            arrayList.add(geoPoint31);
        }
        GeoPoint geoPoint32 = new GeoPoint(new GeoPoint(i28, i47));
        if (a(geoPoint32)) {
            arrayList.add(geoPoint32);
        }
        GeoPoint geoPoint33 = new GeoPoint(new GeoPoint(i29, i47));
        if (a(geoPoint33)) {
            arrayList.add(geoPoint33);
        }
        GeoPoint geoPoint34 = new GeoPoint(new GeoPoint(i36, i47));
        if (a(geoPoint34)) {
            arrayList.add(geoPoint34);
        }
        GeoPoint geoPoint35 = new GeoPoint(new GeoPoint(i37, i47));
        if (a(geoPoint35)) {
            arrayList.add(geoPoint35);
        }
        int i48 = (int) d46;
        GeoPoint geoPoint36 = new GeoPoint(new GeoPoint(i18, i48));
        if (a(geoPoint36)) {
            arrayList.add(geoPoint36);
        }
        GeoPoint geoPoint37 = new GeoPoint(new GeoPoint(i26, i48));
        if (a(geoPoint37)) {
            arrayList.add(geoPoint37);
        }
        GeoPoint geoPoint38 = new GeoPoint(new GeoPoint(i27, i48));
        if (a(geoPoint38)) {
            arrayList.add(geoPoint38);
        }
        GeoPoint geoPoint39 = new GeoPoint(new GeoPoint(i28, i48));
        if (a(geoPoint39)) {
            arrayList.add(geoPoint39);
        }
        GeoPoint geoPoint40 = new GeoPoint(new GeoPoint(i29, i48));
        if (a(geoPoint40)) {
            arrayList.add(geoPoint40);
        }
        GeoPoint geoPoint41 = new GeoPoint(new GeoPoint(i36, i48));
        if (a(geoPoint41)) {
            arrayList.add(geoPoint41);
        }
        GeoPoint geoPoint42 = new GeoPoint(new GeoPoint(i37, i48));
        if (a(geoPoint42)) {
            arrayList.add(geoPoint42);
        }
        int i49 = (int) d48;
        GeoPoint geoPoint43 = new GeoPoint(new GeoPoint(i18, i49));
        if (a(geoPoint43)) {
            arrayList.add(geoPoint43);
        }
        GeoPoint geoPoint44 = new GeoPoint(new GeoPoint(i26, i49));
        if (a(geoPoint44)) {
            arrayList.add(geoPoint44);
        }
        GeoPoint geoPoint45 = new GeoPoint(new GeoPoint(i27, i49));
        if (a(geoPoint45)) {
            arrayList.add(geoPoint45);
        }
        GeoPoint geoPoint46 = new GeoPoint(new GeoPoint(i28, i49));
        if (a(geoPoint46)) {
            arrayList.add(geoPoint46);
        }
        GeoPoint geoPoint47 = new GeoPoint(new GeoPoint(i29, i49));
        if (a(geoPoint47)) {
            arrayList.add(geoPoint47);
        }
        GeoPoint geoPoint48 = new GeoPoint(new GeoPoint(i36, i49));
        if (a(geoPoint48)) {
            arrayList.add(geoPoint48);
        }
        GeoPoint geoPoint49 = new GeoPoint(new GeoPoint(i37, i49));
        if (a(geoPoint49)) {
            arrayList.add(geoPoint49);
        }
        return arrayList;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Polygon
    public final boolean contains(LatLng latLng) {
        List<LatLng> points = getPoints();
        if (points == null || points.size() < 3 || latLng == null) {
            return false;
        }
        int size = points.size() - 1;
        for (int i16 = 0; i16 < points.size(); i16++) {
            if (points.get(i16).equals(latLng)) {
                return true;
            }
        }
        boolean z16 = false;
        int i17 = size;
        for (int i18 = 0; i18 < points.size(); i18++) {
            if (((points.get(i18).latitude < latLng.latitude && points.get(i17).latitude >= latLng.latitude) || (points.get(i17).latitude < latLng.latitude && points.get(i18).latitude >= latLng.latitude)) && (points.get(i18).longitude <= latLng.longitude || points.get(i17).longitude <= latLng.longitude)) {
                z16 ^= points.get(i18).longitude + (((latLng.latitude - points.get(i18).latitude) / (points.get(i17).latitude - points.get(i18).latitude)) * (points.get(i17).longitude - points.get(i18).longitude)) <= latLng.longitude;
            }
            i17 = i18;
        }
        return z16;
    }

    @Override // com.tencent.mapsdk.internal.ap
    public final GeoPoint d() {
        Rect rectF = f();
        return new GeoPoint(rectF.centerY(), rectF.centerX());
    }

    @Override // com.tencent.mapsdk.internal.au
    public final /* bridge */ /* synthetic */ ao f_() {
        return this;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Polygon
    public final List<LatLng> getPoints() {
        List<LatLng> list = this.f32150r;
        return list != null ? list : kr.a(this.f32149q);
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void h_() {
        ne neVar = this.f32147J;
        if (neVar == null) {
            return;
        }
        neVar.f31949k.b(this);
        PolygonInfo polygonInfo = this.f32148b;
        if (polygonInfo != null) {
            this.f32147J.a(polygonInfo.polygonId);
        }
        List<GeoPoint> list = this.f32149q;
        if (list != null) {
            list.clear();
        }
        synchronized (this.f32157y) {
            b bVar = this.f32158z;
            if (bVar != null) {
                Bitmap bitmap = bVar.f32163a;
                if (bitmap != null && !bitmap.isRecycled()) {
                    bVar.f32163a.recycle();
                    bVar.f32163a = null;
                }
                this.f32158z = null;
            }
        }
        qx qxVar = this.f32156x;
        if (qxVar != null) {
            this.f32147J.f31951m.b(qxVar);
            this.f32147J.f31963y = true;
            this.f32156x = null;
        }
        this.E = false;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Tappable
    public final boolean handleOnTap() {
        return true;
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable
    public final boolean isSelected() {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void j_() {
        ne neVar = this.f32147J;
        if (neVar == null) {
            return;
        }
        if (!isVisible()) {
            neVar.a(this.f32148b.polygonId);
            this.f32148b.polygonId = -1;
            return;
        }
        if (hr.a(this.K)) {
            p();
        }
        PolygonInfo polygonInfo = this.f32148b;
        if (-1 == polygonInfo.polygonId) {
            polygonInfo.polygonId = this.f32147J.a(polygonInfo);
        } else if (v()) {
            this.f32147J.b(this.f32148b);
        }
        qx qxVar = this.f32156x;
        if (qxVar != null) {
            qxVar.j_();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f32156x.a());
            this.A = sb6.toString();
            if (this.F) {
                return;
            }
            int iA = this.f32156x.a();
            PolygonInfo polygonInfo2 = this.f32148b;
            neVar.a(iA, polygonInfo2 != null ? polygonInfo2.polygonId : -1);
            this.F = true;
        }
    }

    @Override // com.tencent.mapsdk.internal.ap
    public final int k_() {
        PolygonInfo polygonInfo = this.f32148b;
        if (polygonInfo == null) {
            return -1;
        }
        return polygonInfo.polygonId;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0210  */
    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Tappable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTap(float r16, float r17) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.pq.onTap(float, float):boolean");
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.ev
    public final void p() {
        List<GeoPoint> list;
        if (this.f32147J == null) {
            return;
        }
        if ((this.f32148b.polygonId < 0 || v()) && (list = this.f32149q) != null && list.size() > 2) {
            PolygonInfo polygonInfo = this.f32148b;
            polygonInfo.color = this.f32107f;
            polygonInfo.borderColor = this.f32108g;
            polygonInfo.borderWidth = this.f32106e;
            polygonInfo.zIndex = getZIndex();
            this.f32148b.level = getLevel();
            int size = this.f32149q.size();
            this.f32148b.points = new LatLng[size];
            for (int i16 = 0; i16 < size; i16++) {
                this.f32148b.points[i16] = this.f32149q.get(i16).toLatLng();
            }
            int size2 = this.f32151s.size();
            this.f32148b.holePoints = new LatLng[size2][];
            for (int i17 = 0; i17 < size2; i17++) {
                this.f32148b.holePoints[i17] = (LatLng[]) this.f32151s.get(i17).toArray(new LatLng[0]);
            }
            this.f32147J.f31963y = true;
            w();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Polygon
    public final void setHolePoints(List<List<LatLng>> list) {
        if (list != null && list.size() > 0) {
            PolygonOptions polygonOptions = this.I;
            if (polygonOptions != null) {
                polygonOptions.setHolePoints(list);
            }
            this.f32151s.clear();
            for (List<LatLng> list2 : list) {
                if (list2 != null && list2.size() >= 3) {
                    this.f32151s.add(list2);
                }
            }
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Polygon
    public final void setOptions(PolygonOptions polygonOptions) {
        a(polygonOptions);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Polygon
    public final void setPoints(List<LatLng> list) {
        int size;
        GeoPoint geoPointFrom;
        this.f32150r = list;
        if (list != null && (size = list.size()) > 0) {
            PolygonOptions polygonOptions = this.I;
            if (polygonOptions != null) {
                polygonOptions.setPoints(new ArrayList(list));
            }
            ArrayList arrayList = new ArrayList();
            for (int i16 = 0; i16 < size; i16++) {
                LatLng latLng = list.get(i16);
                if (latLng != null && (geoPointFrom = GeoPoint.from(latLng)) != null) {
                    arrayList.add(geoPointFrom);
                }
            }
            a(arrayList);
        }
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable
    public final void setSelected(boolean z16) {
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable
    public final void setSelectedListener(Selectable.OnSelectedListener onSelectedListener) {
    }

    private static boolean a(double d16, double d17, double d18, double d19, double d26, double d27, double d28) {
        double d29 = d18 - d16;
        double d36 = d28 - d27;
        double d37 = d19 - d17;
        double d38 = 180.0d - d26;
        double d39 = (d29 * d36) - (d37 * d38);
        if (d39 != 0.0d) {
            double d46 = d17 - d27;
            double d47 = d16 - d26;
            double d48 = ((d38 * d46) - (d36 * d47)) / d39;
            double d49 = ((d46 * d29) - (d47 * d37)) / d39;
            if (d48 >= 0.0d && d48 <= 1.0d && d49 >= 0.0d && d49 <= 1.0d) {
                return true;
            }
        }
        return false;
    }

    private static boolean b(double d16, double d17, double d18, double d19, double d26, double d27) {
        return Math.abs(a(d16, d17, d18, d19, d26, d27)) < 1.0E-9d && (d16 - d18) * (d16 - d26) <= 0.0d && (d17 - d19) * (d17 - d27) <= 0.0d;
    }

    private void a(List<GeoPoint> list) {
        if (list.isEmpty()) {
            return;
        }
        List<GeoPoint> list2 = this.f32149q;
        if (list2 == null) {
            this.f32149q = new ArrayList();
        } else {
            list2.clear();
        }
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            GeoPoint geoPoint = list.get(i16);
            if (geoPoint != null) {
                w();
                this.f32149q.add(geoPoint);
            }
        }
    }

    private void d(ey eyVar) {
        if (this.f32147J == null || hr.a(this.K)) {
            return;
        }
        synchronized (this.f32157y) {
            byte b16 = 0;
            if (this.f32158z == null) {
                this.f32158z = new b(b16);
            }
        }
        Rect rect = this.C;
        GeoPoint geoPoint = new GeoPoint(rect.top, rect.left);
        Rect rect2 = this.C;
        GeoPoint geoPoint2 = new GeoPoint(rect2.top, rect2.right);
        Rect rect3 = this.C;
        GeoPoint geoPoint3 = new GeoPoint(rect3.bottom, rect3.right);
        Rect rect4 = this.C;
        fu[] fuVarArrA = a(new fu[]{eyVar.a(geoPoint), eyVar.a(geoPoint2), eyVar.a(geoPoint3), eyVar.a(new GeoPoint(rect4.bottom, rect4.left))});
        fu fuVar = fuVarArrA[0];
        int i16 = (int) fuVar.f30905a;
        int i17 = (int) fuVar.f30906b;
        fu fuVar2 = fuVarArrA[1];
        new Rect(i16, i17, (int) fuVar2.f30905a, (int) fuVar2.f30906b);
    }

    @Override // com.tencent.mapsdk.internal.po, com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable
    /* renamed from: b */
    public final Rect getBound(ey eyVar) {
        Rect rect = new Rect();
        new Rect();
        if (this.f32148b != null) {
            rect = f();
        }
        qx qxVar = this.f32156x;
        if (qxVar != null) {
            Rect bound = qxVar.getBound(eyVar);
            rect.left = Math.min(rect.left, bound.left);
            rect.top = Math.min(rect.top, bound.top);
            rect.right = Math.max(rect.right, bound.right);
            rect.bottom = Math.max(rect.bottom, bound.bottom);
        }
        return rect;
    }

    private int e(ey eyVar) {
        Rect rect = this.C;
        GeoPoint geoPoint = new GeoPoint(rect.top, rect.left);
        Rect rect2 = this.C;
        GeoPoint geoPoint2 = new GeoPoint(rect2.top, rect2.right);
        Rect rect3 = this.C;
        GeoPoint geoPoint3 = new GeoPoint(rect3.bottom, rect3.right);
        Rect rect4 = this.C;
        fu[] fuVarArrA = a(new fu[]{eyVar.a(geoPoint), eyVar.a(geoPoint2), eyVar.a(geoPoint3), eyVar.a(new GeoPoint(rect4.bottom, rect4.left))});
        fu fuVar = fuVarArrA[0];
        int i16 = (int) fuVar.f30905a;
        int i17 = (int) fuVar.f30906b;
        fu fuVar2 = fuVarArrA[1];
        new Rect(i16, i17, (int) fuVar2.f30905a, (int) fuVar2.f30906b);
        return 1;
    }

    /* loaded from: classes3.dex */
    public static class b {

        /* renamed from: b, reason: collision with root package name */
        private static final int f32161b = 900;

        /* renamed from: c, reason: collision with root package name */
        private static final int f32162c = 180;

        /* renamed from: a, reason: collision with root package name */
        Bitmap f32163a;

        /* renamed from: d, reason: collision with root package name */
        private TextPaint f32164d;

        /* renamed from: e, reason: collision with root package name */
        private int f32165e;

        /* renamed from: f, reason: collision with root package name */
        private int f32166f;

        /* renamed from: g, reason: collision with root package name */
        private int f32167g;

        /* renamed from: h, reason: collision with root package name */
        private HashMap<String, Integer> f32168h;

        private b() {
            this.f32163a = null;
            this.f32164d = null;
            this.f32165e = f32161b;
            this.f32166f = 180;
            this.f32167g = -1;
            this.f32168h = new HashMap<>();
        }

        private int a(Rect rect, String str, int i16, Typeface typeface, int i17, int i18) {
            int i19;
            int i26;
            if (rect == null) {
                return i18;
            }
            int iAbs = Math.abs(rect.height());
            int iAbs2 = Math.abs(rect.width());
            Rect rect2 = new Rect(0, 0, 0, 0);
            a(i17, i16, typeface);
            int iCeil = (int) Math.ceil(1.0f / hn.o());
            int i27 = i17 / 2;
            int[] iArrA = a(str, i27, rect2);
            int i28 = iArrA[0];
            int i29 = iArrA[1];
            if (i28 <= iAbs2 && i29 <= iAbs) {
                do {
                    i19 = i27;
                    i27 += iCeil;
                    if (i27 >= i17) {
                        break;
                    }
                    int[] iArrA2 = a(str, i27, rect2);
                    int i36 = iArrA2[0];
                    i26 = iArrA2[1];
                    if (i36 > iAbs2) {
                        break;
                    }
                } while (i26 <= iAbs);
            } else {
                i19 = i27 - iCeil;
                while (true) {
                    if (i19 < i18) {
                        i19 = i18;
                        break;
                    }
                    int[] iArrA3 = a(str, i19, rect2);
                    int i37 = iArrA3[0];
                    int i38 = iArrA3[1];
                    if (i37 <= iAbs2 && i38 <= iAbs) {
                        break;
                    }
                    i19 -= iCeil;
                }
            }
            if (i19 >= i18) {
                i18 = i19;
            }
            return i18 > i17 ? i17 : i18;
        }

        public /* synthetic */ b(byte b16) {
            this();
        }

        private int[] a(String str, int i16, Rect rect) {
            a(i16);
            this.f32164d.getTextBounds(str, 0, str.length(), rect);
            return new int[]{Math.abs(rect.width()), Math.abs(rect.height())};
        }

        private void a() {
            Bitmap bitmap = this.f32163a;
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            this.f32163a.recycle();
            this.f32163a = null;
        }

        private void a(String str, int i16, int i17, Typeface typeface) {
            if (this.f32163a == null) {
                try {
                    this.f32163a = Bitmap.createBitmap(this.f32165e, this.f32166f, Bitmap.Config.ARGB_8888);
                } catch (OutOfMemoryError unused) {
                    return;
                }
            }
            a(i16, i17, typeface);
            Rect rect = new Rect();
            this.f32164d.getTextBounds(str, 0, str.length(), rect);
            int iAbs = Math.abs(rect.width());
            int iAbs2 = Math.abs(rect.height());
            int i18 = this.f32165e;
            if (iAbs > i18 || iAbs2 > this.f32166f) {
                this.f32165e = Math.max(iAbs, i18);
                int iMax = Math.max(iAbs2, this.f32166f);
                this.f32166f = iMax;
                this.f32163a = Bitmap.createBitmap(this.f32165e, iMax, Bitmap.Config.ARGB_8888);
            }
            this.f32163a.eraseColor(0);
            new Canvas(this.f32163a).drawText(str, this.f32165e / 2.0f, (this.f32166f / 2.0f) - ((this.f32164d.descent() + this.f32164d.ascent()) / 2.0f), this.f32164d);
        }

        private void a(int i16, int i17, Typeface typeface) {
            if (this.f32164d == null) {
                TextPaint textPaint = new TextPaint(65);
                this.f32164d = textPaint;
                textPaint.setStyle(Paint.Style.FILL);
                this.f32164d.setTextAlign(Paint.Align.CENTER);
            }
            this.f32164d.setColor(i17);
            this.f32164d.setTextSize(i16);
            this.f32164d.setTypeface(typeface);
        }

        private void a(int i16) {
            TextPaint textPaint = this.f32164d;
            if (textPaint != null) {
                textPaint.setTextSize(i16);
            }
        }

        private static String a(String str, String str2, int i16) {
            return str + "_" + str2 + "_" + i16;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private java.lang.Object[] a(java.lang.String r5, java.lang.String r6, int r7, int r8, android.graphics.Typeface r9) {
            /*
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r5)
                java.lang.String r5 = "_"
                r0.append(r5)
                r0.append(r6)
                r0.append(r5)
                r0.append(r7)
                java.lang.String r5 = r0.toString()
                r0 = 180(0xb4, float:2.52E-43)
                if (r7 <= r0) goto L1f
                r7 = r0
            L1f:
                int r0 = r4.f32167g
                if (r7 == r0) goto La1
                android.graphics.Bitmap r0 = r4.f32163a
                if (r0 != 0) goto L33
                int r0 = r4.f32165e     // Catch: java.lang.OutOfMemoryError -> L9f
                int r1 = r4.f32166f     // Catch: java.lang.OutOfMemoryError -> L9f
                android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.OutOfMemoryError -> L9f
                android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r1, r2)     // Catch: java.lang.OutOfMemoryError -> L9f
                r4.f32163a = r0     // Catch: java.lang.OutOfMemoryError -> L9f
            L33:
                r4.a(r7, r8, r9)
                android.graphics.Rect r8 = new android.graphics.Rect
                r8.<init>()
                android.text.TextPaint r9 = r4.f32164d
                int r0 = r6.length()
                r1 = 0
                r9.getTextBounds(r6, r1, r0, r8)
                int r9 = r8.width()
                int r9 = java.lang.Math.abs(r9)
                int r8 = r8.height()
                int r8 = java.lang.Math.abs(r8)
                int r0 = r4.f32165e
                if (r9 > r0) goto L5d
                int r2 = r4.f32166f
                if (r8 <= r2) goto L75
            L5d:
                int r9 = java.lang.Math.max(r9, r0)
                r4.f32165e = r9
                int r9 = r4.f32166f
                int r8 = java.lang.Math.max(r8, r9)
                r4.f32166f = r8
                int r9 = r4.f32165e
                android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
                android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r9, r8, r0)
                r4.f32163a = r8
            L75:
                android.graphics.Bitmap r8 = r4.f32163a
                r8.eraseColor(r1)
                android.graphics.Canvas r8 = new android.graphics.Canvas
                android.graphics.Bitmap r9 = r4.f32163a
                r8.<init>(r9)
                int r9 = r4.f32165e
                float r9 = (float) r9
                r0 = 1073741824(0x40000000, float:2.0)
                float r9 = r9 / r0
                int r1 = r4.f32166f
                float r1 = (float) r1
                float r1 = r1 / r0
                android.text.TextPaint r2 = r4.f32164d
                float r2 = r2.descent()
                android.text.TextPaint r3 = r4.f32164d
                float r3 = r3.ascent()
                float r2 = r2 + r3
                float r2 = r2 / r0
                float r1 = r1 - r2
                android.text.TextPaint r0 = r4.f32164d
                r8.drawText(r6, r9, r1, r0)
            L9f:
                r4.f32167g = r7
            La1:
                android.graphics.Bitmap r6 = r4.f32163a
                java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.pq.b.a(java.lang.String, java.lang.String, int, int, android.graphics.Typeface):java.lang.Object[]");
        }
    }

    @Override // com.tencent.mapsdk.internal.ap
    public final void a(PolygonOptions polygonOptions) {
        if (polygonOptions == null) {
            return;
        }
        setFillColor(polygonOptions.getFillColor());
        setStrokeColor(polygonOptions.getStrokeColor());
        setStrokeWidth(polygonOptions.getStrokeWidth());
        setZIndex(polygonOptions.getZIndex());
        setVisible(polygonOptions.isVisible());
        setLevel(polygonOptions.getLevel());
        setClickable(polygonOptions.isClickable());
        setPoints(polygonOptions.getPoints());
        List<Integer> pattern = polygonOptions.getPattern();
        if (pattern != null && !pattern.isEmpty()) {
            int[] iArr = new int[pattern.size()];
            for (int i16 = 0; i16 < pattern.size(); i16++) {
                iArr[i16] = pattern.get(i16).intValue();
            }
            this.f32148b.pattern = iArr;
        }
        BitmapDescriptor texture = polygonOptions.getTexture();
        if (this.L != texture) {
            this.L = texture;
            texture.getBitmap(this.f32147J.getContext());
            this.f32148b.textureName = this.L.getFormater().getBitmapId();
        }
        this.f32148b.textureSpacing = polygonOptions.getTextureSpacing();
        this.f32151s = polygonOptions.getHolePoints();
        w();
    }

    @Override // com.tencent.mapsdk.internal.fm
    public final void b(int i16) {
        ne neVar;
        if (i16 == gf.f31013a || (neVar = this.f32147J) == null) {
            return;
        }
        ey eyVar = neVar.f31954p;
        if (neVar == null || hr.a(this.K)) {
            return;
        }
        synchronized (this.f32157y) {
            byte b16 = 0;
            if (this.f32158z == null) {
                this.f32158z = new b(b16);
            }
        }
        Rect rect = this.C;
        GeoPoint geoPoint = new GeoPoint(rect.top, rect.left);
        Rect rect2 = this.C;
        GeoPoint geoPoint2 = new GeoPoint(rect2.top, rect2.right);
        Rect rect3 = this.C;
        GeoPoint geoPoint3 = new GeoPoint(rect3.bottom, rect3.right);
        Rect rect4 = this.C;
        fu[] fuVarArrA = a(new fu[]{eyVar.a(geoPoint), eyVar.a(geoPoint2), eyVar.a(geoPoint3), eyVar.a(new GeoPoint(rect4.bottom, rect4.left))});
        fu fuVar = fuVarArrA[0];
        int i17 = (int) fuVar.f30905a;
        int i18 = (int) fuVar.f30906b;
        fu fuVar2 = fuVarArrA[1];
        new Rect(i17, i18, (int) fuVar2.f30905a, (int) fuVar2.f30906b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0138, code lost:
    
        r18 = r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(com.tencent.mapsdk.internal.gc r22) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.pq.a(com.tencent.mapsdk.internal.gc):boolean");
    }

    private boolean a(Rect rect) {
        Rect rect2 = this.f32155w;
        if (rect2 == null || rect == null) {
            return false;
        }
        double dAbs = Math.abs(((rect2.left + rect2.right) / 2) - ((rect.left + rect.right) / 2));
        Rect rect3 = this.f32155w;
        double dAbs2 = Math.abs(((rect3.top + rect3.bottom) / 2) - ((rect.top + rect.bottom) / 2));
        Rect rect4 = this.f32155w;
        double dAbs3 = Math.abs(rect4.left - rect4.right) + Math.abs(rect.left - rect.right);
        Rect rect5 = this.f32155w;
        return dAbs <= dAbs3 / 2.0d && dAbs2 <= ((double) (Math.abs(rect5.top - rect5.bottom) + Math.abs(rect.top - rect.bottom))) / 2.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(com.tencent.map.lib.models.GeoPoint r31) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.pq.a(com.tencent.map.lib.models.GeoPoint):boolean");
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

    private static fu[] a(fu[] fuVarArr) {
        fu fuVar = fuVarArr[0];
        double d16 = fuVar.f30905a;
        double d17 = fuVar.f30906b;
        double d18 = d17;
        double d19 = d18;
        double d26 = d16;
        for (int i16 = 1; i16 < 4; i16++) {
            fu fuVar2 = fuVarArr[i16];
            double d27 = fuVar2.f30905a;
            double d28 = fuVar2.f30906b;
            if (d27 < d16) {
                d16 = d27;
            }
            if (d27 > d26) {
                d26 = d27;
            }
            if (d28 < d18) {
                d18 = d28;
            }
            if (d28 > d19) {
                d19 = d28;
            }
        }
        return new fu[]{new fu(d16, d18), new fu(d26, d19)};
    }

    private Rect a(a[] aVarArr) {
        LatLng latLng = new LatLng(0.0d, 0.0d);
        double dA = a(aVarArr, latLng);
        double d16 = latLng.longitude;
        double d17 = latLng.latitude;
        return new Rect((int) ((d16 + dA) * 1000000.0d), (int) ((d17 + dA) * 1000000.0d), (int) ((d16 - dA) * 1000000.0d), (int) ((d17 - dA) * 1000000.0d));
    }

    private double a(a[] aVarArr, LatLng latLng) {
        List<LatLng> listA;
        List<GeoPoint> listC = c();
        if (listC.isEmpty() || (listA = kr.a(listC)) == null || listA.isEmpty()) {
            return 0.0d;
        }
        int size = listA.size();
        LatLng[] latLngArr = new LatLng[size];
        double[] dArr = new double[size];
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            latLngArr[i17] = new LatLng(0.0d, 0.0d);
            double dA = a(listA.get(i17), aVarArr, latLngArr[i17]);
            dArr[i17] = dA;
            if (Double.isNaN(dA)) {
                dArr[i17] = 0.0d;
            }
        }
        double d16 = dArr[0];
        for (int i18 = 1; i18 < size; i18++) {
            double d17 = dArr[i18];
            if (d17 > d16) {
                i16 = i18;
                d16 = d17;
            }
        }
        LatLng latLng2 = latLngArr[i16];
        latLng.latitude = latLng2.latitude;
        latLng.longitude = latLng2.longitude;
        return dArr[i16];
    }

    private static double a(LatLng latLng, a[] aVarArr, LatLng latLng2) {
        boolean z16;
        LatLng latLng3 = latLng;
        a[] aVarArr2 = aVarArr;
        int length = aVarArr2.length;
        double d16 = 0.0d;
        LatLng latLng4 = new LatLng(0.0d, 0.0d);
        LatLng latLng5 = new LatLng(0.0d, 0.0d);
        LatLng[] latLngArr = aVarArr2[0].f32159a;
        LatLng latLng6 = latLngArr[0];
        LatLng latLng7 = latLngArr[1];
        double dA = li.a((Coordinate) latLng3, (Coordinate) latLng6, (Coordinate) latLng7);
        latLng4.latitude = latLng6.latitude;
        latLng4.longitude = latLng6.longitude;
        latLng5.latitude = latLng7.latitude;
        latLng5.longitude = latLng7.longitude;
        for (int i16 = 1; i16 < length; i16++) {
            LatLng[] latLngArr2 = aVarArr2[i16].f32159a;
            LatLng latLng8 = latLngArr2[0];
            LatLng latLng9 = latLngArr2[1];
            double dA2 = li.a((Coordinate) latLng3, (Coordinate) latLng8, (Coordinate) latLng9);
            if (dA2 < dA) {
                latLng4.latitude = latLng8.latitude;
                latLng4.longitude = latLng8.longitude;
                latLng5.latitude = latLng9.latitude;
                latLng5.longitude = latLng9.longitude;
                dA = dA2;
            }
        }
        LatLng latLngA = li.a(latLng3, latLng4, latLng5);
        LatLng latLng10 = new LatLng(0.0d, 0.0d);
        boolean z17 = false;
        int i17 = 0;
        int i18 = 0;
        while (!z17) {
            LatLng latLngA2 = li.a(latLng3, latLngA, i17);
            double dA3 = li.a((Coordinate) latLngA2, (Coordinate) latLngA);
            int i19 = 0;
            while (true) {
                if (i19 >= length) {
                    z16 = true;
                    break;
                }
                LatLng[] latLngArr3 = aVarArr2[i19].f32159a;
                z16 = true;
                if (li.a(latLngA2, dA3, latLngArr3[0], latLngArr3[1])) {
                    z17 = true;
                    break;
                }
                i19++;
                aVarArr2 = aVarArr;
            }
            if (!z17) {
                latLng10.latitude = latLngA2.latitude;
                latLng10.longitude = latLngA2.longitude;
                i17 += 5;
            } else if (i18 == 0) {
                latLng10.latitude = latLngA2.latitude;
                latLng10.longitude = latLngA2.longitude;
            } else {
                i18++;
                latLng3 = latLng;
                aVarArr2 = aVarArr;
            }
            d16 = dA3;
            i18++;
            latLng3 = latLng;
            aVarArr2 = aVarArr;
        }
        latLng2.latitude = latLng10.latitude;
        latLng2.longitude = latLng10.longitude;
        return d16;
    }

    private boolean c(ey eyVar) {
        PolygonOptions polygonOptions;
        Rect rectF;
        if (this.f32148b == null || (polygonOptions = this.I) == null || !polygonOptions.isValid() || (rectF = f()) == null) {
            return false;
        }
        fu[] fuVarArrA = a(new fu[]{eyVar.a(new GeoPoint(rectF.top, rectF.left)), eyVar.a(new GeoPoint(rectF.top, rectF.right)), eyVar.a(new GeoPoint(rectF.bottom, rectF.right)), eyVar.a(new GeoPoint(rectF.bottom, rectF.left))});
        fu fuVar = fuVarArrA[0];
        int i16 = (int) fuVar.f30905a;
        int i17 = (int) fuVar.f30906b;
        fu fuVar2 = fuVarArrA[1];
        Rect rect = new Rect(i16, i17, (int) fuVar2.f30905a, (int) fuVar2.f30906b);
        return Math.abs(rect.width()) > 5 && Math.abs(rect.height()) > 5;
    }

    private int a(GeoPoint geoPoint, ey eyVar) {
        List<GeoPoint> list = this.f32149q;
        List<LatLng> listA = kr.a(list);
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (true) {
            int i17 = size - 1;
            if (i16 < i17) {
                LatLng latLng = listA.get(i16);
                i16++;
                arrayList.add(new a(latLng, listA.get(i16)));
            } else {
                arrayList.add(new a(listA.get(i17), listA.get(0)));
                a[] aVarArr = (a[]) arrayList.toArray(new a[arrayList.size()]);
                LatLng latLng2 = new LatLng(0.0d, 0.0d);
                double dA = a(aVarArr, latLng2);
                double d16 = latLng2.longitude;
                double d17 = latLng2.latitude;
                Rect rect = new Rect((int) ((d16 + dA) * 1000000.0d), (int) ((d17 + dA) * 1000000.0d), (int) ((d16 - dA) * 1000000.0d), (int) ((d17 - dA) * 1000000.0d));
                this.C = rect;
                geoPoint.setLatitudeE6(rect.centerY());
                geoPoint.setLongitudeE6(this.C.centerX());
                Rect rect2 = this.C;
                GeoPoint geoPoint2 = new GeoPoint(rect2.top, rect2.left);
                Rect rect3 = this.C;
                GeoPoint geoPoint3 = new GeoPoint(rect3.top, rect3.right);
                Rect rect4 = this.C;
                GeoPoint geoPoint4 = new GeoPoint(rect4.bottom, rect4.right);
                Rect rect5 = this.C;
                fu[] fuVarArrA = a(new fu[]{eyVar.a(geoPoint2), eyVar.a(geoPoint3), eyVar.a(geoPoint4), eyVar.a(new GeoPoint(rect5.bottom, rect5.left))});
                fu fuVar = fuVarArrA[0];
                int i18 = (int) fuVar.f30905a;
                int i19 = (int) fuVar.f30906b;
                fu fuVar2 = fuVarArrA[1];
                new Rect(i18, i19, (int) fuVar2.f30905a, (int) fuVar2.f30906b);
                return 1;
            }
        }
    }
}
