package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.location.Location;
import android.opengl.Matrix;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.internal.ey;
import com.tencent.mapsdk.internal.ne;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass112;
import com.tencent.mapsdk.internal.tk.AnonymousClass188;
import com.tencent.mapsdk.internal.tk.AnonymousClass193;
import com.tencent.mapsdk.internal.v;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.VisibleRegion;
import java.util.Iterator;
import java.util.List;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public final class y extends gg implements ey {

    /* renamed from: a */
    public static final int f33878a = 268435456;

    /* renamed from: e */
    private static final int f33879e = 19;

    /* renamed from: f */
    private static final int f33880f = 14;

    /* renamed from: b */
    protected v f33881b;

    /* renamed from: c */
    protected ne f33882c;

    /* renamed from: g */
    private tk f33883g;

    /* renamed from: com.tencent.mapsdk.internal.y$1 */
    public class AnonymousClass1 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ List f33884a;

        /* renamed from: b */
        final /* synthetic */ List f33885b;

        /* renamed from: c */
        final /* synthetic */ int f33886c;

        /* renamed from: d */
        final /* synthetic */ int f33887d;

        /* renamed from: e */
        final /* synthetic */ Rect f33888e;

        /* renamed from: f */
        final /* synthetic */ int f33889f;

        /* renamed from: g */
        final /* synthetic */ aa f33890g;

        /* renamed from: h */
        final /* synthetic */ ey.a f33891h;

        public AnonymousClass1(List list, List list2, int i16, int i17, Rect rect, int i18, aa aaVar, ey.a aVar) {
            list = list;
            list = list2;
            i = i16;
            i = i17;
            rect = rect;
            i = i18;
            aaVar = aaVar;
            aVar = aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x00b9  */
        @Override // com.tencent.mapsdk.internal.ne.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a(javax.microedition.khronos.opengles.GL10 r12) {
            /*
                r11 = this;
                com.tencent.mapsdk.internal.y r12 = com.tencent.mapsdk.internal.y.this
                com.tencent.mapsdk.internal.v r12 = r12.f33881b
                com.tencent.map.lib.models.GeoPoint r0 = r12.f33836m
                com.tencent.mapsdk.internal.v$b r12 = r12.f33825b
                float r1 = r12.f33859l
                float r12 = r12.f33855h
                r2 = 0
                r3 = 1082130432(0x40800000, float:4.0)
            Lf:
                int r4 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
                if (r4 < 0) goto Lc2
                com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                r2.a(r3)
                com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                java.util.List r4 = r2
                java.util.List r5 = r3
                android.graphics.Rect r2 = com.tencent.mapsdk.internal.y.a(r2, r4, r5)
                com.tencent.map.lib.models.GeoPoint r4 = new com.tencent.map.lib.models.GeoPoint
                int r5 = r2.centerY()
                int r6 = r2.centerX()
                r4.<init>(r5, r6)
                com.tencent.mapsdk.internal.y r5 = com.tencent.mapsdk.internal.y.this
                r5.c(r4)
                com.tencent.map.lib.models.GeoPoint r5 = new com.tencent.map.lib.models.GeoPoint
                int r6 = r2.top
                int r7 = r2.left
                r5.<init>(r6, r7)
                com.tencent.map.lib.models.GeoPoint r6 = new com.tencent.map.lib.models.GeoPoint
                int r7 = r2.bottom
                int r2 = r2.right
                r6.<init>(r7, r2)
                com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                com.tencent.mapsdk.internal.fu r2 = r2.a(r5)
                com.tencent.mapsdk.internal.y r5 = com.tencent.mapsdk.internal.y.this
                com.tencent.mapsdk.internal.fu r5 = r5.a(r6)
                android.graphics.Rect r6 = new android.graphics.Rect
                r6.<init>()
                double r7 = r2.f30905a
                double r9 = r5.f30905a
                double r7 = java.lang.Math.min(r7, r9)
                int r7 = (int) r7
                r6.left = r7
                double r7 = r2.f30905a
                double r9 = r5.f30905a
                double r7 = java.lang.Math.max(r7, r9)
                int r7 = (int) r7
                r6.right = r7
                double r7 = r2.f30906b
                double r9 = r5.f30906b
                double r7 = java.lang.Math.min(r7, r9)
                int r7 = (int) r7
                r6.top = r7
                double r7 = r2.f30906b
                double r9 = r5.f30906b
                double r7 = java.lang.Math.max(r7, r9)
                int r2 = (int) r7
                r6.bottom = r2
                int r2 = r4
                int r5 = r6.width()
                if (r2 < r5) goto Lbb
                int r2 = r5
                int r5 = r6.height()
                if (r2 < r5) goto Lbb
                com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                boolean r2 = com.tencent.mapsdk.internal.y.a(r2)
                if (r2 != 0) goto La4
                com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                android.graphics.Rect r5 = r6
                com.tencent.map.lib.models.GeoPoint r2 = com.tencent.mapsdk.internal.y.a(r2, r4, r5)
                goto Lc2
            La4:
                com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                boolean r2 = com.tencent.mapsdk.internal.y.b(r2)
                if (r2 == 0) goto Lb9
                com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                com.tencent.mapsdk.internal.v r5 = r2.f33881b
                com.tencent.mapsdk.internal.v$d r5 = r5.f33841r
                if (r5 == 0) goto Lb9
                com.tencent.map.lib.models.GeoPoint r2 = com.tencent.mapsdk.internal.y.a(r2, r4, r5)
                goto Lc2
            Lb9:
                r2 = r4
                goto Lc2
            Lbb:
                r2 = 1065437102(0x3f8147ae, float:1.01)
                float r3 = r3 / r2
                r2 = r4
                goto Lf
            Lc2:
                float r12 = java.lang.Math.max(r12, r3)
                int r3 = r7
                r4 = 60
                if (r3 == r4) goto Ld1
                com.tencent.mapsdk.internal.aa r4 = r8
                r4.a(r3)
            Ld1:
                com.tencent.mapsdk.internal.y r3 = com.tencent.mapsdk.internal.y.this
                r3.c(r0)
                com.tencent.mapsdk.internal.y r0 = com.tencent.mapsdk.internal.y.this
                r0.a(r1)
                com.tencent.mapsdk.internal.ey$a r0 = r9
                if (r0 == 0) goto Le2
                r0.a(r12, r2)     // Catch: java.lang.Exception -> Le2
            Le2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.y.AnonymousClass1.a(javax.microedition.khronos.opengles.GL10):void");
        }
    }

    public y(bd bdVar) {
        super(4.007501668E7d);
        this.f33883g = bdVar.i();
        this.f33881b = bdVar.h();
        this.f33882c = (ne) bdVar;
    }

    private void a(v vVar) {
        this.f33881b = vVar;
    }

    private v b() {
        return this.f33881b;
    }

    private fu c(fu fuVar) {
        if (fuVar == null) {
            return null;
        }
        fu fuVar2 = this.f33881b.f33840q;
        return new fu((r0.f33837n.width() / 2) + (fuVar.f30905a - fuVar2.f30905a), (this.f33881b.f33837n.height() / 2) - (fuVar.f30906b - fuVar2.f30906b));
    }

    private boolean d() {
        v.d dVar = this.f33881b.f33841r;
        if (dVar == null) {
            return false;
        }
        return ((double) Math.abs(dVar.f33864a)) > 0.25d || ((double) Math.abs(dVar.f33865b)) > 0.25d;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.Projection
    public final LatLng fromScreenLocation(Point point) {
        return a(new fu(point.x, point.y)).toLatLng();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.Projection
    public final VisibleRegion getVisibleRegion() {
        ne neVar = this.f33882c;
        tr trVar = (tr) neVar.f30438c;
        float fT = neVar.f31947i.t();
        int iHeight = this.f33881b.f33837n.height();
        Point point = new Point(0, trVar.f33596aa);
        Point point2 = new Point(trVar.Z, trVar.f33596aa);
        double d16 = iHeight - fT;
        fu fuVar = new fu(0.0d, d16);
        fu fuVar2 = new fu(trVar.Z, d16);
        LatLng latLngFromScreenLocation = fromScreenLocation(point);
        LatLng latLngFromScreenLocation2 = fromScreenLocation(point2);
        LatLng latLng = a(fuVar).toLatLng();
        LatLng latLng2 = a(fuVar2).toLatLng();
        return new VisibleRegion(latLngFromScreenLocation, latLngFromScreenLocation2, latLng, latLng2, LatLngBounds.builder().include(latLngFromScreenLocation).include(latLngFromScreenLocation2).include(latLng).include(latLng2).build());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.Projection
    public final float[] glModelMatrix(PointF pointF, float f16) {
        if (pointF == null) {
            return null;
        }
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        float[] fArrNativeGLProjectMatrix = this.f33883g.f33081d.nativeGLProjectMatrix();
        float[] fArrZ = this.f33883g.z();
        GeoPoint geoPointO = this.f33883g.o();
        Matrix.multiplyMM(fArr, 0, fArrNativeGLProjectMatrix, 0, fArrZ, 0);
        PointF pointFA = a(kr.a(geoPointO));
        Matrix.translateM(fArr, 0, pointF.x - pointFA.x, pointFA.y - pointF.y, 0.0f);
        Matrix.scaleM(fArr, 0, f16, f16, f16);
        return fArr;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.Projection
    public final float glPixelRatio() {
        return this.f33883g.f33081d.nativeGLViewScaleRatio();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.Projection
    public final float[] glProjectionMatrix() {
        return this.f33883g.f33081d.nativeGLProjectMatrix();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.Projection
    public final PointF glVertexForCoordinate(LatLng latLng) {
        return a(latLng);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.Projection
    public final float[] glViewMatrix() {
        return this.f33883g.z();
    }

    @Override // com.tencent.mapsdk.internal.ey, com.tencent.tencentmap.mapsdk.maps.Projection
    public final double metersPerPixel(double d16) {
        return metersPerPixel(d16, this.f33881b.a());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.Projection
    public final Point toScreenLocation(LatLng latLng) {
        Rect rect;
        PointF pointFA = this.f33883g.a(latLng.latitude, latLng.longitude);
        float f16 = pointFA.x;
        float f17 = pointFA.y;
        ne neVar = this.f33882c;
        if (neVar != null && (rect = neVar.F) != null) {
            f16 += rect.left;
            f17 += rect.top;
        }
        fu fuVar = new fu(f16, f17);
        Point point = new Point();
        point.x = (int) Math.round(fuVar.f30905a);
        point.y = (int) Math.round(fuVar.f30906b);
        return point;
    }

    public static gc b(GeoPoint geoPoint) {
        if (geoPoint == null) {
            return null;
        }
        return new gc(((geoPoint.getLongitudeE6() / 1000000.0d) * 2.003750834E7d) / 180.0d, ((Math.log(Math.tan((((geoPoint.getLatitudeE6() / 1000000.0d) + 90.0d) * 3.141592653589793d) / 360.0d)) / 0.017453292519943295d) * 2.003750834E7d) / 180.0d);
    }

    @Override // com.tencent.mapsdk.internal.ey
    public final GeoPoint a(fu fuVar) {
        Rect rect;
        if (fuVar == null) {
            return null;
        }
        Rect rect2 = this.f33881b.f33837n;
        int iHeight = rect2.height();
        float fT = this.f33883g.t();
        if (String.valueOf(fT).equals("960.0")) {
            fT = iHeight;
        }
        double d16 = fuVar.f30906b;
        if (d16 >= rect2.top && d16 < (r1 + iHeight) - fT) {
            d16 = (r1 + iHeight) - fT;
        }
        float f16 = (float) fuVar.f30905a;
        float f17 = (float) d16;
        ne neVar = this.f33882c;
        if (neVar != null && (rect = neVar.F) != null) {
            f16 -= rect.left;
            f17 -= rect.top;
        }
        tk tkVar = this.f33883g;
        return (GeoPoint) tkVar.b((CallbackRunnable<tk.AnonymousClass112>) tkVar.new AnonymousClass112(null, f16, f17), (tk.AnonymousClass112) new GeoPoint());
    }

    @Override // com.tencent.mapsdk.internal.ey, com.tencent.tencentmap.mapsdk.maps.Projection
    public final double metersPerPixel(double d16, double d17) {
        if (d17 >= 0.0d) {
            return (4.0076E7d / ((Math.pow(2.0d, d17) * 256.0d) * hn.o())) * Math.cos((d16 * 3.141592653589793d) / 180.0d);
        }
        return 0.0d;
    }

    private static LatLng b(gc gcVar) {
        if (gcVar == null) {
            return null;
        }
        return new LatLng(((Math.atan(Math.exp((((gcVar.y() / 2.003750834E7d) * 180.0d) * 3.141592653589793d) / 180.0d)) * 2.0d) - 1.5707963267948966d) * 57.29577951308232d, (gcVar.x() / 2.003750834E7d) * 180.0d);
    }

    private void b(float f16) {
        this.f33881b.a(f16);
    }

    public static v.c c(LatLng latLng) {
        gc gcVarB = b(new GeoPoint(latLng));
        v.c cVar = new v.c();
        cVar.f33861a = Math.round(Math.floor(gcVarB.x() / 9783.939619140625d));
        cVar.f33862b = Math.round(Math.floor(gcVarB.y() / 9783.939619140625d));
        cVar.f33863c = 12L;
        return cVar;
    }

    @Override // com.tencent.mapsdk.internal.ey
    public final gc b(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return b(GeoPoint.from(latLng));
    }

    public static /* synthetic */ boolean b(y yVar) {
        v.d dVar = yVar.f33881b.f33841r;
        if (dVar != null) {
            return ((double) Math.abs(dVar.f33864a)) > 0.25d || ((double) Math.abs(dVar.f33865b)) > 0.25d;
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.ey
    public final fu a(GeoPoint geoPoint) {
        Rect rect;
        if (geoPoint == null) {
            return null;
        }
        PointF pointFA = this.f33883g.a(geoPoint.getLatitudeE6() / 1000000.0d, geoPoint.getLongitudeE6() / 1000000.0d);
        float f16 = pointFA.x;
        float f17 = pointFA.y;
        ne neVar = this.f33882c;
        if (neVar != null && (rect = neVar.F) != null) {
            f16 += rect.left;
            f17 += rect.top;
        }
        return new fu(f16, f17);
    }

    public final void c(GeoPoint geoPoint) {
        int iWidth;
        int iHeight;
        v vVar = this.f33881b;
        int latitudeE6 = geoPoint.getLatitudeE6();
        int longitudeE6 = geoPoint.getLongitudeE6();
        int i16 = 1 << (20 - vVar.f33825b.f33860m);
        if (131072 > i16) {
            iWidth = ((vVar.f33837n.width() * 131072) - (vVar.f33837n.width() * i16)) / 2;
            iHeight = ((vVar.f33837n.height() * 131072) - (vVar.f33837n.height() * i16)) / 2;
        } else {
            iWidth = 0;
            iHeight = 0;
        }
        Rect rect = vVar.f33826c;
        int i17 = rect.left - iWidth;
        int i18 = rect.right + iWidth;
        int i19 = rect.top - iHeight;
        int i26 = rect.bottom + iHeight;
        if (latitudeE6 < i19) {
            latitudeE6 = i19;
        }
        if (latitudeE6 <= i26) {
            i26 = latitudeE6;
        }
        if (longitudeE6 < i17) {
            longitudeE6 = i17;
        }
        if (longitudeE6 <= i18) {
            i18 = longitudeE6;
        }
        GeoPoint geoPoint2 = new GeoPoint(i26, i18);
        tk tkVar = vVar.f33839p;
        tkVar.f33087j.a(tkVar.new AnonymousClass188(geoPoint2));
    }

    @Override // com.tencent.mapsdk.internal.ey
    public final LatLng a(PointF pointF) {
        PointF pointF2;
        float fS = this.f33882c.f31961w.f33839p.s();
        Rect rect = this.f33881b.f33837n;
        float fWidth = rect.width();
        float fHeight = rect.height();
        GeoPoint geoPoint = this.f33881b.f33836m;
        if (geoPoint == null) {
            return new LatLng(0.0d, 0.0d);
        }
        fu fuVarD = d(kr.a(geoPoint));
        v.d dVar = this.f33881b.f33841r;
        if (dVar == null) {
            pointF2 = new PointF(fWidth / 2.0f, fHeight / 2.0f);
        } else {
            pointF2 = new PointF((dVar.f33864a + 0.5f) * fWidth, (dVar.f33865b + 0.5f) * fHeight);
        }
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.setRotate(-fS);
        if (dVar == null) {
            matrix.preTranslate(fWidth * (-0.5f), (-0.5f) * fHeight);
            matrix.postTranslate(fWidth * 0.5f, fHeight * 0.5f);
        } else {
            matrix.preTranslate(((-0.5f) - dVar.f33864a) * fWidth, ((-0.5f) - dVar.f33865b) * fHeight);
            matrix.postTranslate((dVar.f33864a + 0.5f) * fWidth, (dVar.f33865b + 0.5f) * fHeight);
        }
        matrix.mapPoints(new float[2], new float[]{pointF.x, pointF.y});
        double dO = (2.003750834E7d / ((1 << this.f33881b.f33825b.f33860m) * 256)) * hn.o();
        return b(new fu(fuVarD.f30905a + ((r1[0] - pointF2.x) * dO), fuVarD.f30906b + ((r1[1] - pointF2.y) * dO)));
    }

    private boolean c() {
        v.d dVar = this.f33881b.f33841r;
        if (dVar == null) {
            return false;
        }
        return (dVar.f33864a == 0.0f && dVar.f33865b == 0.0f) ? false : true;
    }

    @Override // com.tencent.mapsdk.internal.ey
    public final LatLng[] a() {
        Rect rect = this.f33882c.f31956r;
        float fWidth = rect.width();
        float fHeight = rect.height();
        return new LatLng[]{this.f33882c.f31954p.a(new PointF(0.0f, 0.0f)), this.f33882c.f31954p.a(new PointF(fWidth, 0.0f)), this.f33882c.f31954p.a(new PointF(fWidth, fHeight)), this.f33882c.f31954p.a(new PointF(0.0f, fHeight))};
    }

    @Override // com.tencent.mapsdk.internal.ey
    public final double a(Point point, Point point2) {
        GeoPoint geoPointA = a(new fu(point.x, point.y));
        GeoPoint geoPointA2 = a(new fu(point2.x, point2.y));
        Location.distanceBetween(geoPointA.getLatitudeE6() / 1000000.0d, geoPointA.getLongitudeE6() / 1000000.0d, geoPointA2.getLatitudeE6() / 1000000.0d, geoPointA2.getLongitudeE6() / 1000000.0d, new float[1]);
        return r2[0] / ((int) Math.sqrt(Math.pow(point.x - point2.x, 2.0d) + Math.pow(point.y - point2.y, 2.0d)));
    }

    @Override // com.tencent.mapsdk.internal.ey
    public final PointF a(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        double d16 = (latLng.longitude / 360.0d) + 0.5d;
        double dSin = Math.sin(Math.toRadians(latLng.latitude));
        return new PointF((float) (d16 * 2.68435456E8d), (float) ((((Math.log((dSin + 1.0d) / (1.0d - dSin)) * 0.5d) / (-6.283185307179586d)) + 0.5d) * 2.68435456E8d));
    }

    public static LatLng[] a(v.c cVar) {
        double d16 = 4.007501668E7d / (1 << ((int) cVar.f33863c));
        return new LatLng[]{b(new gc(cVar.f33861a * d16, cVar.f33862b * d16)), b(new gc((cVar.f33861a + 1) * d16, cVar.f33862b * d16)), b(new gc((cVar.f33861a + 1) * d16, (cVar.f33862b + 1) * d16)), b(new gc(cVar.f33861a * d16, d16 * (cVar.f33862b + 1)))};
    }

    private void a(int i16) {
        this.f33881b.c(i16);
    }

    public final void a(float f16) {
        v vVar = this.f33881b;
        tk tkVar = vVar.f33839p;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass193(f16));
        }
        vVar.f33825b.f33859l = f16;
        int i16 = gf.f31013a;
    }

    @Override // com.tencent.mapsdk.internal.ey
    public final void a(List<? extends Boundable> list, List<GeoPoint> list2, Rect rect, ey.a aVar) {
        if (list.isEmpty() && (list2 == null || list2.isEmpty())) {
            return;
        }
        Rect rect2 = new Rect(this.f33882c.f31956r);
        rect2.left += rect.left;
        rect2.right -= rect.right;
        rect2.top += rect.top;
        rect2.bottom -= rect.bottom;
        int iWidth = rect2.width();
        int iHeight = rect2.height();
        ne neVar = this.f33882c;
        aa aaVar = neVar.f31949k.f30256o;
        int i16 = aaVar.f30195e;
        neVar.a(new ne.a() { // from class: com.tencent.mapsdk.internal.y.1

            /* renamed from: a */
            final /* synthetic */ List f33884a;

            /* renamed from: b */
            final /* synthetic */ List f33885b;

            /* renamed from: c */
            final /* synthetic */ int f33886c;

            /* renamed from: d */
            final /* synthetic */ int f33887d;

            /* renamed from: e */
            final /* synthetic */ Rect f33888e;

            /* renamed from: f */
            final /* synthetic */ int f33889f;

            /* renamed from: g */
            final /* synthetic */ aa f33890g;

            /* renamed from: h */
            final /* synthetic */ ey.a f33891h;

            public AnonymousClass1(List list3, List list22, int iWidth2, int iHeight2, Rect rect3, int i162, aa aaVar2, ey.a aVar2) {
                list = list3;
                list = list22;
                i = iWidth2;
                i = iHeight2;
                rect = rect3;
                i = i162;
                aaVar = aaVar2;
                aVar = aVar2;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 v16) {
                /*
                    this = this;
                    com.tencent.mapsdk.internal.y r12 = com.tencent.mapsdk.internal.y.this
                    com.tencent.mapsdk.internal.v r12 = r12.f33881b
                    com.tencent.map.lib.models.GeoPoint r0 = r12.f33836m
                    com.tencent.mapsdk.internal.v$b r12 = r12.f33825b
                    float r1 = r12.f33859l
                    float r12 = r12.f33855h
                    r2 = 0
                    r3 = 1082130432(0x40800000, float:4.0)
                Lf:
                    int r4 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
                    if (r4 < 0) goto Lc2
                    com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                    r2.a(r3)
                    com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                    java.util.List r4 = r2
                    java.util.List r5 = r3
                    android.graphics.Rect r2 = com.tencent.mapsdk.internal.y.a(r2, r4, r5)
                    com.tencent.map.lib.models.GeoPoint r4 = new com.tencent.map.lib.models.GeoPoint
                    int r5 = r2.centerY()
                    int r6 = r2.centerX()
                    r4.<init>(r5, r6)
                    com.tencent.mapsdk.internal.y r5 = com.tencent.mapsdk.internal.y.this
                    r5.c(r4)
                    com.tencent.map.lib.models.GeoPoint r5 = new com.tencent.map.lib.models.GeoPoint
                    int r6 = r2.top
                    int r7 = r2.left
                    r5.<init>(r6, r7)
                    com.tencent.map.lib.models.GeoPoint r6 = new com.tencent.map.lib.models.GeoPoint
                    int r7 = r2.bottom
                    int r2 = r2.right
                    r6.<init>(r7, r2)
                    com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                    com.tencent.mapsdk.internal.fu r2 = r2.a(r5)
                    com.tencent.mapsdk.internal.y r5 = com.tencent.mapsdk.internal.y.this
                    com.tencent.mapsdk.internal.fu r5 = r5.a(r6)
                    android.graphics.Rect r6 = new android.graphics.Rect
                    r6.<init>()
                    double r7 = r2.f30905a
                    double r9 = r5.f30905a
                    double r7 = java.lang.Math.min(r7, r9)
                    int r7 = (int) r7
                    r6.left = r7
                    double r7 = r2.f30905a
                    double r9 = r5.f30905a
                    double r7 = java.lang.Math.max(r7, r9)
                    int r7 = (int) r7
                    r6.right = r7
                    double r7 = r2.f30906b
                    double r9 = r5.f30906b
                    double r7 = java.lang.Math.min(r7, r9)
                    int r7 = (int) r7
                    r6.top = r7
                    double r7 = r2.f30906b
                    double r9 = r5.f30906b
                    double r7 = java.lang.Math.max(r7, r9)
                    int r2 = (int) r7
                    r6.bottom = r2
                    int r2 = r4
                    int r5 = r6.width()
                    if (r2 < r5) goto Lbb
                    int r2 = r5
                    int r5 = r6.height()
                    if (r2 < r5) goto Lbb
                    com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                    boolean r2 = com.tencent.mapsdk.internal.y.a(r2)
                    if (r2 != 0) goto La4
                    com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                    android.graphics.Rect r5 = r6
                    com.tencent.map.lib.models.GeoPoint r2 = com.tencent.mapsdk.internal.y.a(r2, r4, r5)
                    goto Lc2
                La4:
                    com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                    boolean r2 = com.tencent.mapsdk.internal.y.b(r2)
                    if (r2 == 0) goto Lb9
                    com.tencent.mapsdk.internal.y r2 = com.tencent.mapsdk.internal.y.this
                    com.tencent.mapsdk.internal.v r5 = r2.f33881b
                    com.tencent.mapsdk.internal.v$d r5 = r5.f33841r
                    if (r5 == 0) goto Lb9
                    com.tencent.map.lib.models.GeoPoint r2 = com.tencent.mapsdk.internal.y.a(r2, r4, r5)
                    goto Lc2
                Lb9:
                    r2 = r4
                    goto Lc2
                Lbb:
                    r2 = 1065437102(0x3f8147ae, float:1.01)
                    float r3 = r3 / r2
                    r2 = r4
                    goto Lf
                Lc2:
                    float r12 = java.lang.Math.max(r12, r3)
                    int r3 = r7
                    r4 = 60
                    if (r3 == r4) goto Ld1
                    com.tencent.mapsdk.internal.aa r4 = r8
                    r4.a(r3)
                Ld1:
                    com.tencent.mapsdk.internal.y r3 = com.tencent.mapsdk.internal.y.this
                    r3.c(r0)
                    com.tencent.mapsdk.internal.y r0 = com.tencent.mapsdk.internal.y.this
                    r0.a(r1)
                    com.tencent.mapsdk.internal.ey$a r0 = r9
                    if (r0 == 0) goto Le2
                    r0.a(r12, r2)     // Catch: java.lang.Exception -> Le2
                Le2:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.y.AnonymousClass1.a(javax.microedition.khronos.opengles.GL10):void");
            }
        });
        if (i162 != 60) {
            aaVar2.f30195e = 60;
        }
    }

    private Rect a(List<? extends Boundable> list, List<GeoPoint> list2) {
        int longitudeE6;
        int latitudeE6;
        int latitudeE62;
        Rect bound;
        int longitudeE62 = 0;
        if (list != null) {
            longitudeE6 = 0;
            latitudeE6 = 0;
            latitudeE62 = 0;
            for (Boundable boundable : list) {
                if (boundable != null && (bound = boundable.getBound(this)) != null) {
                    if (longitudeE62 == 0) {
                        longitudeE62 = bound.left;
                    }
                    if (longitudeE6 == 0) {
                        longitudeE6 = bound.right;
                    }
                    if (latitudeE6 == 0) {
                        latitudeE6 = bound.top;
                    }
                    if (latitudeE62 == 0) {
                        latitudeE62 = bound.bottom;
                    }
                    int i16 = bound.left;
                    if (i16 < longitudeE62) {
                        longitudeE62 = i16;
                    }
                    int i17 = bound.right;
                    if (i17 > longitudeE6) {
                        longitudeE6 = i17;
                    }
                    int i18 = bound.top;
                    if (i18 > latitudeE6) {
                        latitudeE6 = i18;
                    }
                    int i19 = bound.bottom;
                    if (i19 < latitudeE62) {
                        latitudeE62 = i19;
                    }
                }
            }
        } else {
            longitudeE6 = 0;
            latitudeE6 = 0;
            latitudeE62 = 0;
        }
        if (list2 != null) {
            for (GeoPoint geoPoint : list2) {
                if (geoPoint != null) {
                    if (longitudeE62 == 0) {
                        longitudeE62 = geoPoint.getLongitudeE6();
                    }
                    if (longitudeE6 == 0) {
                        longitudeE6 = geoPoint.getLongitudeE6();
                    }
                    if (latitudeE6 == 0) {
                        latitudeE6 = geoPoint.getLatitudeE6();
                    }
                    if (latitudeE62 == 0) {
                        latitudeE62 = geoPoint.getLatitudeE6();
                    }
                    if (geoPoint.getLongitudeE6() < longitudeE62) {
                        longitudeE62 = geoPoint.getLongitudeE6();
                    }
                    if (geoPoint.getLongitudeE6() > longitudeE6) {
                        longitudeE6 = geoPoint.getLongitudeE6();
                    }
                    if (geoPoint.getLatitudeE6() > latitudeE6) {
                        latitudeE6 = geoPoint.getLatitudeE6();
                    }
                    if (geoPoint.getLatitudeE6() < latitudeE62) {
                        latitudeE62 = geoPoint.getLatitudeE6();
                    }
                }
            }
        }
        return new Rect(longitudeE62, latitudeE6, longitudeE6, latitudeE62);
    }

    private GeoPoint a(GeoPoint geoPoint, Rect rect) {
        fu fuVarA;
        if (geoPoint == null || (fuVarA = a(geoPoint)) == null || rect == null) {
            return null;
        }
        return a(new fu(fuVarA.f30905a - ((rect.left - rect.right) * 0.5d), fuVarA.f30906b - ((rect.top - rect.bottom) * 0.5d)));
    }

    private GeoPoint a(GeoPoint geoPoint, v.d dVar) {
        fu fuVarA;
        if (geoPoint == null || (fuVarA = a(geoPoint)) == null || dVar == null) {
            return null;
        }
        double d16 = fuVarA.f30905a;
        double d17 = fuVarA.f30906b;
        Rect rect = new Rect(this.f33882c.f31956r);
        int iWidth = rect.width();
        int iHeight = rect.height();
        float f16 = dVar.f33864a + 0.5f;
        float f17 = dVar.f33865b + 0.5f;
        double d18 = f16;
        if (d18 < 0.25d) {
            d16 += (0.25d - d18) * iWidth;
        } else if (d18 > 0.75d) {
            d16 -= (d18 - 0.75d) * iWidth;
        }
        double d19 = f17;
        if (d19 < 0.25d) {
            d17 += (0.25d - d19) * iHeight;
        } else if (d19 > 0.75d) {
            d17 -= (d19 - 0.75d) * iHeight;
        }
        return a(new fu(d16, d17));
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0166  */
    @Override // com.tencent.mapsdk.internal.ey
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float a(com.tencent.tencentmap.mapsdk.maps.model.LatLng r32, com.tencent.tencentmap.mapsdk.maps.model.LatLng r33, int r34, int r35, int r36, int r37, com.tencent.tencentmap.mapsdk.maps.model.LatLng r38) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.y.a(com.tencent.tencentmap.mapsdk.maps.model.LatLng, com.tencent.tencentmap.mapsdk.maps.model.LatLng, int, int, int, int, com.tencent.tencentmap.mapsdk.maps.model.LatLng):float");
    }

    private static LatLng a(Context context, fu fuVar) {
        double dA = hs.a(context) * 2.6843546E8f;
        double d16 = dA / 2.0d;
        return new LatLng((Math.asin(1.0d - (2.0d / (Math.pow(2.718281828459045d, ((fuVar.f30906b - d16) / 0.5d) / (dA / 6.283185307179586d)) + 1.0d))) * 180.0d) / 3.141592653589793d, (fuVar.f30905a - d16) / (dA / 360.0d));
    }

    @Override // com.tencent.mapsdk.internal.ey
    public final fu a(Context context, LatLng latLng) {
        double dA = hs.a(context) * 2.6843546E8f;
        double d16 = dA / 2.0d;
        double dMin = Math.min(Math.max(Math.sin(latLng.latitude * 0.017453292519943295d), -0.9999d), 0.9999d);
        return new fu((latLng.longitude * (dA / 360.0d)) + d16, d16 + (Math.log((dMin + 1.0d) / (1.0d - dMin)) * (dA / 6.283185307179586d) * 0.5d));
    }

    @Override // com.tencent.mapsdk.internal.ey
    public final LatLng a(gc gcVar) {
        return b(gcVar);
    }

    public static fu a(v vVar, GeoPoint geoPoint) {
        if (geoPoint == null) {
            return null;
        }
        int i16 = vVar.f33827d >> 1;
        double d16 = vVar.f33828e;
        double d17 = vVar.f33829f;
        double dMin = Math.min(Math.max(Math.sin((geoPoint.getLatitudeE6() / 1000000.0d) * 0.017453292519943295d), -0.9999d), 0.9999d);
        double d18 = i16;
        return new fu(((geoPoint.getLongitudeE6() / 1000000.0d) * d16) + d18, d18 + (Math.log((dMin + 1.0d) / (1.0d - dMin)) * d17 * 0.5d));
    }

    public static /* synthetic */ Rect a(y yVar, List list, List list2) {
        int longitudeE6;
        int latitudeE6;
        int latitudeE62;
        Rect bound;
        int longitudeE62 = 0;
        if (list != null) {
            Iterator it = list.iterator();
            longitudeE6 = 0;
            latitudeE6 = 0;
            latitudeE62 = 0;
            while (it.hasNext()) {
                Boundable boundable = (Boundable) it.next();
                if (boundable != null && (bound = boundable.getBound(yVar)) != null) {
                    if (longitudeE62 == 0) {
                        longitudeE62 = bound.left;
                    }
                    if (longitudeE6 == 0) {
                        longitudeE6 = bound.right;
                    }
                    if (latitudeE6 == 0) {
                        latitudeE6 = bound.top;
                    }
                    if (latitudeE62 == 0) {
                        latitudeE62 = bound.bottom;
                    }
                    int i16 = bound.left;
                    if (i16 < longitudeE62) {
                        longitudeE62 = i16;
                    }
                    int i17 = bound.right;
                    if (i17 > longitudeE6) {
                        longitudeE6 = i17;
                    }
                    int i18 = bound.top;
                    if (i18 > latitudeE6) {
                        latitudeE6 = i18;
                    }
                    int i19 = bound.bottom;
                    if (i19 < latitudeE62) {
                        latitudeE62 = i19;
                    }
                }
            }
        } else {
            longitudeE6 = 0;
            latitudeE6 = 0;
            latitudeE62 = 0;
        }
        if (list2 != null) {
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                GeoPoint geoPoint = (GeoPoint) it5.next();
                if (geoPoint != null) {
                    if (longitudeE62 == 0) {
                        longitudeE62 = geoPoint.getLongitudeE6();
                    }
                    if (longitudeE6 == 0) {
                        longitudeE6 = geoPoint.getLongitudeE6();
                    }
                    if (latitudeE6 == 0) {
                        latitudeE6 = geoPoint.getLatitudeE6();
                    }
                    if (latitudeE62 == 0) {
                        latitudeE62 = geoPoint.getLatitudeE6();
                    }
                    if (geoPoint.getLongitudeE6() < longitudeE62) {
                        longitudeE62 = geoPoint.getLongitudeE6();
                    }
                    if (geoPoint.getLongitudeE6() > longitudeE6) {
                        longitudeE6 = geoPoint.getLongitudeE6();
                    }
                    if (geoPoint.getLatitudeE6() > latitudeE6) {
                        latitudeE6 = geoPoint.getLatitudeE6();
                    }
                    if (geoPoint.getLatitudeE6() < latitudeE62) {
                        latitudeE62 = geoPoint.getLatitudeE6();
                    }
                }
            }
        }
        return new Rect(longitudeE62, latitudeE6, longitudeE6, latitudeE62);
    }

    public static /* synthetic */ boolean a(y yVar) {
        v.d dVar = yVar.f33881b.f33841r;
        if (dVar != null) {
            return (dVar.f33864a == 0.0f && dVar.f33865b == 0.0f) ? false : true;
        }
        return false;
    }

    public static /* synthetic */ GeoPoint a(y yVar, GeoPoint geoPoint, Rect rect) {
        fu fuVarA = yVar.a(geoPoint);
        if (fuVarA == null || rect == null) {
            return null;
        }
        return yVar.a(new fu(fuVarA.f30905a - ((rect.left - rect.right) * 0.5d), fuVarA.f30906b - ((rect.top - rect.bottom) * 0.5d)));
    }

    public static /* synthetic */ GeoPoint a(y yVar, GeoPoint geoPoint, v.d dVar) {
        fu fuVarA = yVar.a(geoPoint);
        if (fuVarA == null || dVar == null) {
            return null;
        }
        double d16 = fuVarA.f30905a;
        double d17 = fuVarA.f30906b;
        Rect rect = new Rect(yVar.f33882c.f31956r);
        int iWidth = rect.width();
        int iHeight = rect.height();
        float f16 = dVar.f33864a + 0.5f;
        float f17 = dVar.f33865b + 0.5f;
        double d18 = f16;
        if (d18 < 0.25d) {
            d16 += (0.25d - d18) * iWidth;
        } else if (d18 > 0.75d) {
            d16 -= (d18 - 0.75d) * iWidth;
        }
        double d19 = f17;
        if (d19 < 0.25d) {
            d17 += (0.25d - d19) * iHeight;
        } else if (d19 > 0.75d) {
            d17 -= (d19 - 0.75d) * iHeight;
        }
        return yVar.a(new fu(d16, d17));
    }
}
