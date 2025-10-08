package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.map.lib.callbacks.TileOverlayCallback;
import com.tencent.map.lib.models.AggregationOverlayInfo;
import com.tencent.map.lib.models.AnnocationText;
import com.tencent.map.lib.models.AnnocationTextResult;
import com.tencent.map.lib.models.ArcLineOverlayInfo;
import com.tencent.map.lib.models.CircleInfo;
import com.tencent.map.lib.models.CityTrafficInfo;
import com.tencent.map.lib.models.DataSource;
import com.tencent.map.lib.models.GLModelInfo;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.lib.models.GroundOverlayInfo;
import com.tencent.map.lib.models.HeatmapInfo;
import com.tencent.map.lib.models.IndoorCellInfo;
import com.tencent.map.lib.models.IntersectionOverlayInfo;
import com.tencent.map.lib.models.MapTileID;
import com.tencent.map.lib.models.MarkerInfo;
import com.tencent.map.lib.models.MaskLayer;
import com.tencent.map.lib.models.PolygonInfo;
import com.tencent.map.lib.models.ScatterPlotInfo;
import com.tencent.map.lib.models.TrailOverlayInfo;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.engine.jni.JNI;
import com.tencent.mapsdk.engine.jni.models.TappedElement;
import com.tencent.mapsdk.internal.la;
import com.tencent.mapsdk.internal.ne;
import com.tencent.mapsdk.internal.qv;
import com.tencent.mapsdk.internal.v;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.Language;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.LightColor;
import com.tencent.tencentmap.mapsdk.maps.model.LightDirection;
import com.tencent.tencentmap.mapsdk.maps.model.LightType;
import com.tencent.tencentmap.mapsdk.maps.model.MapPoi;
import com.tencent.tencentmap.mapsdk.maps.model.MapRouteSection;
import com.tencent.tencentmap.mapsdk.maps.model.Marker;
import com.tencent.tencentmap.mapsdk.maps.model.PolylineOptions;
import com.tencent.tencentmap.mapsdk.maps.model.TrafficStyle;
import com.tencent.tencentmap.mapsdk.maps.model.VectorHeatAggregationUnit;
import com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public final class tk implements bq, bs, os, ot, ox, oz, pb, pc, pd, pe {

    /* renamed from: a */
    public static final int f33068a = 0;

    /* renamed from: b */
    public static final int f33069b = -1;

    /* renamed from: c */
    public static final int f33070c = -9;

    /* renamed from: n */
    private static final int f33071n = 256;

    /* renamed from: o */
    private static final int f33072o = -14803236;

    /* renamed from: p */
    private static final int f33073p = -13752731;

    /* renamed from: q */
    private static final int f33074q = -15611905;

    /* renamed from: r */
    private static final int f33075r = -14650226;

    /* renamed from: s */
    private static final int f33076s = -11088785;

    /* renamed from: t */
    private static final int f33077t = -9906011;

    /* renamed from: u */
    private static final int f33078u = -11635864;

    /* renamed from: v */
    private static final int f33079v = -16777063;

    /* renamed from: w */
    private static final int f33080w = -16777063;

    /* renamed from: d */
    public JNI f33081d;

    /* renamed from: e */
    public volatile long f33082e;

    /* renamed from: f */
    public op f33083f;

    /* renamed from: g */
    public lw f33084g;

    /* renamed from: h */
    public final lv f33085h;

    /* renamed from: i */
    public ox f33086i;

    /* renamed from: j */
    public ne f33087j;

    /* renamed from: k */
    long f33088k;

    /* renamed from: l */
    public long f33089l;

    /* renamed from: m */
    public final Object f33090m;

    /* renamed from: x */
    private float f33091x;

    /* renamed from: y */
    private String f33092y;

    /* renamed from: z */
    private final ReentrantLock f33093z;

    /* renamed from: com.tencent.mapsdk.internal.tk$10 */
    public class AnonymousClass10 implements CallbackRunnable<Boolean> {
        public AnonymousClass10() {
        }

        private Boolean a() {
            if (0 == tk.this.f33082e) {
                return Boolean.FALSE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeNeedDispaly(tkVar.f33082e));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Boolean run() {
            if (0 == tk.this.f33082e) {
                return Boolean.FALSE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeNeedDispaly(tkVar.f33082e));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$100 */
    public class AnonymousClass100 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ List f33096a;

        public AnonymousClass100(List list) {
            this.f33096a = list;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetIndoorCellInfo(tkVar.f33082e, this.f33096a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$101 */
    public class AnonymousClass101 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ PolygonInfo f33098a;

        public AnonymousClass101(PolygonInfo polygonInfo) {
            this.f33098a = polygonInfo;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            JNI jni = tkVar.f33081d;
            long j16 = tkVar.f33082e;
            PolygonInfo polygonInfo = this.f33098a;
            jni.nativeUpdatePolygon(j16, polygonInfo.polygonId, polygonInfo.borderLineId, polygonInfo);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$102 */
    public class AnonymousClass102 implements ne.a {
        public AnonymousClass102() {
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeResetIndoorCellInfo(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$103 */
    public class AnonymousClass103 implements CallbackRunnable<Object> {

        /* renamed from: a */
        final /* synthetic */ ne.a f33101a;

        public AnonymousClass103(ne.a aVar) {
            aVar = aVar;
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final Object run() {
            aVar.a(null);
            return null;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$104 */
    public class AnonymousClass104 implements CallbackRunnable<Object> {

        /* renamed from: a */
        final /* synthetic */ ne.a f33103a;

        public AnonymousClass104(ne.a aVar) {
            aVar = aVar;
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final Object run() {
            aVar.a(null);
            return null;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$105 */
    public class AnonymousClass105 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ CallbackRunnable f33105a;

        public AnonymousClass105(CallbackRunnable callbackRunnable) {
            callbackRunnable = callbackRunnable;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            callbackRunnable.run();
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$106 */
    public class AnonymousClass106 implements CallbackRunnable<Boolean> {
        public AnonymousClass106() {
        }

        private Boolean a() {
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeDrawFrame(tkVar.f33082e));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Boolean run() {
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeDrawFrame(tkVar.f33082e));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$107 */
    public class AnonymousClass107 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33108a;

        /* renamed from: b */
        final /* synthetic */ int f33109b;

        /* renamed from: c */
        final /* synthetic */ boolean f33110c;

        /* renamed from: d */
        final /* synthetic */ int[] f33111d;

        public AnonymousClass107(int i16, int i17, boolean z16, int[] iArr) {
            this.f33108a = i16;
            this.f33109b = i17;
            this.f33110c = z16;
            this.f33111d = iArr;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0 || this.f33108a < 0) {
                return;
            }
            tk tkVar = tk.this;
            if (tkVar.f33087j == null) {
                return;
            }
            tkVar.f33081d.nativeSetPolygonHidden(tkVar.f33082e, this.f33108a, this.f33109b, this.f33110c, this.f33111d);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$108 */
    public class AnonymousClass108 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33113a;

        /* renamed from: b */
        final /* synthetic */ int f33114b;

        /* renamed from: c */
        final /* synthetic */ int[] f33115c;

        public AnonymousClass108(int i16, int i17, int[] iArr) {
            this.f33113a = i16;
            this.f33114b = i17;
            this.f33115c = iArr;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0 || this.f33113a < 0) {
                return;
            }
            tk tkVar = tk.this;
            if (tkVar.f33087j == null) {
                return;
            }
            tkVar.f33081d.nativeDeletePolygon(tkVar.f33082e, this.f33113a, this.f33114b, this.f33115c);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$109 */
    public class AnonymousClass109 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ MaskLayer f33117a;

        public AnonymousClass109(MaskLayer maskLayer) {
            this.f33117a = maskLayer;
        }

        private Integer a() {
            if (tk.this.f33082e == 0) {
                return 0;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeAddMaskLayer(tkVar.f33082e, this.f33117a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (tk.this.f33082e == 0) {
                return 0;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeAddMaskLayer(tkVar.f33082e, this.f33117a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$11 */
    public class AnonymousClass11 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33119a;

        public AnonymousClass11(boolean z16) {
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 == tk.this.f33082e) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetNeedDisplay(tkVar.f33082e, z);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$110 */
    public class AnonymousClass110 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33121a;

        /* renamed from: b */
        final /* synthetic */ int f33122b;

        public AnonymousClass110(int i16, int i17) {
            this.f33121a = i16;
            this.f33122b = i17;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeUpdateMaskLayer(tkVar.f33082e, this.f33121a, this.f33122b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$111 */
    public class AnonymousClass111 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33124a;

        public AnonymousClass111(int i16) {
            this.f33124a = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeRemoveMaskLayer(tkVar.f33082e, this.f33124a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$112 */
    public class AnonymousClass112 implements CallbackRunnable<GeoPoint> {

        /* renamed from: a */
        final /* synthetic */ byte[] f33126a;

        /* renamed from: b */
        final /* synthetic */ float f33127b;

        /* renamed from: c */
        final /* synthetic */ float f33128c;

        public AnonymousClass112(byte[] bArr, float f16, float f17) {
            this.f33126a = bArr;
            this.f33127b = f16;
            this.f33128c = f17;
        }

        private GeoPoint a() {
            if (tk.this.f33082e == 0) {
                return new GeoPoint();
            }
            double[] dArr = new double[2];
            tk tkVar = tk.this;
            tkVar.f33081d.nativeFromScreenLocation(tkVar.f33082e, this.f33126a, this.f33127b, this.f33128c, dArr);
            return new GeoPoint((int) (dArr[1] * 1000000.0d), (int) (dArr[0] * 1000000.0d));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ GeoPoint run() {
            if (tk.this.f33082e == 0) {
                return new GeoPoint();
            }
            double[] dArr = new double[2];
            tk tkVar = tk.this;
            tkVar.f33081d.nativeFromScreenLocation(tkVar.f33082e, this.f33126a, this.f33127b, this.f33128c, dArr);
            return new GeoPoint((int) (dArr[1] * 1000000.0d), (int) (dArr[0] * 1000000.0d));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$113 */
    public class AnonymousClass113 implements CallbackRunnable<PointF> {

        /* renamed from: a */
        final /* synthetic */ byte[] f33130a = null;

        /* renamed from: b */
        final /* synthetic */ double f33131b;

        /* renamed from: c */
        final /* synthetic */ double f33132c;

        public AnonymousClass113(double d16, double d17) {
            d = d16;
            d = d17;
        }

        private PointF a() {
            if (tk.this.f33082e == 0) {
                return new PointF();
            }
            float[] fArr = new float[2];
            tk tkVar = tk.this;
            tkVar.f33081d.nativeToScreenLocation(tkVar.f33082e, this.f33130a, d, d, fArr);
            return new PointF(fArr[0], fArr[1]);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ PointF run() {
            if (tk.this.f33082e == 0) {
                return new PointF();
            }
            float[] fArr = new float[2];
            tk tkVar = tk.this;
            tkVar.f33081d.nativeToScreenLocation(tkVar.f33082e, this.f33130a, d, d, fArr);
            return new PointF(fArr[0], fArr[1]);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$114 */
    public class AnonymousClass114 implements CallbackRunnable<GeoPoint[]> {

        /* renamed from: a */
        final /* synthetic */ GeoPoint[] f33134a;

        public AnonymousClass114(GeoPoint[] geoPointArr) {
            geoPointArr = geoPointArr;
        }

        private GeoPoint[] a() {
            if (tk.this.f33082e == 0) {
                return geoPointArr;
            }
            double[] dArr = new double[8];
            tk tkVar = tk.this;
            tkVar.f33081d.nativeFromMapSight(tkVar.f33082e, dArr);
            return new GeoPoint[]{new GeoPoint((int) (dArr[1] * 1000000.0d), (int) (dArr[0] * 1000000.0d)), new GeoPoint((int) (dArr[3] * 1000000.0d), (int) (dArr[2] * 1000000.0d)), new GeoPoint((int) (dArr[5] * 1000000.0d), (int) (dArr[4] * 1000000.0d)), new GeoPoint((int) (dArr[7] * 1000000.0d), (int) (dArr[6] * 1000000.0d))};
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ GeoPoint[] run() {
            if (tk.this.f33082e == 0) {
                return geoPointArr;
            }
            double[] dArr = new double[8];
            tk tkVar = tk.this;
            tkVar.f33081d.nativeFromMapSight(tkVar.f33082e, dArr);
            return new GeoPoint[]{new GeoPoint((int) (dArr[1] * 1000000.0d), (int) (dArr[0] * 1000000.0d)), new GeoPoint((int) (dArr[3] * 1000000.0d), (int) (dArr[2] * 1000000.0d)), new GeoPoint((int) (dArr[5] * 1000000.0d), (int) (dArr[4] * 1000000.0d)), new GeoPoint((int) (dArr[7] * 1000000.0d), (int) (dArr[6] * 1000000.0d))};
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$115 */
    public class AnonymousClass115 implements CallbackRunnable<Boolean> {

        /* renamed from: a */
        final /* synthetic */ String f33136a;

        public AnonymousClass115(String str) {
            this.f33136a = str;
        }

        private Boolean a() {
            if (tk.this.f33082e == 0) {
                return Boolean.FALSE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeHasStreetRoad(tkVar.f33082e, this.f33136a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Boolean run() {
            if (tk.this.f33082e == 0) {
                return Boolean.FALSE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeHasStreetRoad(tkVar.f33082e, this.f33136a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$116 */
    public class AnonymousClass116 implements ne.a {
        public AnonymousClass116() {
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeShowStreetRoad(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$117 */
    public class AnonymousClass117 implements CallbackRunnable<Integer> {
        public AnonymousClass117() {
        }

        private Integer a() {
            if (tk.this.f33082e == 0) {
                return -1;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeClearCache(tkVar.f33082e));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (tk.this.f33082e == 0) {
                return -1;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeClearCache(tkVar.f33082e));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$118 */
    public class AnonymousClass118 implements ne.a {
        public AnonymousClass118() {
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeHideStreetRoad(tkVar.f33082e);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$119 */
    public class AnonymousClass119 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33141a;

        public AnonymousClass119(boolean z16) {
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetSatelliteEnabled(tkVar.f33082e, z);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$12 */
    public class AnonymousClass12 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33143a;

        public AnonymousClass12(int i16) {
            i = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 == tk.this.f33082e) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetMaxScaleLevel(tkVar.f33082e, i);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$120 */
    public class AnonymousClass120 implements ne.a {
        public AnonymousClass120() {
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeShowTraffic(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$121 */
    public class AnonymousClass121 implements ne.a {
        public AnonymousClass121() {
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeHideTraffic(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$122 */
    public class AnonymousClass122 implements CallbackRunnable<String> {

        /* renamed from: a */
        final /* synthetic */ GeoPoint f33147a;

        public AnonymousClass122(GeoPoint geoPoint) {
            geoPoint = geoPoint;
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        /* renamed from: a */
        public String run() {
            if (tk.this.f33082e == 0) {
                return "";
            }
            tk tkVar = tk.this;
            byte[] bArrNativeGetCityName = tkVar.f33081d.nativeGetCityName(tkVar.f33082e, geoPoint);
            if (bArrNativeGetCityName != null) {
                try {
                    return new String(bArrNativeGetCityName, "GBK").trim();
                } catch (UnsupportedEncodingException unused) {
                }
            }
            return "";
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$123 */
    public class AnonymousClass123 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ String f33149a;

        public AnonymousClass123(String str) {
            this.f33149a = str;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeUpdateMapResource(tkVar.f33082e, this.f33149a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$124 */
    public class AnonymousClass124 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ qv f33151a;

        public AnonymousClass124(qv qvVar) {
            this.f33151a = qvVar;
        }

        private Integer a() {
            qv qvVar = this.f33151a;
            if (qvVar == null) {
                return -1;
            }
            int i16 = qvVar.f32509s;
            return i16 != -1 ? Integer.valueOf(i16) : Integer.valueOf(tk.a(tk.this, qvVar));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            qv qvVar = this.f33151a;
            if (qvVar == null) {
                return -1;
            }
            int i16 = qvVar.f32509s;
            return i16 != -1 ? Integer.valueOf(i16) : Integer.valueOf(tk.a(tk.this, qvVar));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$125 */
    public class AnonymousClass125 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ qv f33153a;

        public AnonymousClass125(qv qvVar) {
            this.f33153a = qvVar;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            qv qvVar = this.f33153a;
            if (qvVar == null || qvVar.f32509s == -1) {
                return;
            }
            tk.a(tk.this, qvVar);
            tk tkVar = tk.this;
            qv qvVar2 = this.f33153a;
            if (tkVar.f33082e != 0) {
                tkVar.a(tkVar.new AnonymousClass132(qvVar2));
            }
            tk tkVar2 = tk.this;
            tkVar2.a(tkVar2.new AnonymousClass131(this.f33153a));
            tk tkVar3 = tk.this;
            qv qvVar3 = this.f33153a;
            if (tkVar3.f33082e != 0) {
                tkVar3.a(tkVar3.new AnonymousClass133(qvVar3));
            }
            qv qvVar4 = this.f33153a;
            if (qvVar4.f32504b.E) {
                tk tkVar4 = tk.this;
                if (tkVar4.f33082e != 0) {
                    tkVar4.a(tkVar4.new AnonymousClass137(qvVar4));
                }
            } else {
                tk tkVar5 = tk.this;
                if (tkVar5.f33082e != 0) {
                    tkVar5.a(tkVar5.new AnonymousClass136(qvVar4));
                }
            }
            tk tkVar6 = tk.this;
            qv qvVar5 = this.f33153a;
            if (tkVar6.f33082e != 0) {
                tkVar6.a(tkVar6.new AnonymousClass135(qvVar5));
            }
            if (!hr.a(this.f33153a.f32504b.H)) {
                tk tkVar7 = tk.this;
                qv qvVar6 = this.f33153a;
                if (tkVar7.f33082e != 0) {
                    tkVar7.a(tkVar7.new AnonymousClass134(qvVar6));
                }
            }
            tk tkVar8 = tk.this;
            tkVar8.a(tkVar8.new AnonymousClass40(this.f33153a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$126 */
    public class AnonymousClass126 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ qv f33155a;

        /* renamed from: b */
        final /* synthetic */ int f33156b;

        /* renamed from: c */
        final /* synthetic */ boolean f33157c;

        /* renamed from: d */
        final /* synthetic */ boolean f33158d;

        /* renamed from: e */
        final /* synthetic */ int[] f33159e;

        /* renamed from: f */
        final /* synthetic */ int[] f33160f;

        public AnonymousClass126(qv qvVar, int i16, boolean z16, boolean z17, int[] iArr, int[] iArr2) {
            this.f33155a = qvVar;
            this.f33156b = i16;
            this.f33157c = z16;
            this.f33158d = z17;
            this.f33159e = iArr;
            this.f33160f = iArr2;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0038  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private java.lang.Integer a() {
            /*
                r26 = this;
                r0 = r26
                com.tencent.mapsdk.internal.tk r1 = com.tencent.mapsdk.internal.tk.this
                com.tencent.mapsdk.engine.jni.JNI r2 = r1.f33081d
                long r3 = r1.f33082e
                com.tencent.mapsdk.internal.qv r1 = r0.f33155a
                int r5 = r1.f32509s
                int[] r6 = r1.f32506p
                int[] r7 = r1.f32505d
                com.tencent.mapsdk.internal.fy r1 = r1.f32504b
                java.util.ArrayList<com.tencent.map.lib.models.GeoPoint> r1 = r1.f30951m
                r8 = 0
                com.tencent.map.lib.models.GeoPoint[] r9 = new com.tencent.map.lib.models.GeoPoint[r8]
                java.lang.Object[] r1 = r1.toArray(r9)
                com.tencent.map.lib.models.GeoPoint[] r1 = (com.tencent.map.lib.models.GeoPoint[]) r1
                com.tencent.mapsdk.internal.qv r9 = r0.f33155a
                com.tencent.mapsdk.internal.fy r10 = r9.f32504b
                int[] r11 = r10.f30956r
                if (r11 == 0) goto L38
                int r12 = r11.length
                if (r12 <= 0) goto L38
                r8 = r11[r8]
                r11 = 33
                if (r8 != r11) goto L31
                java.lang.String r8 = "color_point_texture.png"
                goto L47
            L31:
                r11 = 20
                if (r8 != r11) goto L38
                java.lang.String r8 = "color_texture_line_v2.png"
                goto L47
            L38:
                java.lang.String r8 = r10.f30963y
                boolean r8 = com.tencent.mapsdk.internal.hr.a(r8)
                if (r8 == 0) goto L43
                java.lang.String r8 = "color_texture_flat_style.png"
                goto L47
            L43:
                com.tencent.mapsdk.internal.fy r8 = r9.f32504b
                java.lang.String r8 = r8.f30963y
            L47:
                r9 = r8
                com.tencent.mapsdk.internal.qv r8 = r0.f33155a
                com.tencent.mapsdk.internal.fy r10 = r8.f32504b
                float r11 = r10.f30962x
                int r12 = r0.f33156b
                boolean r13 = r0.f33157c
                boolean r14 = r0.f33158d
                boolean r15 = r10.B
                boolean r10 = r10.O
                int r8 = r8.getZIndex()
                float r8 = (float) r8
                r16 = r8
                com.tencent.mapsdk.internal.qv r8 = r0.f33155a
                r17 = r10
                com.tencent.mapsdk.internal.fy r10 = r8.f32504b
                r18 = r15
                boolean r15 = r10.f30960v
                r19 = r15
                int[] r15 = r10.f30957s
                r20 = r15
                int[] r15 = r0.f33159e
                r21 = r15
                float r15 = r10.f30959u
                r22 = r15
                int[] r15 = r0.f33160f
                if (r10 != 0) goto L7e
                r10 = 1065353216(0x3f800000, float:1.0)
                goto L80
            L7e:
                float r10 = r10.A
            L80:
                r25 = r10
                int r23 = r8.getLevel()
                com.tencent.mapsdk.internal.qv r8 = r0.f33155a
                boolean r24 = r8.isVisible()
                r8 = r1
                r1 = r17
                r10 = r11
                r11 = r12
                r12 = r13
                r13 = r14
                r14 = r18
                r17 = r19
                r18 = r20
                r19 = r21
                r20 = r22
                r21 = r15
                r15 = r1
                r22 = r25
                int r1 = r2.nativeCreateOrUpdateLine(r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.tk.AnonymousClass126.a():java.lang.Integer");
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0038  */
        @Override // com.tencent.map.tools.CallbackRunnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final /* synthetic */ java.lang.Integer run() {
            /*
                r26 = this;
                r0 = r26
                com.tencent.mapsdk.internal.tk r1 = com.tencent.mapsdk.internal.tk.this
                com.tencent.mapsdk.engine.jni.JNI r2 = r1.f33081d
                long r3 = r1.f33082e
                com.tencent.mapsdk.internal.qv r1 = r0.f33155a
                int r5 = r1.f32509s
                int[] r6 = r1.f32506p
                int[] r7 = r1.f32505d
                com.tencent.mapsdk.internal.fy r1 = r1.f32504b
                java.util.ArrayList<com.tencent.map.lib.models.GeoPoint> r1 = r1.f30951m
                r8 = 0
                com.tencent.map.lib.models.GeoPoint[] r9 = new com.tencent.map.lib.models.GeoPoint[r8]
                java.lang.Object[] r1 = r1.toArray(r9)
                com.tencent.map.lib.models.GeoPoint[] r1 = (com.tencent.map.lib.models.GeoPoint[]) r1
                com.tencent.mapsdk.internal.qv r9 = r0.f33155a
                com.tencent.mapsdk.internal.fy r10 = r9.f32504b
                int[] r11 = r10.f30956r
                if (r11 == 0) goto L38
                int r12 = r11.length
                if (r12 <= 0) goto L38
                r8 = r11[r8]
                r11 = 33
                if (r8 != r11) goto L31
                java.lang.String r8 = "color_point_texture.png"
                goto L47
            L31:
                r11 = 20
                if (r8 != r11) goto L38
                java.lang.String r8 = "color_texture_line_v2.png"
                goto L47
            L38:
                java.lang.String r8 = r10.f30963y
                boolean r8 = com.tencent.mapsdk.internal.hr.a(r8)
                if (r8 == 0) goto L43
                java.lang.String r8 = "color_texture_flat_style.png"
                goto L47
            L43:
                com.tencent.mapsdk.internal.fy r8 = r9.f32504b
                java.lang.String r8 = r8.f30963y
            L47:
                r9 = r8
                com.tencent.mapsdk.internal.qv r8 = r0.f33155a
                com.tencent.mapsdk.internal.fy r10 = r8.f32504b
                float r11 = r10.f30962x
                int r12 = r0.f33156b
                boolean r13 = r0.f33157c
                boolean r14 = r0.f33158d
                boolean r15 = r10.B
                boolean r10 = r10.O
                int r8 = r8.getZIndex()
                float r8 = (float) r8
                r16 = r8
                com.tencent.mapsdk.internal.qv r8 = r0.f33155a
                r17 = r10
                com.tencent.mapsdk.internal.fy r10 = r8.f32504b
                r18 = r15
                boolean r15 = r10.f30960v
                r19 = r15
                int[] r15 = r10.f30957s
                r20 = r15
                int[] r15 = r0.f33159e
                r21 = r15
                float r15 = r10.f30959u
                r22 = r15
                int[] r15 = r0.f33160f
                if (r10 != 0) goto L7e
                r10 = 1065353216(0x3f800000, float:1.0)
                goto L80
            L7e:
                float r10 = r10.A
            L80:
                r25 = r10
                int r23 = r8.getLevel()
                com.tencent.mapsdk.internal.qv r8 = r0.f33155a
                boolean r24 = r8.isVisible()
                r8 = r1
                r1 = r17
                r10 = r11
                r11 = r12
                r12 = r13
                r13 = r14
                r14 = r18
                r17 = r19
                r18 = r20
                r19 = r21
                r20 = r22
                r21 = r15
                r15 = r1
                r22 = r25
                int r1 = r2.nativeCreateOrUpdateLine(r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.tk.AnonymousClass126.run():java.lang.Object");
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$127 */
    public class AnonymousClass127 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ qv f33162a;

        public AnonymousClass127(qv qvVar) {
            this.f33162a = qvVar;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            int i16;
            if (tk.this.f33082e == 0 || (i16 = this.f33162a.f32509s) == -1) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetLineSelected(tkVar.f33082e, i16, this.f33162a.isSelected());
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$128 */
    public class AnonymousClass128 implements ne.a {
        public AnonymousClass128() {
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeLockEngine(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$129 */
    public class AnonymousClass129 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33165a;

        /* renamed from: b */
        final /* synthetic */ boolean f33166b;

        public AnonymousClass129(int i16, boolean z16) {
            this.f33165a = i16;
            this.f33166b = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (this.f33165a == -1) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeDeleteLine(tkVar.f33082e, this.f33165a, this.f33166b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$13 */
    public class AnonymousClass13 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33168a;

        /* renamed from: b */
        final /* synthetic */ int f33169b;

        /* renamed from: c */
        final /* synthetic */ int f33170c;

        /* renamed from: d */
        final /* synthetic */ int f33171d;

        /* renamed from: e */
        final /* synthetic */ int f33172e;

        public AnonymousClass13(int i16, int i17, int i18, int i19, int i26) {
            this.f33168a = i16;
            this.f33169b = i17;
            this.f33170c = i18;
            this.f33171d = i19;
            this.f33172e = i26;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeCheckTrafficBlockCache(tkVar.f33082e, this.f33168a, this.f33169b, this.f33170c, this.f33171d, this.f33172e);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$130 */
    public class AnonymousClass130 implements CallbackRunnable<Boolean> {

        /* renamed from: a */
        final /* synthetic */ int f33174a;

        /* renamed from: b */
        final /* synthetic */ float f33175b;

        /* renamed from: c */
        final /* synthetic */ float f33176c;

        public AnonymousClass130(int i16, float f16, float f17) {
            i = i16;
            f = f16;
            f = f17;
        }

        private Boolean a() {
            return Boolean.valueOf(tk.this.f33081d.nativeOnTapLine(i, f, f));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Boolean run() {
            return Boolean.valueOf(tk.this.f33081d.nativeOnTapLine(i, f, f));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$131 */
    public class AnonymousClass131 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ qv f33178a;

        public AnonymousClass131(qv qvVar) {
            this.f33178a = qvVar;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            qv.a aVar;
            qv qvVar = this.f33178a;
            int i16 = qvVar.f32509s;
            if (i16 == -1 || (aVar = qvVar.f32510t) == null) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetTurnArrow(tkVar.f33082e, i16, this.f33178a.f32504b.f30951m, aVar.f32517a, aVar.f32518b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$132 */
    public class AnonymousClass132 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ qv f33180a;

        public AnonymousClass132(qv qvVar) {
            this.f33180a = qvVar;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            qv qvVar = this.f33180a;
            int i16 = qvVar.f32509s;
            if (i16 == -1) {
                return;
            }
            fy fyVar = qvVar.f32504b;
            int[] iArr = {fyVar.f30949J, fyVar.K};
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetTurnArrowStyle(tkVar.f33082e, i16, iArr[0], iArr[1]);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$133 */
    public class AnonymousClass133 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ qv f33182a;

        public AnonymousClass133(qv qvVar) {
            this.f33182a = qvVar;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            int i16 = this.f33182a.f32509s;
            if (i16 == -1) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetLineDrawArrow(tkVar.f33082e, i16, this.f33182a.f32504b.f30961w);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$134 */
    public class AnonymousClass134 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ qv f33184a;

        public AnonymousClass134(qv qvVar) {
            this.f33184a = qvVar;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            int i16 = this.f33184a.f32509s;
            if (i16 == -1) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetLineDirectionArrowTextureName(tkVar.f33082e, i16, this.f33184a.f32504b.H);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$135 */
    public class AnonymousClass135 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ qv f33186a;

        public AnonymousClass135(qv qvVar) {
            this.f33186a = qvVar;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            int i16 = this.f33186a.f32509s;
            if (i16 == -1) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetDrawCap(tkVar.f33082e, i16, this.f33186a.f32504b.f30964z);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$136 */
    public class AnonymousClass136 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ qv f33188a;

        public AnonymousClass136(qv qvVar) {
            this.f33188a = qvVar;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            GeoPoint geoPoint;
            qv qvVar = this.f33188a;
            int i16 = qvVar.f32509s;
            if (i16 == -1 || (geoPoint = qvVar.f32508r) == null) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeLineInsertPoint(tkVar.f33082e, i16, geoPoint, this.f33188a.f32507q);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$137 */
    public class AnonymousClass137 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ qv f33190a;

        public AnonymousClass137(qv qvVar) {
            this.f33190a = qvVar;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            GeoPoint geoPoint;
            qv qvVar = this.f33190a;
            int i16 = qvVar.f32509s;
            if (i16 == -1 || (geoPoint = qvVar.f32508r) == null) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeLineClearPoint(tkVar.f33082e, i16, geoPoint, this.f33190a.f32507q);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$138 */
    public class AnonymousClass138 implements CallbackRunnable<TappedElement> {

        /* renamed from: a */
        final /* synthetic */ float f33192a;

        /* renamed from: b */
        final /* synthetic */ float f33193b;

        public AnonymousClass138(float f16, float f17) {
            f = f16;
            f = f17;
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        /* renamed from: a */
        public TappedElement run() {
            if (tk.this.f33082e == 0) {
                return null;
            }
            tk tkVar = tk.this;
            byte[] bArrNativeOnTap = tkVar.f33081d.nativeOnTap(tkVar.f33082e, f, f);
            if (bArrNativeOnTap == null) {
                return null;
            }
            try {
                return TappedElement.fromBytes(bArrNativeOnTap);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$139 */
    public class AnonymousClass139 implements ne.a {
        public AnonymousClass139() {
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeUnlockEngine(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$14 */
    public class AnonymousClass14 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33196a;

        public AnonymousClass14(int i16) {
            i = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 == tk.this.f33082e) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetMinScaleLevel(tkVar.f33082e, i);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$140 */
    public class AnonymousClass140 implements CallbackRunnable<Boolean> {
        public AnonymousClass140() {
        }

        private Boolean a() {
            if (tk.this.f33082e == 0) {
                return Boolean.FALSE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeNeedRedraw(tkVar.f33082e));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Boolean run() {
            if (tk.this.f33082e == 0) {
                return Boolean.FALSE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeNeedRedraw(tkVar.f33082e));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$141 */
    public class AnonymousClass141 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33199a;

        public AnonymousClass141(boolean z16) {
            this.f33199a = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 != tk.this.f33082e) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetBuilding3DEffect(tkVar.f33082e, this.f33199a);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$142 */
    public class AnonymousClass142 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ List f33201a;

        public AnonymousClass142(List list) {
            list = list;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 != tk.this.f33082e) {
                if (list == null) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetBuildingBlackList(tkVar.f33082e, null);
                } else {
                    tk tkVar2 = tk.this;
                    tkVar2.f33081d.nativeSetBuildingBlackList(tkVar2.f33082e, (LatLngBounds[]) list.toArray(new LatLngBounds[0]));
                }
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$143 */
    public class AnonymousClass143 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ GeoPoint f33203a;

        /* renamed from: b */
        final /* synthetic */ float f33204b;

        /* renamed from: c */
        final /* synthetic */ float f33205c;

        /* renamed from: d */
        final /* synthetic */ boolean f33206d;

        public AnonymousClass143(GeoPoint geoPoint, float f16, float f17, boolean z16) {
            geoPoint = geoPoint;
            f = f16;
            f = f17;
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLocationInfo(tkVar.f33082e, geoPoint.getLatitudeE6() / 1000000.0d, geoPoint.getLongitudeE6() / 1000000.0d, f, f, z);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$144 */
    public class AnonymousClass144 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33208a;

        /* renamed from: b */
        final /* synthetic */ boolean f33209b;

        /* renamed from: c */
        final /* synthetic */ boolean f33210c;

        /* renamed from: d */
        final /* synthetic */ boolean f33211d;

        public AnonymousClass144(boolean z16, boolean z17, boolean z18, boolean z19) {
            this.f33208a = z16;
            this.f33209b = z17;
            this.f33210c = z18;
            this.f33211d = z19;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLocationFollow(tkVar.f33082e, this.f33208a, this.f33209b, this.f33210c, this.f33211d);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$145 */
    public class AnonymousClass145 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ float f33213a;

        public AnonymousClass145(float f16) {
            f = f16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLocationHeading(tkVar.f33082e, f);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$146 */
    public class AnonymousClass146 implements ne.a {
        public AnonymousClass146() {
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeHideCompass(tkVar.f33082e);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$147 */
    public class AnonymousClass147 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ pi f33216a;

        public AnonymousClass147(pi piVar) {
            this.f33216a = piVar;
        }

        private Integer a() {
            if (0 == tk.this.f33082e) {
                return 0;
            }
            tk tkVar = tk.this;
            JNI jni = tkVar.f33081d;
            long j16 = tkVar.f33082e;
            pi piVar = this.f33216a;
            String str = piVar.f32044f;
            String str2 = piVar.f32051m;
            double d16 = piVar.f32047i;
            double d17 = piVar.f32048j;
            float f16 = piVar.f32052n;
            float f17 = piVar.f32053o;
            float f18 = piVar.f32061w;
            float f19 = piVar.f32062x;
            float f26 = piVar.f32060v;
            float fA = piVar.a();
            pi piVar2 = this.f33216a;
            return Integer.valueOf(jni.nativeAddMarker(j16, str, str2, d16, d17, f16, f17, f18, f19, f26, fA, piVar2.f32064z, piVar2.f32063y, piVar2.C, piVar2.D, piVar2.E, piVar2.G, piVar2.F));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (0 == tk.this.f33082e) {
                return 0;
            }
            tk tkVar = tk.this;
            JNI jni = tkVar.f33081d;
            long j16 = tkVar.f33082e;
            pi piVar = this.f33216a;
            String str = piVar.f32044f;
            String str2 = piVar.f32051m;
            double d16 = piVar.f32047i;
            double d17 = piVar.f32048j;
            float f16 = piVar.f32052n;
            float f17 = piVar.f32053o;
            float f18 = piVar.f32061w;
            float f19 = piVar.f32062x;
            float f26 = piVar.f32060v;
            float fA = piVar.a();
            pi piVar2 = this.f33216a;
            return Integer.valueOf(jni.nativeAddMarker(j16, str, str2, d16, d17, f16, f17, f18, f19, f26, fA, piVar2.f32064z, piVar2.f32063y, piVar2.C, piVar2.D, piVar2.E, piVar2.G, piVar2.F));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$148 */
    public class AnonymousClass148 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ pi f33218a;

        public AnonymousClass148(pi piVar) {
            this.f33218a = piVar;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                JNI jni = tkVar.f33081d;
                long j16 = tkVar.f33082e;
                int iA = this.f33218a.I.a();
                pi piVar = this.f33218a;
                String str = piVar.f32044f;
                double d16 = piVar.f32047i;
                double d17 = piVar.f32048j;
                float f16 = piVar.f32052n;
                float f17 = piVar.f32053o;
                float f18 = piVar.f32061w;
                float f19 = piVar.f32062x;
                float f26 = piVar.f32060v;
                float fA = piVar.a();
                pi piVar2 = this.f33218a;
                jni.nativeUpdateMarkerInfo(j16, iA, str, d16, d17, f16, f17, f18, f19, f26, fA, piVar2.f32064z, piVar2.f32063y, piVar2.C, piVar2.D, piVar2.E, piVar2.G, piVar2.F, piVar2.f32039J);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$149 */
    public class AnonymousClass149 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int[] f33220a;

        /* renamed from: b */
        final /* synthetic */ int f33221b;

        public AnonymousClass149(int[] iArr, int i16) {
            iArr = iArr;
            i = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 == tk.this.f33082e) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeDeleteIcons(tkVar.f33082e, iArr, i);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$15 */
    public class AnonymousClass15 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ float f33223a;

        public AnonymousClass15(float f16) {
            this.f33223a = f16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 == tk.this.f33082e) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetRotate(tkVar.f33082e, this.f33223a, false);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$150 */
    public class AnonymousClass150 implements CallbackRunnable<Boolean> {
        public AnonymousClass150() {
        }

        private Boolean a() {
            if (tk.this.f33082e == 0) {
                return Boolean.TRUE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeIsMapDrawFinished(tkVar.f33082e));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Boolean run() {
            if (tk.this.f33082e == 0) {
                return Boolean.TRUE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeIsMapDrawFinished(tkVar.f33082e));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$151 */
    public class AnonymousClass151 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int[] f33226a;

        /* renamed from: b */
        final /* synthetic */ int f33227b;

        /* renamed from: c */
        final /* synthetic */ boolean f33228c;

        public AnonymousClass151(int[] iArr, int i16, boolean z16) {
            this.f33226a = iArr;
            this.f33227b = i16;
            this.f33228c = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 == tk.this.f33082e) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetIconsHidden(tkVar.f33082e, this.f33226a, this.f33227b, this.f33228c);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$152 */
    public class AnonymousClass152 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33230a;

        public AnonymousClass152(boolean z16) {
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetCompassVisible(tkVar.f33082e, z);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$153 */
    public class AnonymousClass153 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33232a;

        /* renamed from: b */
        final /* synthetic */ int f33233b;

        public AnonymousClass153(int i16, int i17) {
            i = i16;
            i = i17;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetCompassPosition(tkVar.f33082e, i, i);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$154 */
    public class AnonymousClass154 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ String f33235a;

        public AnonymousClass154(String str) {
            this.f33235a = str;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetCompassImage(tkVar.f33082e, this.f33235a);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$155 */
    public class AnonymousClass155 implements CallbackRunnable<Double> {

        /* renamed from: a */
        final /* synthetic */ Rect f33237a;

        /* renamed from: b */
        final /* synthetic */ Rect f33238b;

        public AnonymousClass155(Rect rect, Rect rect2) {
            rect = rect;
            rect = rect2;
        }

        private Double a() {
            if (0 == tk.this.f33082e) {
                return Double.valueOf(1.0d);
            }
            tk tkVar = tk.this;
            return Double.valueOf(tkVar.f33081d.nativeGetTargetScale(tkVar.f33082e, rect, rect));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Double run() {
            if (0 == tk.this.f33082e) {
                return Double.valueOf(1.0d);
            }
            tk tkVar = tk.this;
            return Double.valueOf(tkVar.f33081d.nativeGetTargetScale(tkVar.f33082e, rect, rect));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$156 */
    public class AnonymousClass156 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ Rect f33240a;

        /* renamed from: b */
        final /* synthetic */ Rect f33241b;

        /* renamed from: c */
        final /* synthetic */ boolean f33242c;

        public AnonymousClass156(Rect rect, Rect rect2, boolean z16) {
            rect = rect;
            rect = rect2;
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeZoomToSpan(tkVar.f33082e, rect, rect, z);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$157 */
    public class AnonymousClass157 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33244a;

        public AnonymousClass157(boolean z16) {
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeLandMarkEnabled(tkVar.f33082e, z);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$158 */
    public class AnonymousClass158 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33246a;

        public AnonymousClass158(boolean z16) {
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeIndoorBuildingEnabled(tkVar.f33082e, z);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$159 */
    public class AnonymousClass159 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33248a;

        public AnonymousClass159(boolean z16) {
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetIndoorBuildingStyle(tkVar.f33082e, z ? 1 : 0);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$16 */
    public class AnonymousClass16 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ float f33250a;

        public AnonymousClass16(float f16) {
            f = f16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 == tk.this.f33082e) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetSkew(tkVar.f33082e, f, false);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$160 */
    public class AnonymousClass160 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33252a;

        public AnonymousClass160(int i16) {
            this.f33252a = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetIndoorConfigType(tkVar.f33082e, this.f33252a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$161 */
    public class AnonymousClass161 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ String f33254a;

        public AnonymousClass161(String str) {
            this.f33254a = str;
        }

        private Integer a() {
            if (tk.this.f33082e == 0) {
                return 0;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeIsCityHasTraffic(tkVar.f33082e, this.f33254a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (tk.this.f33082e == 0) {
                return 0;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeIsCityHasTraffic(tkVar.f33082e, this.f33254a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$162 */
    public class AnonymousClass162 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33256a;

        public AnonymousClass162(int i16) {
            this.f33256a = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 != tk.this.f33082e) {
                tk tkVar = tk.this;
                if (tkVar.f33087j == null) {
                    return;
                }
                tkVar.f33081d.nativeSetIndoorFloor(tkVar.f33082e, this.f33256a);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$163 */
    public class AnonymousClass163 implements CallbackRunnable<Integer> {
        public AnonymousClass163() {
        }

        private Integer a() {
            if (0 == tk.this.f33082e) {
                return -1;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeGetIndoorCurrentFloorId(tkVar.f33082e));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (0 == tk.this.f33082e) {
                return -1;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeGetIndoorCurrentFloorId(tkVar.f33082e));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$164 */
    public class AnonymousClass164 implements CallbackRunnable<String[]> {
        public AnonymousClass164() {
        }

        private String[] a() {
            if (0 == tk.this.f33082e) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetIndoorFloorNames(tkVar.f33082e);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ String[] run() {
            if (0 == tk.this.f33082e) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetIndoorFloorNames(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$165 */
    public class AnonymousClass165 implements CallbackRunnable<qr> {

        /* renamed from: a */
        final /* synthetic */ GeoPoint f33260a;

        public AnonymousClass165(GeoPoint geoPoint) {
            this.f33260a = geoPoint;
        }

        private qr a() {
            if (0 == tk.this.f33082e) {
                return null;
            }
            tk tkVar = tk.this;
            String strNativeGetActiveIndoorBuildingGUID = tkVar.f33081d.nativeGetActiveIndoorBuildingGUID(tkVar.f33082e);
            tk tkVar2 = tk.this;
            String strNativeGetCurIndoorName = tkVar2.f33081d.nativeGetCurIndoorName(tkVar2.f33082e, this.f33260a);
            tk tkVar3 = tk.this;
            int iNativeGetIndoorCurrentFloorId = tkVar3.f33081d.nativeGetIndoorCurrentFloorId(tkVar3.f33082e);
            tk tkVar4 = tk.this;
            return new qr(strNativeGetActiveIndoorBuildingGUID, strNativeGetCurIndoorName, tkVar4.f33081d.nativeGetIndoorFloorNames(tkVar4.f33082e), iNativeGetIndoorCurrentFloorId);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ qr run() {
            if (0 == tk.this.f33082e) {
                return null;
            }
            tk tkVar = tk.this;
            String strNativeGetActiveIndoorBuildingGUID = tkVar.f33081d.nativeGetActiveIndoorBuildingGUID(tkVar.f33082e);
            tk tkVar2 = tk.this;
            String strNativeGetCurIndoorName = tkVar2.f33081d.nativeGetCurIndoorName(tkVar2.f33082e, this.f33260a);
            tk tkVar3 = tk.this;
            int iNativeGetIndoorCurrentFloorId = tkVar3.f33081d.nativeGetIndoorCurrentFloorId(tkVar3.f33082e);
            tk tkVar4 = tk.this;
            return new qr(strNativeGetActiveIndoorBuildingGUID, strNativeGetCurIndoorName, tkVar4.f33081d.nativeGetIndoorFloorNames(tkVar4.f33082e), iNativeGetIndoorCurrentFloorId);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$166 */
    public class AnonymousClass166 implements CallbackRunnable<Rect> {
        public AnonymousClass166() {
        }

        private Rect a() {
            if (0 == tk.this.f33082e) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetIndoorBound(tkVar.f33082e);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Rect run() {
            if (0 == tk.this.f33082e) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetIndoorBound(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$167 */
    public class AnonymousClass167 implements CallbackRunnable<String> {
        public AnonymousClass167() {
        }

        private String a() {
            if (tk.this.f33082e == 0) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetActiveIndoorBuildingGUID(tkVar.f33082e);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ String run() {
            if (tk.this.f33082e == 0) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetActiveIndoorBuildingGUID(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$168 */
    public class AnonymousClass168 implements CallbackRunnable<String> {

        /* renamed from: a */
        final /* synthetic */ GeoPoint f33264a;

        public AnonymousClass168(GeoPoint geoPoint) {
            this.f33264a = geoPoint;
        }

        private String a() {
            if (0 == tk.this.f33082e) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetCurIndoorName(tkVar.f33082e, this.f33264a);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ String run() {
            if (0 == tk.this.f33082e) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetCurIndoorName(tkVar.f33082e, this.f33264a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$169 */
    public class AnonymousClass169 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33266a;

        public AnonymousClass169(int i16) {
            this.f33266a = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetIndoorMaskColor(tkVar.f33082e, this.f33266a);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$17 */
    public class AnonymousClass17 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ TileOverlayCallback f33268a;

        /* renamed from: b */
        final /* synthetic */ boolean f33269b;

        /* renamed from: c */
        final /* synthetic */ boolean f33270c;

        /* renamed from: d */
        final /* synthetic */ int f33271d;

        public AnonymousClass17(TileOverlayCallback tileOverlayCallback, boolean z16, boolean z17, int i16) {
            this.f33268a = tileOverlayCallback;
            this.f33269b = z16;
            this.f33270c = z17;
            this.f33271d = i16;
        }

        private Integer a() {
            if (tk.this.f33082e == 0) {
                return -1;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeAddTileOverlay(tkVar.f33082e, this.f33268a, this.f33269b, this.f33270c, this.f33271d));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (tk.this.f33082e == 0) {
                return -1;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeAddTileOverlay(tkVar.f33082e, this.f33268a, this.f33269b, this.f33270c, this.f33271d));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$170 */
    public class AnonymousClass170 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ float f33273a;

        /* renamed from: b */
        final /* synthetic */ float f33274b;

        /* renamed from: c */
        final /* synthetic */ float f33275c;

        /* renamed from: d */
        final /* synthetic */ float f33276d;

        public AnonymousClass170(float f16, float f17, float f18, float f19) {
            this.f33273a = f16;
            this.f33274b = f17;
            this.f33275c = f18;
            this.f33276d = f19;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetIndoorActiveScreenArea(tkVar.f33082e, this.f33273a, this.f33274b, this.f33275c, this.f33276d);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$171 */
    public class AnonymousClass171 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33278a;

        public AnonymousClass171(boolean z16) {
            this.f33278a = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetIndoorBuildingPickEnabled(tkVar.f33082e, this.f33278a);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$172 */
    public class AnonymousClass172 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33280a;

        public AnonymousClass172(int i16) {
            this.f33280a = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            int i16 = this.f33280a;
            if (i16 == 1) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetTrafficColor(tkVar.f33082e, tk.f33072o, tk.f33074q, tk.f33077t, -16777063);
            } else if (i16 == 2) {
                tk tkVar2 = tk.this;
                tkVar2.f33081d.nativeSetTrafficColor(tkVar2.f33082e, tk.f33073p, tk.f33075r, tk.f33078u, -16777063);
            } else {
                tk tkVar3 = tk.this;
                tkVar3.f33081d.nativeSetTrafficColor(tkVar3.f33082e, tk.f33072o, tk.f33074q, tk.f33076s, -16777063);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$173 */
    public class AnonymousClass173 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ String[] f33282a;

        public AnonymousClass173(String[] strArr) {
            this.f33282a = strArr;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetShowIndoorBuildingWhiteList(tkVar.f33082e, this.f33282a);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$174 */
    public class AnonymousClass174 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ String f33284a;

        /* renamed from: b */
        final /* synthetic */ float f33285b;

        /* renamed from: c */
        final /* synthetic */ float f33286c;

        public AnonymousClass174(String str, float f16, float f17) {
            str = str;
            f = f16;
            f = f17;
        }

        private Integer a() {
            if (0 == tk.this.f33082e) {
                return 0;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeSetLocationMarkerImage(tkVar.f33082e, str, f, f));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (0 == tk.this.f33082e) {
                return 0;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeSetLocationMarkerImage(tkVar.f33082e, str, f, f));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$175 */
    public class AnonymousClass175 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33288a;

        public AnonymousClass175(int i16) {
            i = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 == tk.this.f33082e) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetLocationMarkerLevel(tkVar.f33082e, i);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$176 */
    public class AnonymousClass176 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33290a;

        public AnonymousClass176(int i16) {
            i = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 == tk.this.f33082e) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetLocationMarkerZIndex(tkVar.f33082e, i);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$177 */
    public class AnonymousClass177 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33292a;

        public AnonymousClass177(int i16) {
            this.f33292a = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLocationCircleColor(tkVar.f33082e, this.f33292a);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$178 */
    public class AnonymousClass178 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33294a;

        public AnonymousClass178(boolean z16) {
            this.f33294a = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLocationCircleHidden(tkVar.f33082e, this.f33294a);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$179 */
    public class AnonymousClass179 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33296a;

        public AnonymousClass179(boolean z16) {
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLocationMarkerHidden(tkVar.f33082e, z);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$18 */
    public class AnonymousClass18 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33298a;

        /* renamed from: b */
        final /* synthetic */ int f33299b;

        public AnonymousClass18(int i16, int i17) {
            i = i16;
            i = i17;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetTileOverlayPriority(tkVar.f33082e, i, i);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$180 */
    public class AnonymousClass180 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ String f33301a;

        public AnonymousClass180(String str) {
            str = str;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLocationCompassMarkerImage(tkVar.f33082e, str);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$181 */
    public class AnonymousClass181 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ String f33303a;

        /* renamed from: b */
        final /* synthetic */ String f33304b;

        /* renamed from: c */
        final /* synthetic */ String f33305c;

        /* renamed from: d */
        final /* synthetic */ String f33306d;

        /* renamed from: e */
        final /* synthetic */ String f33307e;

        public AnonymousClass181(String str, String str2, String str3, String str4, String str5) {
            str = str;
            str = str2;
            str = str3;
            str = str4;
            str = str5;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLocationCompassGroupImages(tkVar.f33082e, str, str, str, str, str);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$182 */
    public class AnonymousClass182 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33309a;

        public AnonymousClass182(boolean z16) {
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLocationCompassMarkerHidden(tkVar.f33082e, z);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$183 */
    public class AnonymousClass183 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ byte[] f33311a;

        /* renamed from: b */
        final /* synthetic */ int f33312b;

        /* renamed from: c */
        final /* synthetic */ boolean f33313c = true;

        /* renamed from: d */
        final /* synthetic */ boolean f33314d = false;

        public AnonymousClass183(byte[] bArr, int i16) {
            this.f33311a = bArr;
            this.f33312b = i16;
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        /* renamed from: a */
        public Integer run() {
            synchronized (tk.this.f33090m) {
                if (tk.this.f33082e == 0) {
                    return -1;
                }
                tk tkVar = tk.this;
                return Integer.valueOf(tkVar.f33081d.nativeRefreshTrafficData(tkVar.f33082e, this.f33311a, this.f33312b, this.f33313c, this.f33314d));
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$184 */
    public class AnonymousClass184 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33316a;

        public AnonymousClass184(boolean z16) {
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLocationRedLineHidden(tkVar.f33082e, z);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$185 */
    public class AnonymousClass185 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ float f33318a;

        /* renamed from: b */
        final /* synthetic */ int f33319b;

        /* renamed from: c */
        final /* synthetic */ LatLng f33320c;

        public AnonymousClass185(float f16, int i16, LatLng latLng) {
            f = f16;
            i = i16;
            latLng = latLng;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLocationRedLineInfo(tkVar.f33082e, f, i, latLng);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$186 */
    public class AnonymousClass186 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ float f33322a;

        /* renamed from: b */
        final /* synthetic */ float f33323b;

        /* renamed from: c */
        final /* synthetic */ boolean f33324c = false;

        public AnonymousClass186(float f16, float f17) {
            f = f16;
            f = f17;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeMoveBy(tkVar.f33082e, f, f, this.f33324c);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$187 */
    public class AnonymousClass187 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ GeoPoint f33326a;

        /* renamed from: b */
        final /* synthetic */ boolean f33327b;

        public AnonymousClass187(GeoPoint geoPoint, boolean z16) {
            geoPoint = geoPoint;
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetCenter(tkVar.f33082e, geoPoint, z);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$188 */
    public class AnonymousClass188 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ GeoPoint f33329a;

        public AnonymousClass188(GeoPoint geoPoint) {
            this.f33329a = geoPoint;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 != tk.this.f33082e) {
                tk tkVar = tk.this;
                if (tkVar.f33087j == null) {
                    return;
                }
                tkVar.f33081d.nativeSetCenter(tkVar.f33082e, this.f33329a, false);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$189 */
    public class AnonymousClass189 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ GeoPoint f33331a;

        /* renamed from: b */
        final /* synthetic */ int f33332b;

        /* renamed from: c */
        final /* synthetic */ boolean f33333c = true;

        public AnonymousClass189(GeoPoint geoPoint, int i16) {
            geoPoint = geoPoint;
            i = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetCenterMapPointAndScaleLevel(tkVar.f33082e, geoPoint, i, this.f33333c);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$19 */
    public class AnonymousClass19 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33335a;

        /* renamed from: b */
        final /* synthetic */ int f33336b;

        /* renamed from: c */
        final /* synthetic */ int f33337c;

        public AnonymousClass19(int i16, int i17, int i18) {
            i = i16;
            i = i17;
            i = i18;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetTileOverlayDataLevelRange(tkVar.f33082e, i, i, i);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$190 */
    public class AnonymousClass190 implements CallbackRunnable<GeoPoint> {
        public AnonymousClass190() {
        }

        private GeoPoint a() {
            if (0 == tk.this.f33082e) {
                return null;
            }
            GeoPoint geoPoint = new GeoPoint();
            tk tkVar = tk.this;
            tkVar.f33081d.nativeGetCenterMapPoint(tkVar.f33082e, geoPoint);
            return geoPoint;
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ GeoPoint run() {
            if (0 == tk.this.f33082e) {
                return null;
            }
            GeoPoint geoPoint = new GeoPoint();
            tk tkVar = tk.this;
            tkVar.f33081d.nativeGetCenterMapPoint(tkVar.f33082e, geoPoint);
            return geoPoint;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$191 */
    public class AnonymousClass191 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ double f33340a;

        /* renamed from: b */
        final /* synthetic */ boolean f33341b = false;

        public AnonymousClass191(double d16) {
            this.f33340a = d16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetScale(tkVar.f33082e, this.f33340a, this.f33341b);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$192 */
    public class AnonymousClass192 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33343a;

        /* renamed from: b */
        final /* synthetic */ int f33344b;

        /* renamed from: c */
        final /* synthetic */ int f33345c;

        public AnonymousClass192(int i16, int i17, int i18) {
            this.f33343a = i16;
            this.f33344b = i17;
            this.f33345c = i18;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetMarkerScaleLevelRange(tkVar.f33082e, this.f33343a, this.f33344b, this.f33345c);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$193 */
    public class AnonymousClass193 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ double f33347a;

        public AnonymousClass193(double d16) {
            this.f33347a = d16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 != tk.this.f33082e) {
                tk tkVar = tk.this;
                if (tkVar.f33087j == null) {
                    return;
                }
                tkVar.f33081d.nativeSetScale(tkVar.f33082e, this.f33347a, false);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$2 */
    public class AnonymousClass2 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33349a;

        /* renamed from: b */
        final /* synthetic */ int f33350b;

        public AnonymousClass2(int i16, int i17) {
            this.f33349a = i16;
            this.f33350b = i17;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetTrafficMode(tkVar.f33082e, this.f33349a, this.f33350b);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$20 */
    public class AnonymousClass20 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33352a;

        /* renamed from: b */
        final /* synthetic */ int f33353b;

        /* renamed from: c */
        final /* synthetic */ int f33354c;

        public AnonymousClass20(int i16, int i17, int i18) {
            i = i16;
            i = i17;
            i = i18;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetTileOverlayVisibleLevelRange(tkVar.f33082e, i, i, i);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$21 */
    public class AnonymousClass21 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33356a;

        public AnonymousClass21(int i16) {
            i = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeRemoveTileOverlay(tkVar.f33082e, i);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$22 */
    public class AnonymousClass22 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33358a;

        public AnonymousClass22(int i16) {
            i = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeReloadTileOverlay(tkVar.f33082e, i);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$23 */
    public class AnonymousClass23 implements CallbackRunnable<Boolean> {
        public AnonymousClass23() {
        }

        private Boolean a() {
            if (tk.this.f33082e == 0) {
                return Boolean.FALSE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeIsTileOverlayEnabled(tkVar.f33082e));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Boolean run() {
            if (tk.this.f33082e == 0) {
                return Boolean.FALSE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeIsTileOverlayEnabled(tkVar.f33082e));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$24 */
    public class AnonymousClass24 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33361a;

        /* renamed from: b */
        final /* synthetic */ int f33362b;

        /* renamed from: c */
        final /* synthetic */ int f33363c;

        /* renamed from: d */
        final /* synthetic */ int f33364d;

        /* renamed from: e */
        final /* synthetic */ int f33365e;

        public AnonymousClass24(int i16, int i17, int i18, int i19, int i26) {
            i = i16;
            i = i17;
            i = i18;
            i = i19;
            i = i26;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeCheckTrafficBlockCacheForReplay(tkVar.f33082e, i, i, i, i, i);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$25 */
    public class AnonymousClass25 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33367a;

        public AnonymousClass25(boolean z16) {
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetTileOverlayEnabled(tkVar.f33082e, z);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$26 */
    public class AnonymousClass26 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ v f33369a;

        public AnonymousClass26(v vVar) {
            vVar = vVar;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            v vVar = vVar;
            if (vVar == null || vVar.f33838o == null) {
                return;
            }
            vVar.f33836m = vVar.f33839p.o();
            int iQ = vVar.f33839p.q();
            float fP = vVar.f33839p.p();
            v.b bVar = vVar.f33825b;
            if (iQ != bVar.f33860m) {
                vVar.f33838o.f31949k.c(gf.f31015c);
            } else if (fP != bVar.f33859l) {
                vVar.f33838o.f31949k.c(gf.f31014b);
            }
            if (vVar.f33825b != null) {
                float fD = v.d(fP);
                if (fD < vVar.a()) {
                    float f16 = v.f(fD);
                    if (vVar.f33839p.r() > f16) {
                        vVar.b(f16);
                    }
                }
                vVar.f33825b.a(iQ, fP);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$27 */
    public class AnonymousClass27 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33371a;

        /* renamed from: b */
        final /* synthetic */ int f33372b;

        /* renamed from: c */
        final /* synthetic */ int f33373c;

        /* renamed from: d */
        final /* synthetic */ int f33374d;

        public AnonymousClass27(int i16, int i17, int i18, int i19) {
            this.f33371a = i16;
            this.f33372b = i17;
            this.f33373c = i18;
            this.f33374d = i19;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetTrafficColor(tkVar.f33082e, this.f33371a, this.f33372b, this.f33373c, this.f33374d);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$28 */
    public class AnonymousClass28 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33376a;

        /* renamed from: b */
        final /* synthetic */ int f33377b;

        public AnonymousClass28(int i16, int i17) {
            this.f33376a = i16;
            this.f33377b = i17;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeBringElementAbove(tkVar.f33082e, this.f33376a, this.f33377b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$29 */
    public class AnonymousClass29 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33379a;

        /* renamed from: b */
        final /* synthetic */ int f33380b;

        public AnonymousClass29(int i16, int i17) {
            this.f33379a = i16;
            this.f33380b = i17;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeBringElementBelow(tkVar.f33082e, this.f33379a, this.f33380b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$3 */
    public class AnonymousClass3 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33382a;

        /* renamed from: b */
        final /* synthetic */ boolean f33383b = true;

        public AnonymousClass3(int i16) {
            this.f33382a = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetScaleLevel(tkVar.f33082e, this.f33382a, this.f33383b);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$30 */
    public class AnonymousClass30 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33385a;

        /* renamed from: b */
        final /* synthetic */ float f33386b;

        public AnonymousClass30(int i16, float f16) {
            i = i16;
            f = f16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetPriority(tkVar.f33082e, i, f);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$31 */
    public class AnonymousClass31 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ List f33388a;

        /* renamed from: b */
        final /* synthetic */ List f33389b;

        public AnonymousClass31(List list, List list2) {
            list = list;
            list = list2;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            List list;
            List list2;
            if (0 == tk.this.f33082e || (list = list) == null || list.isEmpty() || (list2 = list) == null || list2.isEmpty()) {
                return;
            }
            int size = list.size();
            byte[][] bArr = new byte[size][];
            for (int i16 = 0; i16 < size; i16++) {
                MapRouteSection mapRouteSection = (MapRouteSection) list.get(i16);
                if (mapRouteSection != null) {
                    bArr[i16] = mapRouteSection.toBytes();
                }
            }
            int size2 = list.size();
            tk tkVar = tk.this;
            tkVar.f33081d.nativeAddRouteNameSegments(tkVar.f33082e, bArr, size, (GeoPoint[]) list.toArray(new GeoPoint[size2]), size2);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$32 */
    public class AnonymousClass32 implements ne.a {
        public AnonymousClass32() {
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 == tk.this.f33082e) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeClearRouteNameSegments(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$33 */
    public class AnonymousClass33 implements CallbackRunnable<AnnocationTextResult> {

        /* renamed from: a */
        final /* synthetic */ AnnocationText f33392a;

        public AnonymousClass33(AnnocationText annocationText) {
            this.f33392a = annocationText;
        }

        private AnnocationTextResult a() {
            if (0 == tk.this.f33082e) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeCreateAnnotationTextBitmap(tkVar.f33082e, this.f33392a);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ AnnocationTextResult run() {
            if (0 == tk.this.f33082e) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeCreateAnnotationTextBitmap(tkVar.f33082e, this.f33392a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$34 */
    public class AnonymousClass34 implements CallbackRunnable<List<Integer>> {

        /* renamed from: a */
        final /* synthetic */ Rect f33394a;

        /* renamed from: b */
        final /* synthetic */ int f33395b;

        public AnonymousClass34(Rect rect, int i16) {
            this.f33394a = rect;
            this.f33395b = i16;
        }

        private List<Integer> a() {
            ArrayList arrayList = null;
            if (0 == tk.this.f33082e) {
                return null;
            }
            int[] iArr = new int[100];
            tk tkVar = tk.this;
            int iNativeQueryCityCodeList = tkVar.f33081d.nativeQueryCityCodeList(tkVar.f33082e, this.f33394a, this.f33395b, iArr, 100);
            if (iNativeQueryCityCodeList > 0) {
                arrayList = new ArrayList(iNativeQueryCityCodeList);
                for (int i16 = 0; i16 < iNativeQueryCityCodeList; i16++) {
                    arrayList.add(Integer.valueOf(iArr[i16]));
                }
            }
            return arrayList;
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ List<Integer> run() {
            if (0 == tk.this.f33082e) {
                return null;
            }
            int[] iArr = new int[100];
            tk tkVar = tk.this;
            int iNativeQueryCityCodeList = tkVar.f33081d.nativeQueryCityCodeList(tkVar.f33082e, this.f33394a, this.f33395b, iArr, 100);
            if (iNativeQueryCityCodeList <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList(iNativeQueryCityCodeList);
            for (int i16 = 0; i16 < iNativeQueryCityCodeList; i16++) {
                arrayList.add(Integer.valueOf(iArr[i16]));
            }
            return arrayList;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$35 */
    public class AnonymousClass35 implements CallbackRunnable<ru[]> {
        public AnonymousClass35() {
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        /* renamed from: a */
        public ru[] run() {
            synchronized (tk.this.f33090m) {
                if (tk.this.f33082e == 0) {
                    return null;
                }
                tk tkVar = tk.this;
                int[] iArrNativeFetchLackedTrafficBlocks = tkVar.f33081d.nativeFetchLackedTrafficBlocks(tkVar.f33082e);
                if (iArrNativeFetchLackedTrafficBlocks == null || iArrNativeFetchLackedTrafficBlocks.length == 0) {
                    return null;
                }
                ru[] ruVarArr = new ru[iArrNativeFetchLackedTrafficBlocks.length / 9];
                for (int i16 = 0; i16 < iArrNativeFetchLackedTrafficBlocks.length / 9; i16++) {
                    ru ruVar = new ru();
                    ruVarArr[i16] = ruVar;
                    int i17 = i16 * 9;
                    ruVar.f32694a = iArrNativeFetchLackedTrafficBlocks[i17];
                    ruVar.f32695b = iArrNativeFetchLackedTrafficBlocks[i17 + 1];
                    ruVar.f32697d = iArrNativeFetchLackedTrafficBlocks[i17 + 2];
                    ruVar.f32696c = iArrNativeFetchLackedTrafficBlocks[i17 + 3];
                    ruVar.f32699f = iArrNativeFetchLackedTrafficBlocks[i17 + 4];
                    ruVar.f32698e = iArrNativeFetchLackedTrafficBlocks[i17 + 5];
                    ruVar.f32700g = iArrNativeFetchLackedTrafficBlocks[i17 + 6];
                    ruVar.f32701h = iArrNativeFetchLackedTrafficBlocks[i17 + 7];
                    ruVar.f32702i = iArrNativeFetchLackedTrafficBlocks[i17 + 8];
                }
                return ruVarArr;
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$36 */
    public class AnonymousClass36 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ String f33398a;

        public AnonymousClass36(String str) {
            this.f33398a = str;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeMapLoadKMLFile(tkVar.f33082e, this.f33398a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$37 */
    public class AnonymousClass37 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ String f33400a;

        /* renamed from: b */
        final /* synthetic */ String f33401b;

        /* renamed from: c */
        final /* synthetic */ String f33402c;

        public AnonymousClass37(String str, String str2, String str3) {
            this.f33400a = str;
            this.f33401b = str2;
            this.f33402c = str3;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeResetEnginePath(tkVar.f33082e, this.f33400a, this.f33401b, this.f33402c);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$38 */
    public class AnonymousClass38 implements ne.a {
        public AnonymousClass38() {
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeResumeRenderMsgQueue(tkVar.f33082e);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$39 */
    public class AnonymousClass39 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33405a;

        public AnonymousClass39(boolean z16) {
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSwitchEngineForeGround(tkVar.f33082e, z);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$4 */
    public class AnonymousClass4 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ float f33407a;

        /* renamed from: b */
        final /* synthetic */ float f33408b;

        public AnonymousClass4(float f16, float f17) {
            f = f16;
            f = f17;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeZoomIn(tkVar.f33082e, f, f);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$40 */
    public class AnonymousClass40 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ qv f33410a;

        public AnonymousClass40(qv qvVar) {
            this.f33410a = qvVar;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            qv qvVar;
            int i16;
            if (tk.this.f33082e == 0 || (i16 = (qvVar = this.f33410a).f32509s) == -1) {
                return;
            }
            fy fyVar = qvVar.f32504b;
            if (fyVar.I < 0.0f) {
                return;
            }
            int i17 = fyVar.C;
            if (i17 == 3 || i17 == 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLineArrowSpacing(tkVar.f33082e, i16, this.f33410a.f32504b.I);
            } else {
                tk tkVar2 = tk.this;
                tkVar2.f33081d.nativeSetLineFootPrintSpacing(tkVar2.f33082e, i16, this.f33410a.f32504b.I);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$41 */
    public class AnonymousClass41 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ String f33412a;

        public AnonymousClass41(String str) {
            this.f33412a = str;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetServerHost(tkVar.f33082e, this.f33412a);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$42 */
    public class AnonymousClass42 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ String f33414a;

        public AnonymousClass42(String str) {
            this.f33414a = str;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeMapSetSatelliteServerFullUrl(tkVar.f33082e, this.f33414a);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$43 */
    public class AnonymousClass43 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33416a;

        public AnonymousClass43(boolean z16) {
            z = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeEnablePOI(tkVar.f33082e, z);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$44 */
    public class AnonymousClass44 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33418a;

        public AnonymousClass44(boolean z16) {
            this.f33418a = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeEnableBaseMap(tkVar.f33082e, this.f33418a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$45 */
    public class AnonymousClass45 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ boolean f33420a;

        public AnonymousClass45(boolean z16) {
            this.f33420a = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeEnableBuilding(tkVar.f33082e, this.f33420a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$46 */
    public class AnonymousClass46 implements CallbackRunnable<CityTrafficInfo> {

        /* renamed from: a */
        final /* synthetic */ String f33422a;

        public AnonymousClass46(String str) {
            str = str;
        }

        private CityTrafficInfo a() {
            if (tk.this.f33082e == 0) {
                return null;
            }
            CityTrafficInfo cityTrafficInfo = new CityTrafficInfo();
            tk tkVar = tk.this;
            tkVar.f33081d.nativeGetTrafficCityInfo(tkVar.f33082e, str, cityTrafficInfo);
            return cityTrafficInfo;
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ CityTrafficInfo run() {
            if (tk.this.f33082e == 0) {
                return null;
            }
            CityTrafficInfo cityTrafficInfo = new CityTrafficInfo();
            tk tkVar = tk.this;
            tkVar.f33081d.nativeGetTrafficCityInfo(tkVar.f33082e, str, cityTrafficInfo);
            return cityTrafficInfo;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$47 */
    public class AnonymousClass47 implements CallbackRunnable<String> {
        public AnonymousClass47() {
        }

        private String a() {
            if (tk.this.f33082e == 0) {
                return "";
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetMapEngineVersion(tkVar.f33082e);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ String run() {
            if (tk.this.f33082e == 0) {
                return "";
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetMapEngineVersion(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$48 */
    public class AnonymousClass48 implements CallbackRunnable<String> {
        public AnonymousClass48() {
        }

        private String a() {
            if (tk.this.f33082e == 0) {
                return "";
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetDataEngineVersion(tkVar.f33082e);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ String run() {
            if (tk.this.f33082e == 0) {
                return "";
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetDataEngineVersion(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$49 */
    public class AnonymousClass49 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ String f33426a;

        /* renamed from: b */
        final /* synthetic */ String f33427b;

        public AnonymousClass49(String str, String str2) {
            str = str;
            str = str2;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetBuildingToSpecificFloor(tkVar.f33082e, str, str);
            ox oxVar = tk.this.f33086i;
            if (oxVar != null) {
                oxVar.e();
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$5 */
    public class AnonymousClass5 implements ne.a {
        public AnonymousClass5() {
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeZoomOut(tkVar.f33082e);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$50 */
    public class AnonymousClass50 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ String f33430a;

        public AnonymousClass50(String str) {
            this.f33430a = str;
        }

        private Integer a() {
            if (tk.this.f33082e == 0) {
                return -1;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.getIndoorOutlineZoom(tkVar.f33082e, this.f33430a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (tk.this.f33082e == 0) {
                return -1;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.getIndoorOutlineZoom(tkVar.f33082e, this.f33430a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$51 */
    public class AnonymousClass51 implements CallbackRunnable<String> {
        public AnonymousClass51() {
        }

        private String a() {
            if (tk.this.f33082e == 0) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.getMapEngineRenderStatus(tkVar.f33082e);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ String run() {
            if (tk.this.f33082e == 0) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.getMapEngineRenderStatus(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$52 */
    public class AnonymousClass52 implements CallbackRunnable<ArrayList<MapPoi>> {
        public AnonymousClass52() {
        }

        private ArrayList<MapPoi> a() {
            if (tk.this.f33082e == 0) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetPoisInScreen(tkVar.f33082e);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ ArrayList<MapPoi> run() {
            if (tk.this.f33082e == 0) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetPoisInScreen(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$53 */
    public class AnonymousClass53 implements CallbackRunnable<Boolean> {

        /* renamed from: a */
        final /* synthetic */ int f33434a;

        public AnonymousClass53(int i16) {
            this.f33434a = i16;
        }

        private Boolean a() {
            if (tk.this.f33082e == 0) {
                return Boolean.FALSE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.checkMapLoadFinishedTask(tkVar.f33082e, this.f33434a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Boolean run() {
            if (tk.this.f33082e == 0) {
                return Boolean.FALSE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.checkMapLoadFinishedTask(tkVar.f33082e, this.f33434a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$54 */
    public class AnonymousClass54 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ double[] f33436a;

        /* renamed from: b */
        final /* synthetic */ double[] f33437b;

        /* renamed from: c */
        final /* synthetic */ int f33438c;

        public AnonymousClass54(double[] dArr, double[] dArr2, int i16) {
            dArr = dArr;
            dArr = dArr2;
            i = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.setRestrictBounds(tkVar.f33082e, dArr, dArr, i);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$55 */
    public class AnonymousClass55 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ GeoPoint[] f33440a;

        /* renamed from: b */
        final /* synthetic */ PolylineOptions.Text f33441b;

        public AnonymousClass55(GeoPoint[] geoPointArr, PolylineOptions.Text text) {
            this.f33440a = geoPointArr;
            this.f33441b = text;
        }

        private Integer a() {
            if (tk.this.f33082e == 0) {
                return -1;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.addLineText(tkVar.f33082e, this.f33440a, this.f33441b));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (tk.this.f33082e == 0) {
                return -1;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.addLineText(tkVar.f33082e, this.f33440a, this.f33441b));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$56 */
    public class AnonymousClass56 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33443a;

        public AnonymousClass56(int i16) {
            i = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.removeLineText(tkVar.f33082e, i);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$57 */
    public class AnonymousClass57 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ PolygonInfo f33445a;

        public AnonymousClass57(PolygonInfo polygonInfo) {
            this.f33445a = polygonInfo;
        }

        private Integer a() {
            if (tk.this.f33082e == 0) {
                return 0;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeAddPolygon(tkVar.f33082e, this.f33445a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (tk.this.f33082e == 0) {
                return 0;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeAddPolygon(tkVar.f33082e, this.f33445a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$58 */
    public class AnonymousClass58 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33447a;

        /* renamed from: b */
        final /* synthetic */ PolylineOptions.Text f33448b;

        public AnonymousClass58(int i16, PolylineOptions.Text text) {
            this.f33447a = i16;
            this.f33448b = text;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.setLineTextStyle(tkVar.f33082e, this.f33447a, this.f33448b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$59 */
    public class AnonymousClass59 implements CallbackRunnable<String> {
        public AnonymousClass59() {
        }

        private String a() {
            if (tk.this.f33082e == 0) {
                return "";
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetEngineLogInfo(tkVar.f33082e);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ String run() {
            if (tk.this.f33082e == 0) {
                return "";
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetEngineLogInfo(tkVar.f33082e);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$6 */
    public class AnonymousClass6 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ RectF f33451a;

        /* renamed from: b */
        final /* synthetic */ GeoPoint f33452b;

        /* renamed from: c */
        final /* synthetic */ int f33453c;

        /* renamed from: d */
        final /* synthetic */ int f33454d;

        /* renamed from: e */
        final /* synthetic */ boolean f33455e;

        public AnonymousClass6(RectF rectF, GeoPoint geoPoint, int i16, int i17, boolean z16) {
            this.f33451a = rectF;
            this.f33452b = geoPoint;
            this.f33453c = i16;
            this.f33454d = i17;
            this.f33455e = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                JNI jni = tkVar.f33081d;
                long j16 = tkVar.f33082e;
                RectF rectF = this.f33451a;
                jni.nativeSetFlagOfZoomToSpanForLocation(j16, rectF.top, rectF.left, rectF.bottom, rectF.right);
                tk tkVar2 = tk.this;
                tkVar2.f33081d.nativeZoomToSpanForNavigation(tkVar2.f33082e, this.f33452b, this.f33453c, this.f33454d, this.f33455e);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$60 */
    public class AnonymousClass60 implements CallbackRunnable<Long> {

        /* renamed from: a */
        final /* synthetic */ MarkerInfo f33457a;

        public AnonymousClass60(MarkerInfo markerInfo) {
            markerInfo = markerInfo;
        }

        private Long a() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddMarker2(tkVar.f33082e, markerInfo));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Long run() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddMarker2(tkVar.f33082e, markerInfo));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$61 */
    public class AnonymousClass61 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ long f33459a;

        public AnonymousClass61(long j16) {
            j = j16;
        }

        private Integer a() {
            if (tk.this.f33082e == 0) {
                return 0;
            }
            return Integer.valueOf(tk.this.f33081d.nativeGetEngineId(j));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (tk.this.f33082e == 0) {
                return 0;
            }
            return Integer.valueOf(tk.this.f33081d.nativeGetEngineId(j));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$62 */
    public class AnonymousClass62 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33461a;

        /* renamed from: b */
        final /* synthetic */ MarkerInfo f33462b;

        public AnonymousClass62(long j16, MarkerInfo markerInfo) {
            j = j16;
            markerInfo = markerInfo;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk.this.f33081d.nativeUpdateMarker(j, markerInfo);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$63 */
    public class AnonymousClass63 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33464a;

        public AnonymousClass63(int i16) {
            this.f33464a = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetMapFontSize(tkVar.f33082e, this.f33464a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$64 */
    public class AnonymousClass64 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33466a;

        public AnonymousClass64(long j16) {
            j = j16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk.this.f33081d.nativeRemoveEngineOverlay(j);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$65 */
    public class AnonymousClass65 implements CallbackRunnable<Long> {

        /* renamed from: a */
        final /* synthetic */ AggregationOverlayInfo f33468a;

        public AnonymousClass65(AggregationOverlayInfo aggregationOverlayInfo) {
            this.f33468a = aggregationOverlayInfo;
        }

        private Long a() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddAggregatioinOverlay(tkVar.f33082e, this.f33468a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Long run() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddAggregatioinOverlay(tkVar.f33082e, this.f33468a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$66 */
    public class AnonymousClass66 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33470a;

        /* renamed from: b */
        final /* synthetic */ AggregationOverlayInfo f33471b;

        public AnonymousClass66(long j16, AggregationOverlayInfo aggregationOverlayInfo) {
            this.f33470a = j16;
            this.f33471b = aggregationOverlayInfo;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeUpdateAggregatioinOverlay(tkVar.f33082e, this.f33470a, this.f33471b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$67 */
    public class AnonymousClass67 implements CallbackRunnable<Long> {

        /* renamed from: a */
        final /* synthetic */ HeatmapInfo f33473a;

        public AnonymousClass67(HeatmapInfo heatmapInfo) {
            this.f33473a = heatmapInfo;
        }

        private Long a() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddHeatmapOverlay(tkVar.f33082e, this.f33473a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Long run() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddHeatmapOverlay(tkVar.f33082e, this.f33473a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$68 */
    public class AnonymousClass68 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ CircleInfo f33475a;

        public AnonymousClass68(CircleInfo circleInfo) {
            this.f33475a = circleInfo;
        }

        private Integer a() {
            if (tk.this.f33082e == 0 || this.f33475a == null) {
                return -1;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeAddCircle(tkVar.f33082e, this.f33475a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (tk.this.f33082e == 0 || this.f33475a == null) {
                return -1;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeAddCircle(tkVar.f33082e, this.f33475a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$69 */
    public class AnonymousClass69 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33477a;

        /* renamed from: b */
        final /* synthetic */ HeatmapInfo f33478b;

        public AnonymousClass69(long j16, HeatmapInfo heatmapInfo) {
            this.f33477a = j16;
            this.f33478b = heatmapInfo;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeUpdateHeatmapOverlay(tkVar.f33082e, this.f33477a, this.f33478b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$7 */
    public class AnonymousClass7 implements CallbackRunnable<Boolean> {

        /* renamed from: a */
        final /* synthetic */ boolean f33480a;

        /* renamed from: b */
        final /* synthetic */ float f33481b;

        /* renamed from: c */
        final /* synthetic */ float f33482c;

        public AnonymousClass7(boolean z16, float f16, float f17) {
            z = z16;
            f = f16;
            f = f17;
        }

        private Boolean a() {
            if (tk.this.f33082e == 0) {
                return Boolean.FALSE;
            }
            if (z) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetScreenCenterOffset(tkVar.f33082e, f, f, true);
            } else {
                tk tkVar2 = tk.this;
                ey eyVar = tkVar2.f33087j.f31954p;
                fu fuVarA = eyVar.a(tkVar2.o());
                tk tkVar3 = tk.this;
                tkVar3.f33081d.nativeSetScreenCenterOffset(tkVar3.f33082e, f, f, false);
                fu fuVarA2 = eyVar.a(tk.this.o());
                double d16 = fuVarA2.f30905a;
                double d17 = d16 - fuVarA.f30905a;
                double d18 = fuVarA2.f30906b;
                GeoPoint geoPointA = eyVar.a(new fu(d16 + d17, d18 + (d18 - fuVarA.f30906b)));
                tk tkVar4 = tk.this;
                tkVar4.f33081d.nativeSetCenter(tkVar4.f33082e, geoPointA, false);
            }
            return Boolean.TRUE;
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Boolean run() {
            if (tk.this.f33082e == 0) {
                return Boolean.FALSE;
            }
            if (z) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetScreenCenterOffset(tkVar.f33082e, f, f, true);
            } else {
                tk tkVar2 = tk.this;
                ey eyVar = tkVar2.f33087j.f31954p;
                fu fuVarA = eyVar.a(tkVar2.o());
                tk tkVar3 = tk.this;
                tkVar3.f33081d.nativeSetScreenCenterOffset(tkVar3.f33082e, f, f, false);
                fu fuVarA2 = eyVar.a(tk.this.o());
                double d16 = fuVarA2.f30905a;
                double d17 = d16 - fuVarA.f30905a;
                double d18 = fuVarA2.f30906b;
                GeoPoint geoPointA = eyVar.a(new fu(d16 + d17, d18 + (d18 - fuVarA.f30906b)));
                tk tkVar4 = tk.this;
                tkVar4.f33081d.nativeSetCenter(tkVar4.f33082e, geoPointA, false);
            }
            return Boolean.TRUE;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$70 */
    public class AnonymousClass70 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33484a;

        public AnonymousClass70(long j16) {
            j = j16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeRemoveGLVisualizationOverlay(tkVar.f33082e, j);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$71 */
    public class AnonymousClass71 implements CallbackRunnable<VectorHeatAggregationUnit> {

        /* renamed from: a */
        final /* synthetic */ long f33486a;

        /* renamed from: b */
        final /* synthetic */ LatLng f33487b;

        public AnonymousClass71(long j16, LatLng latLng) {
            this.f33486a = j16;
            this.f33487b = latLng;
        }

        private VectorHeatAggregationUnit a() {
            if (tk.this.f33082e == 0) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.getAggregationUnit(tkVar.f33082e, this.f33486a, this.f33487b);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ VectorHeatAggregationUnit run() {
            if (tk.this.f33082e == 0) {
                return null;
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.getAggregationUnit(tkVar.f33082e, this.f33486a, this.f33487b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$72 */
    public class AnonymousClass72 implements CallbackRunnable<Long> {

        /* renamed from: a */
        final /* synthetic */ ArcLineOverlayInfo f33489a;

        public AnonymousClass72(ArcLineOverlayInfo arcLineOverlayInfo) {
            this.f33489a = arcLineOverlayInfo;
        }

        private Long a() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddArcLineOverlay(tkVar.f33082e, this.f33489a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Long run() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddArcLineOverlay(tkVar.f33082e, this.f33489a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$73 */
    public class AnonymousClass73 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33491a;

        /* renamed from: b */
        final /* synthetic */ ArcLineOverlayInfo f33492b;

        public AnonymousClass73(long j16, ArcLineOverlayInfo arcLineOverlayInfo) {
            this.f33491a = j16;
            this.f33492b = arcLineOverlayInfo;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeUpdateArcLineOverlay(tkVar.f33082e, this.f33491a, this.f33492b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$74 */
    public class AnonymousClass74 implements CallbackRunnable<Long> {

        /* renamed from: a */
        final /* synthetic */ ScatterPlotInfo f33494a;

        public AnonymousClass74(ScatterPlotInfo scatterPlotInfo) {
            this.f33494a = scatterPlotInfo;
        }

        private Long a() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddScatterOverlay(tkVar.f33082e, this.f33494a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Long run() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddScatterOverlay(tkVar.f33082e, this.f33494a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$75 */
    public class AnonymousClass75 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33496a;

        /* renamed from: b */
        final /* synthetic */ ScatterPlotInfo f33497b;

        public AnonymousClass75(long j16, ScatterPlotInfo scatterPlotInfo) {
            this.f33496a = j16;
            this.f33497b = scatterPlotInfo;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeUpdateScatterPlotOverlay(tkVar.f33082e, this.f33496a, this.f33497b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$76 */
    public class AnonymousClass76 implements CallbackRunnable<Long> {

        /* renamed from: a */
        final /* synthetic */ TrailOverlayInfo f33499a;

        public AnonymousClass76(TrailOverlayInfo trailOverlayInfo) {
            this.f33499a = trailOverlayInfo;
        }

        private Long a() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddTrailOverlay(tkVar.f33082e, this.f33499a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Long run() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddTrailOverlay(tkVar.f33082e, this.f33499a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$77 */
    public class AnonymousClass77 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33501a;

        /* renamed from: b */
        final /* synthetic */ TrailOverlayInfo f33502b;

        public AnonymousClass77(long j16, TrailOverlayInfo trailOverlayInfo) {
            this.f33501a = j16;
            this.f33502b = trailOverlayInfo;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeUpdateTrailOverlay(tkVar.f33082e, this.f33501a, this.f33502b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$78 */
    public class AnonymousClass78 implements CallbackRunnable<Boolean> {
        public AnonymousClass78() {
        }

        private Boolean a() {
            if (tk.this.f33082e == 0) {
                return Boolean.FALSE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeGetAndResetDirty(tkVar.f33082e));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Boolean run() {
            if (tk.this.f33082e == 0) {
                return Boolean.FALSE;
            }
            tk tkVar = tk.this;
            return Boolean.valueOf(tkVar.f33081d.nativeGetAndResetDirty(tkVar.f33082e));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$79 */
    public class AnonymousClass79 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33505a;

        /* renamed from: b */
        final /* synthetic */ CircleInfo f33506b;

        public AnonymousClass79(int i16, CircleInfo circleInfo) {
            this.f33505a = i16;
            this.f33506b = circleInfo;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            tk tkVar = tk.this;
            tkVar.f33081d.nativeUpdateCircle(tkVar.f33082e, this.f33505a, this.f33506b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$8 */
    public class AnonymousClass8 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33508a;

        /* renamed from: b */
        final /* synthetic */ int f33509b;

        /* renamed from: c */
        final /* synthetic */ int f33510c;

        /* renamed from: d */
        final /* synthetic */ int f33511d;

        public AnonymousClass8(int i16, int i17, int i18, int i19) {
            i = i16;
            i = i17;
            i = i18;
            i = i19;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetViewport(tkVar.f33082e, i, i, i, i);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$80 */
    public class AnonymousClass80 implements CallbackRunnable<Long> {

        /* renamed from: a */
        final /* synthetic */ GroundOverlayInfo f33513a;

        public AnonymousClass80(GroundOverlayInfo groundOverlayInfo) {
            this.f33513a = groundOverlayInfo;
        }

        private Long a() {
            GroundOverlayInfo groundOverlayInfo;
            if (tk.this.f33082e == 0 || (groundOverlayInfo = this.f33513a) == null || !groundOverlayInfo.checkValid()) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddGroundOverlay(tkVar.f33082e, this.f33513a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Long run() {
            GroundOverlayInfo groundOverlayInfo;
            if (tk.this.f33082e == 0 || (groundOverlayInfo = this.f33513a) == null || !groundOverlayInfo.checkValid()) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddGroundOverlay(tkVar.f33082e, this.f33513a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$81 */
    public class AnonymousClass81 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33515a;

        /* renamed from: b */
        final /* synthetic */ GroundOverlayInfo f33516b;

        public AnonymousClass81(long j16, GroundOverlayInfo groundOverlayInfo) {
            this.f33515a = j16;
            this.f33516b = groundOverlayInfo;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0 || this.f33515a == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeUpdateGroundOverlay(tkVar.f33082e, this.f33515a, this.f33516b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$82 */
    public class AnonymousClass82 implements CallbackRunnable<Long> {

        /* renamed from: a */
        final /* synthetic */ IntersectionOverlayInfo f33518a;

        public AnonymousClass82(IntersectionOverlayInfo intersectionOverlayInfo) {
            this.f33518a = intersectionOverlayInfo;
        }

        private Long a() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddIntersectionOverlay(tkVar.f33082e, this.f33518a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Long run() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddIntersectionOverlay(tkVar.f33082e, this.f33518a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$83 */
    public class AnonymousClass83 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33520a;

        /* renamed from: b */
        final /* synthetic */ IntersectionOverlayInfo f33521b;

        public AnonymousClass83(long j16, IntersectionOverlayInfo intersectionOverlayInfo) {
            this.f33520a = j16;
            this.f33521b = intersectionOverlayInfo;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e != 0) {
                long j16 = this.f33520a;
                if (j16 == 0) {
                    return;
                }
                tk.this.f33081d.nativeUpdateIntersectionOverlay(j16, this.f33521b);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$84 */
    public class AnonymousClass84 implements CallbackRunnable<Long> {

        /* renamed from: a */
        final /* synthetic */ GLModelInfo f33523a;

        public AnonymousClass84(GLModelInfo gLModelInfo) {
            this.f33523a = gLModelInfo;
        }

        private Long a() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddGLModel(tkVar.f33082e, this.f33523a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Long run() {
            if (tk.this.f33082e == 0) {
                return 0L;
            }
            tk tkVar = tk.this;
            return Long.valueOf(tkVar.f33081d.nativeAddGLModel(tkVar.f33082e, this.f33523a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$85 */
    public class AnonymousClass85 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33525a;

        /* renamed from: b */
        final /* synthetic */ GLModelInfo f33526b;

        public AnonymousClass85(long j16, GLModelInfo gLModelInfo) {
            this.f33525a = j16;
            this.f33526b = gLModelInfo;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0 || this.f33525a == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeUpdateGLModel(tkVar.f33082e, this.f33525a, this.f33526b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$86 */
    public class AnonymousClass86 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33528a;

        /* renamed from: b */
        final /* synthetic */ int f33529b;

        /* renamed from: c */
        final /* synthetic */ float f33530c;

        /* renamed from: d */
        final /* synthetic */ boolean f33531d;

        public AnonymousClass86(long j16, int i16, float f16, boolean z16) {
            this.f33528a = j16;
            this.f33529b = i16;
            this.f33530c = f16;
            this.f33531d = z16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0 || this.f33528a == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeStartGLModelSkeletonAnimation(tkVar.f33082e, this.f33528a, this.f33529b, this.f33530c, this.f33531d);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$87 */
    public class AnonymousClass87 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33533a;

        public AnonymousClass87(long j16) {
            this.f33533a = j16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0 || this.f33533a == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeStopGLModelSkeletonAnimation(tkVar.f33082e, this.f33533a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$88 */
    public class AnonymousClass88 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ long f33535a;

        public AnonymousClass88(long j16) {
            this.f33535a = j16;
        }

        private Integer a() {
            if (tk.this.f33082e == 0) {
                return 0;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeGetGLModelSkeletonAnimationCount(tkVar.f33082e, this.f33535a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (tk.this.f33082e == 0) {
                return 0;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeGetGLModelSkeletonAnimationCount(tkVar.f33082e, this.f33535a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$89 */
    public class AnonymousClass89 implements CallbackRunnable<float[]> {

        /* renamed from: a */
        final /* synthetic */ long f33537a;

        public AnonymousClass89(long j16) {
            this.f33537a = j16;
        }

        private float[] a() {
            if (tk.this.f33082e == 0) {
                return new float[0];
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetGLModelSkeletonAnimationDuration(tkVar.f33082e, this.f33537a);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ float[] run() {
            if (tk.this.f33082e == 0) {
                return new float[0];
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetGLModelSkeletonAnimationDuration(tkVar.f33082e, this.f33537a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$9 */
    public class AnonymousClass9 implements ne.a {
        public AnonymousClass9() {
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (0 == tk.this.f33082e) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            tk tkVar = tk.this;
            if (tkVar.f33088k == 0) {
                tkVar.f33081d.nativeUpdateFrame(tkVar.f33082e, 0.0d);
            } else {
                tkVar.f33081d.nativeUpdateFrame(tkVar.f33082e, jElapsedRealtime - tk.this.f33088k);
            }
            tk.this.f33088k = jElapsedRealtime;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$90 */
    public class AnonymousClass90 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ int f33540a;

        public AnonymousClass90(int i16) {
            this.f33540a = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            tk tkVar = tk.this;
            tkVar.f33081d.nativeDeleteCircle(tkVar.f33082e, this.f33540a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$91 */
    public class AnonymousClass91 implements CallbackRunnable<String[]> {

        /* renamed from: a */
        final /* synthetic */ long f33542a;

        public AnonymousClass91(long j16) {
            this.f33542a = j16;
        }

        private String[] a() {
            if (tk.this.f33082e == 0) {
                return new String[0];
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetGLModelSkeletonAnimationName(tkVar.f33082e, this.f33542a);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ String[] run() {
            if (tk.this.f33082e == 0) {
                return new String[0];
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetGLModelSkeletonAnimationName(tkVar.f33082e, this.f33542a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$92 */
    public class AnonymousClass92 implements CallbackRunnable<String[]> {

        /* renamed from: a */
        final /* synthetic */ long f33544a;

        public AnonymousClass92(long j16) {
            this.f33544a = j16;
        }

        private String[] a() {
            if (tk.this.f33082e == 0) {
                return new String[0];
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetVariantNames(tkVar.f33082e, this.f33544a);
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ String[] run() {
            if (tk.this.f33082e == 0) {
                return new String[0];
            }
            tk tkVar = tk.this;
            return tkVar.f33081d.nativeGetVariantNames(tkVar.f33082e, this.f33544a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$93 */
    public class AnonymousClass93 implements CallbackRunnable<Integer> {

        /* renamed from: a */
        final /* synthetic */ long f33546a;

        public AnonymousClass93(long j16) {
            this.f33546a = j16;
        }

        private Integer a() {
            if (tk.this.f33082e == 0) {
                return 0;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeGetCurrentMaterialVariant(tkVar.f33082e, this.f33546a));
        }

        @Override // com.tencent.map.tools.CallbackRunnable
        public final /* synthetic */ Integer run() {
            if (tk.this.f33082e == 0) {
                return 0;
            }
            tk tkVar = tk.this;
            return Integer.valueOf(tkVar.f33081d.nativeGetCurrentMaterialVariant(tkVar.f33082e, this.f33546a));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$94 */
    public class AnonymousClass94 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33548a;

        /* renamed from: b */
        final /* synthetic */ int f33549b;

        public AnonymousClass94(long j16, int i16) {
            this.f33548a = j16;
            this.f33549b = i16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0 || this.f33548a == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetMaterialVariant(tkVar.f33082e, this.f33548a, this.f33549b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$95 */
    public class AnonymousClass95 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33551a;

        /* renamed from: b */
        final /* synthetic */ float f33552b;

        /* renamed from: c */
        final /* synthetic */ float f33553c;

        /* renamed from: d */
        final /* synthetic */ float f33554d;

        public AnonymousClass95(long j16, float f16, float f17, float f18) {
            this.f33551a = j16;
            this.f33552b = f16;
            this.f33553c = f17;
            this.f33554d = f18;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0 || this.f33551a == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetMonoColor(tkVar.f33082e, this.f33551a, this.f33552b, this.f33553c, this.f33554d);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$96 */
    public class AnonymousClass96 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ long f33556a;

        public AnonymousClass96(long j16) {
            this.f33556a = j16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0 || this.f33556a == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeResetMonoColor(tkVar.f33082e, this.f33556a);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$97 */
    public class AnonymousClass97 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ LightColor f33558a;

        /* renamed from: b */
        final /* synthetic */ float f33559b;

        public AnonymousClass97(LightColor lightColor, float f16) {
            this.f33558a = lightColor;
            this.f33559b = f16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetAmbientLight(tkVar.f33082e, this.f33558a, this.f33559b);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$98 */
    public class AnonymousClass98 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ LightType f33561a;

        /* renamed from: b */
        final /* synthetic */ LightColor f33562b;

        /* renamed from: c */
        final /* synthetic */ LightDirection f33563c;

        /* renamed from: d */
        final /* synthetic */ float f33564d;

        public AnonymousClass98(LightType lightType, LightColor lightColor, LightDirection lightDirection, float f16) {
            this.f33561a = lightType;
            this.f33562b = lightColor;
            this.f33563c = lightDirection;
            this.f33564d = f16;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.nativeSetSpotOrDirectionalLight(tkVar.f33082e, this.f33561a, this.f33562b, this.f33563c, this.f33564d);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$99 */
    public class AnonymousClass99 implements ne.a {

        /* renamed from: a */
        final /* synthetic */ TrafficStyle f33566a;

        public AnonymousClass99(TrafficStyle trafficStyle) {
            trafficStyle = trafficStyle;
        }

        @Override // com.tencent.mapsdk.internal.ne.a
        public final void a(GL10 gl10) {
            if (tk.this.f33082e == 0) {
                return;
            }
            tk tkVar = tk.this;
            tkVar.f33081d.setTrafficStyle(tkVar.f33082e, trafficStyle);
        }
    }

    public tk(Context context, ne neVar) {
        AnonymousClass1 anonymousClass1 = new mb() { // from class: com.tencent.mapsdk.internal.tk.1
            public AnonymousClass1() {
            }

            @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
            public final void a(String str, byte[] bArr) {
                synchronized (tk.this.f33090m) {
                    if (tk.this.f33082e != 0 && !TextUtils.isEmpty(str)) {
                        tk.this.a(str, bArr);
                    }
                }
            }

            @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
            public final void a(String str, lx lxVar) {
                if (lxVar != lx.CANCEL && lxVar != lx.ERROR) {
                    LogUtil.c(la.a.f31700c, "download url: " + str + ", status: " + lxVar.name());
                    return;
                }
                LogUtil.e(la.a.f31700c, "download url: " + str + ", status: " + lxVar.name());
            }
        };
        this.f33085h = anonymousClass1;
        this.f33088k = 0L;
        this.f33089l = 0L;
        this.f33091x = 1.0f;
        this.f33092y = null;
        this.f33090m = new Object();
        this.f33093z = new ReentrantLock();
        this.f33081d = new JNI();
        lw lwVar = new lw();
        this.f33084g = lwVar;
        lwVar.a(anonymousClass1);
        this.f33087j = neVar;
        this.f33091x = context.getResources().getDisplayMetrics().density;
    }

    private Object B() {
        return this.f33090m;
    }

    private void C() {
        this.f33087j.f31963y = true;
    }

    private void D() {
        lw lwVar = this.f33084g;
        if (lwVar != null) {
            lwVar.b(this.f33085h);
            this.f33084g.a();
        }
        if (this.f33082e != 0) {
            long j16 = this.f33082e;
            synchronized (this.f33090m) {
                this.f33082e = 0L;
                this.f33081d.nativeDestroyEngine(j16);
            }
        }
        this.f33087j = null;
        this.f33081d.destory();
    }

    private int E() {
        ne neVar = this.f33087j;
        if (neVar != null) {
            return neVar.N;
        }
        return -1;
    }

    private boolean F() {
        if (this.f33082e == 0) {
            return false;
        }
        if (SystemClock.elapsedRealtime() - this.f33089l > 560) {
            this.f33081d.nativeClearDownloadURLCache(this.f33082e);
            this.f33089l = SystemClock.elapsedRealtime();
        }
        return this.f33081d.nativeGenerateTextures(this.f33082e);
    }

    private boolean G() {
        return ((Boolean) a((CallbackRunnable<AnonymousClass106>) new AnonymousClass106(), (AnonymousClass106) Boolean.FALSE)).booleanValue();
    }

    private ru[] H() {
        return (ru[]) a(new AnonymousClass35(), (AnonymousClass35) null);
    }

    private void I() {
        a(new AnonymousClass120());
    }

    private void J() {
        a(new AnonymousClass121());
    }

    private long K() {
        return this.f33082e;
    }

    private void L() {
        if (0 == this.f33082e) {
            return;
        }
        a(new AnonymousClass146());
    }

    private int M() {
        return ((Integer) a((CallbackRunnable<AnonymousClass163>) new CallbackRunnable<Integer>() { // from class: com.tencent.mapsdk.internal.tk.163
            public AnonymousClass163() {
            }

            private Integer a() {
                if (0 == tk.this.f33082e) {
                    return -1;
                }
                tk tkVar = tk.this;
                return Integer.valueOf(tkVar.f33081d.nativeGetIndoorCurrentFloorId(tkVar.f33082e));
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ Integer run() {
                if (0 == tk.this.f33082e) {
                    return -1;
                }
                tk tkVar = tk.this;
                return Integer.valueOf(tkVar.f33081d.nativeGetIndoorCurrentFloorId(tkVar.f33082e));
            }
        }, (AnonymousClass163) (-1))).intValue();
    }

    private String[] N() {
        return (String[]) a(new AnonymousClass164(), (AnonymousClass164) null);
    }

    private Rect O() {
        return (Rect) a(new AnonymousClass166(), (AnonymousClass166) null);
    }

    private String P() {
        return (String) a(new AnonymousClass167(), (AnonymousClass167) null);
    }

    private void Q() {
        ne neVar;
        if (0 == this.f33082e || (neVar = this.f33087j) == null) {
            return;
        }
        neVar.a(new AnonymousClass5());
    }

    private void R() {
        a(new AnonymousClass9());
    }

    private boolean S() {
        return ((Boolean) a((CallbackRunnable<AnonymousClass10>) new AnonymousClass10(), (AnonymousClass10) Boolean.FALSE)).booleanValue();
    }

    private int T() {
        return this.f33081d.nativeGetLanguage(this.f33082e);
    }

    private void U() {
        if (this.f33082e == 0) {
            return;
        }
        b(new AnonymousClass38());
    }

    private String V() {
        return (String) a((CallbackRunnable<AnonymousClass47>) new AnonymousClass47(), (AnonymousClass47) "");
    }

    private String W() {
        return (String) a((CallbackRunnable<AnonymousClass48>) new AnonymousClass48(), (AnonymousClass48) "");
    }

    private String X() {
        return (String) a(new AnonymousClass51(), (AnonymousClass51) null);
    }

    private void Y() {
        a(new AnonymousClass102());
    }

    private static void Z() {
    }

    private static void aa() {
    }

    private float[] ab() {
        return this.f33081d.nativeGLProjectMatrix();
    }

    private int[] ad() {
        return this.f33081d.nativeGLViewport();
    }

    private float ae() {
        return this.f33081d.nativeGLViewScaleRatio();
    }

    private void g(String str) {
        a(new AnonymousClass123(str));
    }

    private void i(int i16) {
        a(new AnonymousClass172(i16));
    }

    private void j(int i16) {
        if (this.f33082e == 0 || i16 < 0 || this.f33087j == null) {
            return;
        }
        a(new AnonymousClass90(i16));
    }

    private void k(int i16) {
        a(new AnonymousClass111(i16));
    }

    private void o(int i16) {
        if (0 == this.f33082e) {
            return;
        }
        a(new AnonymousClass177(i16));
    }

    public final Context A() {
        ne neVar = this.f33087j;
        if (neVar == null) {
            return null;
        }
        return neVar.getContext();
    }

    @Deprecated
    public final boolean h() {
        return ((Boolean) a((CallbackRunnable<AnonymousClass150>) new CallbackRunnable<Boolean>() { // from class: com.tencent.mapsdk.internal.tk.150
            public AnonymousClass150() {
            }

            private Boolean a() {
                if (tk.this.f33082e == 0) {
                    return Boolean.TRUE;
                }
                tk tkVar = tk.this;
                return Boolean.valueOf(tkVar.f33081d.nativeIsMapDrawFinished(tkVar.f33082e));
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ Boolean run() {
                if (tk.this.f33082e == 0) {
                    return Boolean.TRUE;
                }
                tk tkVar = tk.this;
                return Boolean.valueOf(tkVar.f33081d.nativeIsMapDrawFinished(tkVar.f33082e));
            }
        }, (AnonymousClass150) Boolean.TRUE)).booleanValue();
    }

    public final void l() {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.116
            public AnonymousClass116() {
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeShowStreetRoad(tkVar.f33082e);
            }
        });
    }

    public final void m() {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.118
            public AnonymousClass118() {
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeHideStreetRoad(tkVar.f33082e);
                }
            }
        });
    }

    public final boolean n() {
        return ((Boolean) a((CallbackRunnable<AnonymousClass140>) new CallbackRunnable<Boolean>() { // from class: com.tencent.mapsdk.internal.tk.140
            public AnonymousClass140() {
            }

            private Boolean a() {
                if (tk.this.f33082e == 0) {
                    return Boolean.FALSE;
                }
                tk tkVar = tk.this;
                return Boolean.valueOf(tkVar.f33081d.nativeNeedRedraw(tkVar.f33082e));
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ Boolean run() {
                if (tk.this.f33082e == 0) {
                    return Boolean.FALSE;
                }
                tk tkVar = tk.this;
                return Boolean.valueOf(tkVar.f33081d.nativeNeedRedraw(tkVar.f33082e));
            }
        }, (AnonymousClass140) Boolean.FALSE)).booleanValue();
    }

    public final float p() {
        if (0 == this.f33082e) {
            return 1.0f;
        }
        return (float) this.f33081d.nativeGetScale(this.f33082e);
    }

    @Override // com.tencent.mapsdk.internal.pb
    public final void p_() {
        pb pbVar;
        ne neVar = this.f33087j;
        if (neVar == null || (pbVar = neVar.f31935J) == null) {
            return;
        }
        pbVar.p_();
    }

    public final int q() {
        if (0 == this.f33082e) {
            return 20;
        }
        return this.f33081d.nativeGetScaleLevel(this.f33082e);
    }

    public final float r() {
        if (0 == this.f33082e) {
            return 0.0f;
        }
        return this.f33081d.nativeGetSkew(this.f33082e);
    }

    public final float s() {
        if (0 == this.f33082e) {
            return 0.0f;
        }
        return this.f33081d.nativeGetRotate(this.f33082e);
    }

    public final float t() {
        if (0 == this.f33082e) {
            return 0.0f;
        }
        return this.f33081d.nativeMapSightGetOnScreenHeight(this.f33082e);
    }

    public final int u() {
        if (0 == this.f33082e) {
            return 1;
        }
        return this.f33081d.nativeGetMapStyle(this.f33082e);
    }

    public final boolean v() {
        return ((Boolean) a((CallbackRunnable<AnonymousClass23>) new CallbackRunnable<Boolean>() { // from class: com.tencent.mapsdk.internal.tk.23
            public AnonymousClass23() {
            }

            private Boolean a() {
                if (tk.this.f33082e == 0) {
                    return Boolean.FALSE;
                }
                tk tkVar = tk.this;
                return Boolean.valueOf(tkVar.f33081d.nativeIsTileOverlayEnabled(tkVar.f33082e));
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ Boolean run() {
                if (tk.this.f33082e == 0) {
                    return Boolean.FALSE;
                }
                tk tkVar = tk.this;
                return Boolean.valueOf(tkVar.f33081d.nativeIsTileOverlayEnabled(tkVar.f33082e));
            }
        }, (AnonymousClass23) Boolean.FALSE)).booleanValue();
    }

    public final void w() {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.32
            public AnonymousClass32() {
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (0 == tk.this.f33082e) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeClearRouteNameSegments(tkVar.f33082e);
            }
        });
    }

    public final ArrayList<MapPoi> x() {
        return (ArrayList) a(new CallbackRunnable<ArrayList<MapPoi>>() { // from class: com.tencent.mapsdk.internal.tk.52
            public AnonymousClass52() {
            }

            private ArrayList<MapPoi> a() {
                if (tk.this.f33082e == 0) {
                    return null;
                }
                tk tkVar = tk.this;
                return tkVar.f33081d.nativeGetPoisInScreen(tkVar.f33082e);
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ ArrayList<MapPoi> run() {
                if (tk.this.f33082e == 0) {
                    return null;
                }
                tk tkVar = tk.this;
                return tkVar.f33081d.nativeGetPoisInScreen(tkVar.f33082e);
            }
        }, (AnonymousClass52) null);
    }

    public final boolean y() {
        return ((Boolean) a((CallbackRunnable<AnonymousClass78>) new CallbackRunnable<Boolean>() { // from class: com.tencent.mapsdk.internal.tk.78
            public AnonymousClass78() {
            }

            private Boolean a() {
                if (tk.this.f33082e == 0) {
                    return Boolean.FALSE;
                }
                tk tkVar = tk.this;
                return Boolean.valueOf(tkVar.f33081d.nativeGetAndResetDirty(tkVar.f33082e));
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ Boolean run() {
                if (tk.this.f33082e == 0) {
                    return Boolean.FALSE;
                }
                tk tkVar = tk.this;
                return Boolean.valueOf(tkVar.f33081d.nativeGetAndResetDirty(tkVar.f33082e));
            }
        }, (AnonymousClass78) Boolean.FALSE)).booleanValue();
    }

    public final float[] z() {
        double[] dArrNativeGLViewMatrix = this.f33081d.nativeGLViewMatrix();
        if (dArrNativeGLViewMatrix == null || dArrNativeGLViewMatrix.length == 0) {
            return null;
        }
        PointF pointFA = this.f33087j.f31954p.a(kr.a(this.f33087j.f31947i.o()));
        a(dArrNativeGLViewMatrix, pointFA.x, -pointFA.y);
        float[] fArr = new float[dArrNativeGLViewMatrix.length];
        for (int i16 = 0; i16 < dArrNativeGLViewMatrix.length; i16++) {
            fArr[i16] = new BigDecimal(dArrNativeGLViewMatrix[i16]).floatValue();
        }
        return fArr;
    }

    private void b(int i16, int i17, int i18, int i19, int i26) {
        b(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.24

            /* renamed from: a */
            final /* synthetic */ int f33361a;

            /* renamed from: b */
            final /* synthetic */ int f33362b;

            /* renamed from: c */
            final /* synthetic */ int f33363c;

            /* renamed from: d */
            final /* synthetic */ int f33364d;

            /* renamed from: e */
            final /* synthetic */ int f33365e;

            public AnonymousClass24(int i162, int i172, int i182, int i192, int i262) {
                i = i162;
                i = i172;
                i = i182;
                i = i192;
                i = i262;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeCheckTrafficBlockCacheForReplay(tkVar.f33082e, i, i, i, i, i);
                }
            }
        });
    }

    private void c(String str) {
        if (this.f33082e == 0 || this.f33087j == null) {
            return;
        }
        this.f33081d.nativeSetSkyBoxTexture(this.f33082e, str);
    }

    private CityTrafficInfo e(String str) {
        return (CityTrafficInfo) a(new CallbackRunnable<CityTrafficInfo>() { // from class: com.tencent.mapsdk.internal.tk.46

            /* renamed from: a */
            final /* synthetic */ String f33422a;

            public AnonymousClass46(String str2) {
                str = str2;
            }

            private CityTrafficInfo a() {
                if (tk.this.f33082e == 0) {
                    return null;
                }
                CityTrafficInfo cityTrafficInfo = new CityTrafficInfo();
                tk tkVar = tk.this;
                tkVar.f33081d.nativeGetTrafficCityInfo(tkVar.f33082e, str, cityTrafficInfo);
                return cityTrafficInfo;
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ CityTrafficInfo run() {
                if (tk.this.f33082e == 0) {
                    return null;
                }
                CityTrafficInfo cityTrafficInfo = new CityTrafficInfo();
                tk tkVar = tk.this;
                tkVar.f33081d.nativeGetTrafficCityInfo(tkVar.f33082e, str, cityTrafficInfo);
                return cityTrafficInfo;
            }
        }, (AnonymousClass46) null);
    }

    private void g(qv qvVar) {
        if (this.f33082e == 0) {
            return;
        }
        a(new AnonymousClass133(qvVar));
    }

    private void h(qv qvVar) {
        if (this.f33082e == 0) {
            return;
        }
        a(new AnonymousClass134(qvVar));
    }

    private void k(qv qvVar) {
        if (this.f33082e == 0) {
            return;
        }
        a(new AnonymousClass137(qvVar));
    }

    private void l(int i16) {
        a(new AnonymousClass160(i16));
    }

    private void m(boolean z16) {
        a(new AnonymousClass141(z16));
    }

    private void n(int i16) {
        if (0 == this.f33082e) {
            return;
        }
        a(new AnonymousClass169(i16));
    }

    @Override // com.tencent.mapsdk.internal.bs
    public final int d() {
        return ((Integer) a((CallbackRunnable<AnonymousClass117>) new CallbackRunnable<Integer>() { // from class: com.tencent.mapsdk.internal.tk.117
            public AnonymousClass117() {
            }

            private Integer a() {
                if (tk.this.f33082e == 0) {
                    return -1;
                }
                tk tkVar = tk.this;
                return Integer.valueOf(tkVar.f33081d.nativeClearCache(tkVar.f33082e));
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ Integer run() {
                if (tk.this.f33082e == 0) {
                    return -1;
                }
                tk tkVar = tk.this;
                return Integer.valueOf(tkVar.f33081d.nativeClearCache(tkVar.f33082e));
            }
        }, (AnonymousClass117) (-1))).intValue();
    }

    @Override // com.tencent.mapsdk.internal.bs
    public final void f() {
        b(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.139
            public AnonymousClass139() {
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeUnlockEngine(tkVar.f33082e);
            }
        });
    }

    public final GeoPoint[] i() {
        GeoPoint[] geoPointArr = new GeoPoint[4];
        GeoPoint geoPoint = new GeoPoint(39984186, 116307503);
        for (int i16 = 0; i16 < 4; i16++) {
            geoPointArr[i16] = geoPoint;
        }
        return (GeoPoint[]) b((CallbackRunnable<AnonymousClass114>) new CallbackRunnable<GeoPoint[]>() { // from class: com.tencent.mapsdk.internal.tk.114

            /* renamed from: a */
            final /* synthetic */ GeoPoint[] f33134a;

            public AnonymousClass114(GeoPoint[] geoPointArr2) {
                geoPointArr = geoPointArr2;
            }

            private GeoPoint[] a() {
                if (tk.this.f33082e == 0) {
                    return geoPointArr;
                }
                double[] dArr = new double[8];
                tk tkVar = tk.this;
                tkVar.f33081d.nativeFromMapSight(tkVar.f33082e, dArr);
                return new GeoPoint[]{new GeoPoint((int) (dArr[1] * 1000000.0d), (int) (dArr[0] * 1000000.0d)), new GeoPoint((int) (dArr[3] * 1000000.0d), (int) (dArr[2] * 1000000.0d)), new GeoPoint((int) (dArr[5] * 1000000.0d), (int) (dArr[4] * 1000000.0d)), new GeoPoint((int) (dArr[7] * 1000000.0d), (int) (dArr[6] * 1000000.0d))};
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ GeoPoint[] run() {
                if (tk.this.f33082e == 0) {
                    return geoPointArr;
                }
                double[] dArr = new double[8];
                tk tkVar = tk.this;
                tkVar.f33081d.nativeFromMapSight(tkVar.f33082e, dArr);
                return new GeoPoint[]{new GeoPoint((int) (dArr[1] * 1000000.0d), (int) (dArr[0] * 1000000.0d)), new GeoPoint((int) (dArr[3] * 1000000.0d), (int) (dArr[2] * 1000000.0d)), new GeoPoint((int) (dArr[5] * 1000000.0d), (int) (dArr[4] * 1000000.0d)), new GeoPoint((int) (dArr[7] * 1000000.0d), (int) (dArr[6] * 1000000.0d))};
            }
        }, (AnonymousClass114) geoPointArr2);
    }

    private void a(op opVar) {
        this.f33083f = opVar;
    }

    private void b(PolygonInfo polygonInfo) {
        a(new AnonymousClass101(polygonInfo));
    }

    private void e(qv qvVar) {
        a(new AnonymousClass131(qvVar));
    }

    private boolean f(String str) {
        return ((Boolean) a((CallbackRunnable<AnonymousClass115>) new AnonymousClass115(str), (AnonymousClass115) Boolean.FALSE)).booleanValue();
    }

    private void j(qv qvVar) {
        if (this.f33082e == 0) {
            return;
        }
        a(new AnonymousClass136(qvVar));
    }

    private void l(qv qvVar) {
        a(new AnonymousClass40(qvVar));
    }

    private void m(int i16) {
        a(new AnonymousClass162(i16));
    }

    private void o(boolean z16) {
        if (0 == this.f33082e) {
            return;
        }
        a(new AnonymousClass178(z16));
    }

    private void p(int i16) {
        ne neVar;
        if (0 == this.f33082e || (neVar = this.f33087j) == null) {
            return;
        }
        neVar.a(new AnonymousClass3(i16));
    }

    private void q(int i16) {
        if (this.f33082e == 0) {
            return;
        }
        this.f33081d.nativeSetLanguage(this.f33082e, i16);
    }

    private boolean r(int i16) {
        return ((Boolean) a((CallbackRunnable<AnonymousClass53>) new AnonymousClass53(i16), (AnonymousClass53) Boolean.FALSE)).booleanValue();
    }

    private void s(int i16) {
        a(new AnonymousClass63(i16));
    }

    private void a(ox oxVar) {
        this.f33086i = oxVar;
    }

    private void b(qv qvVar) {
        a(new AnonymousClass125(qvVar));
    }

    private void f(qv qvVar) {
        if (this.f33082e == 0) {
            return;
        }
        a(new AnonymousClass132(qvVar));
    }

    private void h(String str) {
        if (0 == this.f33082e) {
            return;
        }
        a(new AnonymousClass154(str));
    }

    private void n(boolean z16) {
        if (this.f33082e == 0) {
            return;
        }
        a(new AnonymousClass171(z16));
    }

    @Override // com.tencent.mapsdk.internal.bs
    public final void c() {
        b(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.128
            public AnonymousClass128() {
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeLockEngine(tkVar.f33082e);
            }
        });
    }

    public final void e(boolean z16) {
        if (0 == this.f33082e || this.f33087j == null) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.159

            /* renamed from: a */
            final /* synthetic */ boolean f33248a;

            public AnonymousClass159(boolean z162) {
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetIndoorBuildingStyle(tkVar.f33082e, z ? 1 : 0);
                }
            }
        });
    }

    public final void g(boolean z16) {
        if (0 == this.f33082e) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.182

            /* renamed from: a */
            final /* synthetic */ boolean f33309a;

            public AnonymousClass182(boolean z162) {
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetLocationCompassMarkerHidden(tkVar.f33082e, z);
                }
            }
        });
    }

    public final void k(boolean z16) {
        if (this.f33082e == 0) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.39

            /* renamed from: a */
            final /* synthetic */ boolean f33405a;

            public AnonymousClass39(boolean z162) {
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSwitchEngineForeGround(tkVar.f33082e, z);
                }
            }
        });
    }

    public final void l(boolean z16) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.43

            /* renamed from: a */
            final /* synthetic */ boolean f33416a;

            public AnonymousClass43(boolean z162) {
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeEnablePOI(tkVar.f33082e, z);
            }
        });
    }

    private void c(int i16, int i17) {
        b(new AnonymousClass2(i16, i17));
    }

    private int d(String str) {
        return ((Integer) a((CallbackRunnable<AnonymousClass161>) new AnonymousClass161(str), (AnonymousClass161) 0)).intValue();
    }

    private void i(qv qvVar) {
        if (this.f33082e == 0) {
            return;
        }
        a(new AnonymousClass135(qvVar));
    }

    private int l(String str) {
        return ((Integer) a((CallbackRunnable<AnonymousClass50>) new AnonymousClass50(str), (AnonymousClass50) (-1))).intValue();
    }

    private void p(boolean z16) {
        a(new AnonymousClass44(z16));
    }

    private void q(boolean z16) {
        a(new AnonymousClass45(z16));
    }

    public final boolean a(Context context, oo ooVar, w wVar, String str, String str2, String str3) {
        int[] iArr = new int[1];
        this.f33081d.initCallback(ooVar, wVar, this, this, this, this, this.f33087j.f31949k, this, this, this, this, this);
        this.f33082e = this.f33081d.nativeInitEngine(str, str2, str3, hs.a(context), 256, hs.a(context), iArr, false, Language.zh.ordinal());
        if (iArr[0] != 0) {
            LogUtil.b("init engine fail:" + iArr[0]);
            LogUtil.a(E()).e(la.a.f31698a, "init engine fail: " + iArr[0]);
            this.f33082e = 0L;
            return false;
        }
        LogUtil.a(E()).c(la.a.f31698a, "init engine success: " + iArr[0]);
        this.f33081d.nativeSetCenter(this.f33082e, new GeoPoint(39984186, 116307503), false);
        this.f33081d.registerCallback(this.f33082e);
        this.f33081d.nativeSetTrafficColor(this.f33082e, f33072o, f33074q, f33076s, -16777063);
        lb.a(kx.f31639b, E());
        return true;
    }

    @Override // com.tencent.mapsdk.internal.ot
    public final void b(String str, lt ltVar) {
        DataSource dataSource = DataSource.get(ltVar.f31813b);
        LogUtil.b(kx.B, "onRequestDownload DataSource:" + dataSource + " uri:" + str);
        if (dataSource == DataSource.TILE_OVERLAY) {
            MapTileID mapTileID = (MapTileID) ltVar.f31815d;
            int tileTag = mapTileID.getTileTag();
            LogUtil.b(kx.f31640c, "onRequestDownload tileOverlayId:".concat(String.valueOf(tileTag)));
            qz qzVarA = this.f33087j.K.a(tileTag);
            if (qzVarA != null) {
                LogUtil.c(kx.f31640c, "onRequestDownload found TileOverlay");
                qzVarA.d().a(str, new rd(qzVarA.f32566q), ltVar.f31814c);
                lb.e(kx.f31640c, "req-count", E());
                lb.e(kx.f31640c, "R/" + mapTileID.getX() + "-" + mapTileID.getY() + "-" + mapTileID.getZ(), E());
                return;
            }
        }
        this.f33084g.a(str, this.f33087j.f31962x.d());
        lb.e(kx.f31639b, "req-count", E());
    }

    public final void j(boolean z16) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.25

            /* renamed from: a */
            final /* synthetic */ boolean f33367a;

            public AnonymousClass25(boolean z162) {
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetTileOverlayEnabled(tkVar.f33082e, z);
            }
        });
    }

    public final GeoPoint o() {
        return (GeoPoint) a((CallbackRunnable<AnonymousClass190>) new CallbackRunnable<GeoPoint>() { // from class: com.tencent.mapsdk.internal.tk.190
            public AnonymousClass190() {
            }

            private GeoPoint a() {
                if (0 == tk.this.f33082e) {
                    return null;
                }
                GeoPoint geoPoint = new GeoPoint();
                tk tkVar = tk.this;
                tkVar.f33081d.nativeGetCenterMapPoint(tkVar.f33082e, geoPoint);
                return geoPoint;
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ GeoPoint run() {
                if (0 == tk.this.f33082e) {
                    return null;
                }
                GeoPoint geoPoint = new GeoPoint();
                tk tkVar = tk.this;
                tkVar.f33081d.nativeGetCenterMapPoint(tkVar.f33082e, geoPoint);
                return geoPoint;
            }
        }, (AnonymousClass190) new GeoPoint());
    }

    private void j(String str) {
        if (this.f33082e == 0) {
            return;
        }
        a(new AnonymousClass41(str));
    }

    private void k(String str) {
        if (this.f33082e == 0) {
            return;
        }
        a(new AnonymousClass42(str));
    }

    public final void c(boolean z16) {
        if (this.f33082e == 0 || this.f33087j == null) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.157

            /* renamed from: a */
            final /* synthetic */ boolean f33244a;

            public AnonymousClass157(boolean z162) {
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeLandMarkEnabled(tkVar.f33082e, z);
                }
            }
        });
    }

    public final void e(int i16) {
        if (0 == this.f33082e) {
            return;
        }
        this.f33081d.nativeSetMapStyle(this.f33082e, i16, false);
    }

    public final void f(boolean z16) {
        if (0 == this.f33082e) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.179

            /* renamed from: a */
            final /* synthetic */ boolean f33296a;

            public AnonymousClass179(boolean z162) {
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetLocationMarkerHidden(tkVar.f33082e, z);
                }
            }
        });
    }

    public final void g(int i16) {
        if (this.f33082e == 0 || this.f33087j == null) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.22

            /* renamed from: a */
            final /* synthetic */ int f33358a;

            public AnonymousClass22(int i162) {
                i = i162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeReloadTileOverlay(tkVar.f33082e, i);
                }
            }
        });
    }

    public final void h(boolean z16) {
        if (0 == this.f33082e) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.184

            /* renamed from: a */
            final /* synthetic */ boolean f33316a;

            public AnonymousClass184(boolean z162) {
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetLocationRedLineHidden(tkVar.f33082e, z);
                }
            }
        });
    }

    public final void i(boolean z16) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.11

            /* renamed from: a */
            final /* synthetic */ boolean f33119a;

            public AnonymousClass11(boolean z162) {
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (0 == tk.this.f33082e) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetNeedDisplay(tkVar.f33082e, z);
            }
        });
    }

    private String c(GeoPoint geoPoint) {
        return (String) a(new AnonymousClass168(geoPoint), (AnonymousClass168) null);
    }

    private void d(int i16, int i17) {
        a(new AnonymousClass110(i16, i17));
    }

    private void i(String str) {
        a(new AnonymousClass36(str));
    }

    private void j(long j16) {
        a(new AnonymousClass96(j16));
    }

    @Override // com.tencent.mapsdk.internal.ox
    public final void e() {
        ox oxVar = this.f33086i;
        if (oxVar != null) {
            oxVar.e();
        }
    }

    public final void f(int i16) {
        if (this.f33082e == 0 || this.f33087j == null) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.21

            /* renamed from: a */
            final /* synthetic */ int f33356a;

            public AnonymousClass21(int i162) {
                i = i162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeRemoveTileOverlay(tkVar.f33082e, i);
                }
            }
        });
    }

    @Override // com.tencent.mapsdk.internal.pd
    public final void g() {
        ne neVar = this.f33087j;
        if (neVar != null) {
            a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.26

                /* renamed from: a */
                final /* synthetic */ v f33369a;

                public AnonymousClass26(v vVar) {
                    vVar = vVar;
                }

                @Override // com.tencent.mapsdk.internal.ne.a
                public final void a(GL10 gl10) {
                    v vVar = vVar;
                    if (vVar == null || vVar.f33838o == null) {
                        return;
                    }
                    vVar.f33836m = vVar.f33839p.o();
                    int iQ = vVar.f33839p.q();
                    float fP = vVar.f33839p.p();
                    v.b bVar = vVar.f33825b;
                    if (iQ != bVar.f33860m) {
                        vVar.f33838o.f31949k.c(gf.f31015c);
                    } else if (fP != bVar.f33859l) {
                        vVar.f33838o.f31949k.c(gf.f31014b);
                    }
                    if (vVar.f33825b != null) {
                        float fD = v.d(fP);
                        if (fD < vVar.a()) {
                            float f16 = v.f(fD);
                            if (vVar.f33839p.r() > f16) {
                                vVar.b(f16);
                            }
                        }
                        vVar.f33825b.a(iQ, fP);
                    }
                }
            });
        }
    }

    public final void h(int i16) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.56

            /* renamed from: a */
            final /* synthetic */ int f33443a;

            public AnonymousClass56(int i162) {
                i = i162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.removeLineText(tkVar.f33082e, i);
            }
        });
    }

    @Override // com.tencent.mapsdk.internal.oz
    public final void k() {
        List<oz> list;
        ne neVar = this.f33087j;
        if (neVar == null || (list = neVar.L) == null || list.isEmpty()) {
            return;
        }
        Iterator<oz> it = neVar.L.iterator();
        while (it.hasNext()) {
            it.next().k();
        }
    }

    private void c(int i16, int i17, int i18) {
        if (0 == this.f33082e || this.f33087j == null) {
            return;
        }
        a(new AnonymousClass192(i16, i17, i18));
    }

    private void d(qv qvVar) {
        a(new AnonymousClass127(qvVar));
    }

    private String[] h(long j16) {
        return (String[]) b((CallbackRunnable<AnonymousClass92>) new AnonymousClass92(j16), (AnonymousClass92) new String[0]);
    }

    private int i(long j16) {
        return ((Integer) b((CallbackRunnable<AnonymousClass93>) new AnonymousClass93(j16), (AnonymousClass93) 0)).intValue();
    }

    @Override // com.tencent.mapsdk.internal.oz
    public final void j() {
        List<oz> list;
        ne neVar = this.f33087j;
        if (neVar == null || (list = neVar.L) == null || list.isEmpty()) {
            return;
        }
        Iterator<oz> it = neVar.L.iterator();
        while (it.hasNext()) {
            it.next().j();
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.tk$1 */
    public class AnonymousClass1 extends mb {
        public AnonymousClass1() {
        }

        @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
        public final void a(String str, byte[] bArr) {
            synchronized (tk.this.f33090m) {
                if (tk.this.f33082e != 0 && !TextUtils.isEmpty(str)) {
                    tk.this.a(str, bArr);
                }
            }
        }

        @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
        public final void a(String str, lx lxVar) {
            if (lxVar != lx.CANCEL && lxVar != lx.ERROR) {
                LogUtil.c(la.a.f31700c, "download url: " + str + ", status: " + lxVar.name());
                return;
            }
            LogUtil.e(la.a.f31700c, "download url: " + str + ", status: " + lxVar.name());
        }
    }

    private void e(int i16, int i17) {
        a(new AnonymousClass28(i16, i17));
    }

    private void f(int i16, int i17) {
        a(new AnonymousClass29(i16, i17));
    }

    public final void d(boolean z16) {
        if (this.f33082e == 0 || this.f33087j == null) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.158

            /* renamed from: a */
            final /* synthetic */ boolean f33246a;

            public AnonymousClass158(boolean z162) {
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeIndoorBuildingEnabled(tkVar.f33082e, z);
                }
            }
        });
    }

    private int e(long j16) {
        return ((Integer) b((CallbackRunnable<AnonymousClass88>) new AnonymousClass88(j16), (AnonymousClass88) 0)).intValue();
    }

    private float[] f(long j16) {
        return (float[]) b((CallbackRunnable<AnonymousClass89>) new AnonymousClass89(j16), (AnonymousClass89) new float[0]);
    }

    private String[] g(long j16) {
        return (String[]) b((CallbackRunnable<AnonymousClass91>) new AnonymousClass91(j16), (AnonymousClass91) new String[0]);
    }

    public final void c(float f16, float f17) {
        ne neVar;
        if (0 == this.f33082e || (neVar = this.f33087j) == null) {
            return;
        }
        neVar.a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.4

            /* renamed from: a */
            final /* synthetic */ float f33407a;

            /* renamed from: b */
            final /* synthetic */ float f33408b;

            public AnonymousClass4(float f162, float f172) {
                f = f162;
                f = f172;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeZoomIn(tkVar.f33082e, f, f);
                }
            }
        });
    }

    private void d(GeoPoint geoPoint) {
        this.f33087j.a(new AnonymousClass188(geoPoint));
    }

    public final void c(int i16) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.12

            /* renamed from: a */
            final /* synthetic */ int f33143a;

            public AnonymousClass12(int i162) {
                i = i162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (0 == tk.this.f33082e) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetMaxScaleLevel(tkVar.f33082e, i);
            }
        });
    }

    public final void d(int i16) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.14

            /* renamed from: a */
            final /* synthetic */ int f33196a;

            public AnonymousClass14(int i162) {
                i = i162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (0 == tk.this.f33082e) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetMinScaleLevel(tkVar.f33082e, i);
            }
        });
    }

    private void c(float f16) {
        a(new AnonymousClass15(f16));
    }

    private void d(long j16) {
        a(new AnonymousClass87(j16));
    }

    private <T> T e(CallbackRunnable<T> callbackRunnable, T t16) {
        if (callbackRunnable != null && this.f33087j != null && this.f33082e != 0) {
            this.f33087j.a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.105

                /* renamed from: a */
                final /* synthetic */ CallbackRunnable f33105a;

                public AnonymousClass105(CallbackRunnable callbackRunnable2) {
                    callbackRunnable = callbackRunnable2;
                }

                @Override // com.tencent.mapsdk.internal.ne.a
                public final void a(GL10 gl10) {
                    callbackRunnable.run();
                }
            });
        }
        return t16;
    }

    private void d(float f16, float f17) {
        this.f33081d.scheduleClickOnNextRender(this.f33082e, f16, f17);
    }

    public final void c(long j16) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.70

            /* renamed from: a */
            final /* synthetic */ long f33484a;

            public AnonymousClass70(long j162) {
                j = j162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeRemoveGLVisualizationOverlay(tkVar.f33082e, j);
            }
        });
    }

    private <T> T c(CallbackRunnable<T> callbackRunnable, T t16) {
        if (this.f33087j != null && this.f33082e != 0) {
            try {
                if (this.f33087j != null && this.f33082e != 0) {
                    if (Thread.currentThread().getName().contains(ua.f33725a)) {
                        return (T) b((CallbackRunnable<CallbackRunnable<T>>) callbackRunnable, (CallbackRunnable<T>) t16);
                    }
                    return (T) e((CallbackRunnable<CallbackRunnable<T>>) callbackRunnable, (CallbackRunnable<T>) t16);
                }
                return t16;
            } catch (Exception e16) {
                LogUtil.c(kx.f31644g, "safeCallEngine", e16);
            }
        }
        return t16;
    }

    private <T> T d(CallbackRunnable<T> callbackRunnable, T t16) {
        if (callbackRunnable == null || this.f33087j == null || this.f33082e == 0) {
            return t16;
        }
        if (Thread.currentThread().getName().contains(ua.f33725a)) {
            return (T) b((CallbackRunnable<CallbackRunnable<T>>) callbackRunnable, (CallbackRunnable<T>) t16);
        }
        return (T) e((CallbackRunnable<CallbackRunnable<T>>) callbackRunnable, (CallbackRunnable<T>) t16);
    }

    private int a(byte[] bArr, int i16) {
        return ((Integer) a((CallbackRunnable<AnonymousClass183>) new AnonymousClass183(bArr, i16), (AnonymousClass183) (-1))).intValue();
    }

    private void a(int i16, int i17, int i18, int i19, int i26) {
        b(new AnonymousClass13(i16, i17, i18, i19, i26));
    }

    private void b(pi piVar) {
        if (0 == this.f33082e) {
            return;
        }
        a(new AnonymousClass148(piVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int c(com.tencent.mapsdk.internal.qv r14) {
        /*
            r13 = this;
            com.tencent.mapsdk.internal.fy r0 = r14.f32504b
            int r1 = r0.C
            r2 = 3
            r3 = 1
            r4 = 0
            if (r1 != r2) goto Lc
            r9 = r3
            r1 = r4
            goto Ld
        Lc:
            r9 = r4
        Ld:
            int[] r2 = r14.f32506p
            r2 = r2[r4]
            r5 = 33
            if (r2 != r5) goto L18
            r1 = 2
            r8 = r1
            goto L1f
        L18:
            r5 = 20
            r8 = r1
            if (r2 != r5) goto L1f
            r10 = r3
            goto L20
        L1f:
            r10 = r4
        L20:
            int[] r1 = new int[r4]
            java.util.List<java.lang.Integer> r0 = r0.L
            if (r0 == 0) goto L4c
            int r0 = r0.size()
            int[] r0 = new int[r0]
            r1 = r4
        L2d:
            com.tencent.mapsdk.internal.fy r2 = r14.f32504b
            java.util.List<java.lang.Integer> r2 = r2.L
            int r2 = r2.size()
            if (r1 >= r2) goto L4a
            com.tencent.mapsdk.internal.fy r2 = r14.f32504b
            java.util.List<java.lang.Integer> r2 = r2.L
            java.lang.Object r2 = r2.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0[r1] = r2
            int r1 = r1 + 1
            goto L2d
        L4a:
            r12 = r0
            goto L4d
        L4c:
            r12 = r1
        L4d:
            int[] r0 = new int[r4]
            com.tencent.mapsdk.internal.fy r1 = r14.f32504b
            int[] r1 = r1.f30958t
            if (r1 == 0) goto L66
            int r0 = r1.length
            int[] r0 = new int[r0]
        L58:
            com.tencent.mapsdk.internal.fy r1 = r14.f32504b
            int[] r1 = r1.f30958t
            int r2 = r1.length
            if (r4 >= r2) goto L66
            r1 = r1[r4]
            r0[r4] = r1
            int r4 = r4 + 1
            goto L58
        L66:
            r11 = r0
            com.tencent.mapsdk.internal.tk$126 r0 = new com.tencent.mapsdk.internal.tk$126
            r5 = r0
            r6 = r13
            r7 = r14
            r5.<init>(r7, r8, r9, r10, r11, r12)
            r14 = -1
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r14 = r13.c(r0, r14)
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r14 = r14.intValue()
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.tk.c(com.tencent.mapsdk.internal.qv):int");
    }

    private int a(PolygonInfo polygonInfo) {
        return ((Integer) a((CallbackRunnable<AnonymousClass57>) new AnonymousClass57(polygonInfo), (AnonymousClass57) 0)).intValue();
    }

    public final void b(boolean z16) {
        if (0 == this.f33082e) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.152

            /* renamed from: a */
            final /* synthetic */ boolean f33230a;

            public AnonymousClass152(boolean z162) {
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetCompassVisible(tkVar.f33082e, z);
                }
            }
        });
    }

    private int a(CircleInfo circleInfo) {
        return ((Integer) a((CallbackRunnable<AnonymousClass68>) new AnonymousClass68(circleInfo), (AnonymousClass68) (-1))).intValue();
    }

    private qr b(GeoPoint geoPoint) {
        if (geoPoint == null) {
            geoPoint = new GeoPoint();
        }
        return (qr) a(new AnonymousClass165(geoPoint), (AnonymousClass165) null);
    }

    public final void b(int i16) {
        if (0 == this.f33082e) {
            return;
        }
        b(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.176

            /* renamed from: a */
            final /* synthetic */ int f33290a;

            public AnonymousClass176(int i162) {
                i = i162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (0 == tk.this.f33082e) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLocationMarkerZIndex(tkVar.f33082e, i);
            }
        });
    }

    private void a(int i16, CircleInfo circleInfo) {
        if (this.f33082e == 0 || circleInfo == null) {
            return;
        }
        a(new AnonymousClass79(i16, circleInfo));
    }

    public final void b(String str) {
        if (0 == this.f33082e) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.180

            /* renamed from: a */
            final /* synthetic */ String f33301a;

            public AnonymousClass180(String str2) {
                str = str2;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetLocationCompassMarkerImage(tkVar.f33082e, str);
                }
            }
        });
    }

    private void a(int i16, int i17, boolean z16, int[] iArr) {
        a(new AnonymousClass107(i16, i17, z16, iArr));
    }

    private void a(int i16, int i17, int[] iArr) {
        a(new AnonymousClass108(i16, i17, iArr));
    }

    public final void b(float f16, float f17) {
        ne neVar;
        if (0 == this.f33082e || (neVar = this.f33087j) == null) {
            return;
        }
        neVar.a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.186

            /* renamed from: a */
            final /* synthetic */ float f33322a;

            /* renamed from: b */
            final /* synthetic */ float f33323b;

            /* renamed from: c */
            final /* synthetic */ boolean f33324c = false;

            public AnonymousClass186(float f162, float f172) {
                f = f162;
                f = f172;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeMoveBy(tkVar.f33082e, f, f, this.f33324c);
                }
            }
        });
    }

    private int a(MaskLayer maskLayer) {
        return ((Integer) a((CallbackRunnable<AnonymousClass109>) new AnonymousClass109(maskLayer), (AnonymousClass109) 0)).intValue();
    }

    private void b(double d16) {
        a(new AnonymousClass193(d16));
    }

    public final void b(float f16) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.16

            /* renamed from: a */
            final /* synthetic */ float f33250a;

            public AnonymousClass16(float f162) {
                f = f162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (0 == tk.this.f33082e) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetSkew(tkVar.f33082e, f, false);
            }
        });
    }

    private GeoPoint a(byte[] bArr, float f16, float f17) {
        return (GeoPoint) b((CallbackRunnable<AnonymousClass112>) new AnonymousClass112(bArr, f16, f17), (AnonymousClass112) new GeoPoint());
    }

    public final void b(int i16, int i17) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.18

            /* renamed from: a */
            final /* synthetic */ int f33298a;

            /* renamed from: b */
            final /* synthetic */ int f33299b;

            public AnonymousClass18(int i162, int i172) {
                i = i162;
                i = i172;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetTileOverlayPriority(tkVar.f33082e, i, i);
            }
        });
    }

    public final PointF a(double d16, double d17) {
        return (PointF) b((CallbackRunnable<AnonymousClass113>) new CallbackRunnable<PointF>() { // from class: com.tencent.mapsdk.internal.tk.113

            /* renamed from: a */
            final /* synthetic */ byte[] f33130a = null;

            /* renamed from: b */
            final /* synthetic */ double f33131b;

            /* renamed from: c */
            final /* synthetic */ double f33132c;

            public AnonymousClass113(double d162, double d172) {
                d = d162;
                d = d172;
            }

            private PointF a() {
                if (tk.this.f33082e == 0) {
                    return new PointF();
                }
                float[] fArr = new float[2];
                tk tkVar = tk.this;
                tkVar.f33081d.nativeToScreenLocation(tkVar.f33082e, this.f33130a, d, d, fArr);
                return new PointF(fArr[0], fArr[1]);
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ PointF run() {
                if (tk.this.f33082e == 0) {
                    return new PointF();
                }
                float[] fArr = new float[2];
                tk tkVar = tk.this;
                tkVar.f33081d.nativeToScreenLocation(tkVar.f33082e, this.f33130a, d, d, fArr);
                return new PointF(fArr[0], fArr[1]);
            }
        }, (AnonymousClass113) new PointF());
    }

    public final void b(int i16, int i17, int i18) {
        if (this.f33082e == 0 || this.f33087j == null) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.20

            /* renamed from: a */
            final /* synthetic */ int f33352a;

            /* renamed from: b */
            final /* synthetic */ int f33353b;

            /* renamed from: c */
            final /* synthetic */ int f33354c;

            public AnonymousClass20(int i162, int i172, int i182) {
                i = i162;
                i = i172;
                i = i182;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetTileOverlayVisibleLevelRange(tkVar.f33082e, i, i, i);
                }
            }
        });
    }

    public final void a(boolean z16) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.119

            /* renamed from: a */
            final /* synthetic */ boolean f33141a;

            public AnonymousClass119(boolean z162) {
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetSatelliteEnabled(tkVar.f33082e, z);
            }
        });
    }

    private void b(int i16, int i17, int i18, int i19) {
        a(new AnonymousClass27(i17, i16, i18, i19));
    }

    public final String a(GeoPoint geoPoint) {
        return (String) a((CallbackRunnable<AnonymousClass122>) new CallbackRunnable<String>() { // from class: com.tencent.mapsdk.internal.tk.122

            /* renamed from: a */
            final /* synthetic */ GeoPoint f33147a;

            public AnonymousClass122(GeoPoint geoPoint2) {
                geoPoint = geoPoint2;
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            /* renamed from: a */
            public String run() {
                if (tk.this.f33082e == 0) {
                    return "";
                }
                tk tkVar = tk.this;
                byte[] bArrNativeGetCityName = tkVar.f33081d.nativeGetCityName(tkVar.f33082e, geoPoint);
                if (bArrNativeGetCityName != null) {
                    try {
                        return new String(bArrNativeGetCityName, "GBK").trim();
                    } catch (UnsupportedEncodingException unused) {
                    }
                }
                return "";
            }
        }, (AnonymousClass122) "");
    }

    private int a(qv qvVar) {
        return ((Integer) a((CallbackRunnable<AnonymousClass124>) new AnonymousClass124(qvVar), (AnonymousClass124) (-1))).intValue();
    }

    @Override // com.tencent.mapsdk.internal.bq
    public final String b() {
        return (String) a((CallbackRunnable<AnonymousClass59>) new CallbackRunnable<String>() { // from class: com.tencent.mapsdk.internal.tk.59
            public AnonymousClass59() {
            }

            private String a() {
                if (tk.this.f33082e == 0) {
                    return "";
                }
                tk tkVar = tk.this;
                return tkVar.f33081d.nativeGetEngineLogInfo(tkVar.f33082e);
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ String run() {
                if (tk.this.f33082e == 0) {
                    return "";
                }
                tk tkVar = tk.this;
                return tkVar.f33081d.nativeGetEngineLogInfo(tkVar.f33082e);
            }
        }, (AnonymousClass59) "");
    }

    public final void b(long j16) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.64

            /* renamed from: a */
            final /* synthetic */ long f33466a;

            public AnonymousClass64(long j162) {
                j = j162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk.this.f33081d.nativeRemoveEngineOverlay(j);
            }
        });
    }

    private void b(List<IndoorCellInfo> list) {
        a(new AnonymousClass100(list));
    }

    private void a(int i16, boolean z16) {
        a(new AnonymousClass129(i16, z16));
    }

    public final void b(ne.a aVar) {
        if (this.f33087j == null || this.f33082e == 0) {
            return;
        }
        a(new CallbackRunnable<Object>() { // from class: com.tencent.mapsdk.internal.tk.104

            /* renamed from: a */
            final /* synthetic */ ne.a f33103a;

            public AnonymousClass104(ne.a aVar2) {
                aVar = aVar2;
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final Object run() {
                aVar.a(null);
                return null;
            }
        }, (AnonymousClass104) null);
    }

    private boolean a(int i16, float f16, float f17) {
        if (i16 == -1) {
            return false;
        }
        return ((Boolean) a((CallbackRunnable<AnonymousClass130>) new CallbackRunnable<Boolean>() { // from class: com.tencent.mapsdk.internal.tk.130

            /* renamed from: a */
            final /* synthetic */ int f33174a;

            /* renamed from: b */
            final /* synthetic */ float f33175b;

            /* renamed from: c */
            final /* synthetic */ float f33176c;

            public AnonymousClass130(int i162, float f162, float f172) {
                i = i162;
                f = f162;
                f = f172;
            }

            private Boolean a() {
                return Boolean.valueOf(tk.this.f33081d.nativeOnTapLine(i, f, f));
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ Boolean run() {
                return Boolean.valueOf(tk.this.f33081d.nativeOnTapLine(i, f, f));
            }
        }, (AnonymousClass130) Boolean.FALSE)).booleanValue();
    }

    public final TappedElement a(float f16, float f17) {
        return (TappedElement) a(new CallbackRunnable<TappedElement>() { // from class: com.tencent.mapsdk.internal.tk.138

            /* renamed from: a */
            final /* synthetic */ float f33192a;

            /* renamed from: b */
            final /* synthetic */ float f33193b;

            public AnonymousClass138(float f162, float f172) {
                f = f162;
                f = f172;
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            /* renamed from: a */
            public TappedElement run() {
                if (tk.this.f33082e == 0) {
                    return null;
                }
                tk tkVar = tk.this;
                byte[] bArrNativeOnTap = tkVar.f33081d.nativeOnTap(tkVar.f33082e, f, f);
                if (bArrNativeOnTap == null) {
                    return null;
                }
                try {
                    return TappedElement.fromBytes(bArrNativeOnTap);
                } catch (Exception unused) {
                    return null;
                }
            }
        }, (AnonymousClass138) null);
    }

    public final <T> T b(CallbackRunnable<T> callbackRunnable, T t16) {
        return (callbackRunnable == null || this.f33087j == null || this.f33082e == 0) ? t16 : callbackRunnable.run();
    }

    public final void a(List<LatLngBounds> list) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.142

            /* renamed from: a */
            final /* synthetic */ List f33201a;

            public AnonymousClass142(List list2) {
                list = list2;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (0 != tk.this.f33082e) {
                    if (list == null) {
                        tk tkVar = tk.this;
                        tkVar.f33081d.nativeSetBuildingBlackList(tkVar.f33082e, null);
                    } else {
                        tk tkVar2 = tk.this;
                        tkVar2.f33081d.nativeSetBuildingBlackList(tkVar2.f33082e, (LatLngBounds[]) list.toArray(new LatLngBounds[0]));
                    }
                }
            }
        });
    }

    public final void a(GeoPoint geoPoint, float f16, float f17, boolean z16) {
        if (0 == this.f33082e || this.f33087j == null) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.143

            /* renamed from: a */
            final /* synthetic */ GeoPoint f33203a;

            /* renamed from: b */
            final /* synthetic */ float f33204b;

            /* renamed from: c */
            final /* synthetic */ float f33205c;

            /* renamed from: d */
            final /* synthetic */ boolean f33206d;

            public AnonymousClass143(GeoPoint geoPoint2, float f162, float f172, boolean z162) {
                geoPoint = geoPoint2;
                f = f162;
                f = f172;
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetLocationInfo(tkVar.f33082e, geoPoint.getLatitudeE6() / 1000000.0d, geoPoint.getLongitudeE6() / 1000000.0d, f, f, z);
                }
            }
        });
    }

    private void a(boolean z16, boolean z17, boolean z18, boolean z19) {
        if (0 == this.f33082e || this.f33087j == null) {
            return;
        }
        a(new AnonymousClass144(z16, z17, z18, z19));
    }

    public final void a(float f16) {
        if (0 == this.f33082e || this.f33087j == null) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.145

            /* renamed from: a */
            final /* synthetic */ float f33213a;

            public AnonymousClass145(float f162) {
                f = f162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetLocationHeading(tkVar.f33082e, f);
                }
            }
        });
    }

    @Override // com.tencent.mapsdk.internal.os
    public final void a(String str, lt ltVar) {
        DataSource dataSource = DataSource.get(ltVar.f31813b);
        LogUtil.b(kx.B, "onCancelDownload DataSource:" + dataSource + " uri:" + str);
        if (dataSource == DataSource.TILE_OVERLAY) {
            MapTileID mapTileID = (MapTileID) ltVar.f31815d;
            int tileTag = mapTileID.getTileTag();
            LogUtil.b(kx.f31640c, "onCancelDownload tileOverlayId:".concat(String.valueOf(tileTag)));
            qz qzVarA = this.f33087j.K.a(tileTag);
            if (qzVarA != null) {
                LogUtil.c(kx.f31640c, "onCancelDownload found TileOverlay");
                qzVarA.d().a(str);
                lb.e(kx.f31640c, "cancel-count", E());
                lb.e(kx.f31640c, "C/" + mapTileID.getX() + "-" + mapTileID.getY() + "-" + mapTileID.getZ(), E());
                return;
            }
        }
        this.f33084g.a(str);
        lb.e(kx.f31639b, "cancel-count", E());
    }

    private int a(pi piVar) {
        return ((Integer) a((CallbackRunnable<AnonymousClass147>) new AnonymousClass147(piVar), (AnonymousClass147) 0)).intValue();
    }

    public final void a(int[] iArr, int i16) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.149

            /* renamed from: a */
            final /* synthetic */ int[] f33220a;

            /* renamed from: b */
            final /* synthetic */ int f33221b;

            public AnonymousClass149(int[] iArr2, int i162) {
                iArr = iArr2;
                i = i162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (0 == tk.this.f33082e) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeDeleteIcons(tkVar.f33082e, iArr, i);
            }
        });
    }

    private void a(int[] iArr, int i16, boolean z16) {
        a(new AnonymousClass151(iArr, i16, z16));
    }

    public final void a(int i16, int i17) {
        if (0 == this.f33082e) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.153

            /* renamed from: a */
            final /* synthetic */ int f33232a;

            /* renamed from: b */
            final /* synthetic */ int f33233b;

            public AnonymousClass153(int i162, int i172) {
                i = i162;
                i = i172;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetCompassPosition(tkVar.f33082e, i, i);
                }
            }
        });
    }

    public final double a(Rect rect, Rect rect2) {
        return ((Double) a((CallbackRunnable<AnonymousClass155>) new CallbackRunnable<Double>() { // from class: com.tencent.mapsdk.internal.tk.155

            /* renamed from: a */
            final /* synthetic */ Rect f33237a;

            /* renamed from: b */
            final /* synthetic */ Rect f33238b;

            public AnonymousClass155(Rect rect3, Rect rect22) {
                rect = rect3;
                rect = rect22;
            }

            private Double a() {
                if (0 == tk.this.f33082e) {
                    return Double.valueOf(1.0d);
                }
                tk tkVar = tk.this;
                return Double.valueOf(tkVar.f33081d.nativeGetTargetScale(tkVar.f33082e, rect, rect));
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ Double run() {
                if (0 == tk.this.f33082e) {
                    return Double.valueOf(1.0d);
                }
                tk tkVar = tk.this;
                return Double.valueOf(tkVar.f33081d.nativeGetTargetScale(tkVar.f33082e, rect, rect));
            }
        }, (AnonymousClass155) Double.valueOf(1.0d))).doubleValue();
    }

    public final void a(Rect rect, Rect rect2, boolean z16) {
        if (0 == this.f33082e || this.f33087j == null) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.156

            /* renamed from: a */
            final /* synthetic */ Rect f33240a;

            /* renamed from: b */
            final /* synthetic */ Rect f33241b;

            /* renamed from: c */
            final /* synthetic */ boolean f33242c;

            public AnonymousClass156(Rect rect3, Rect rect22, boolean z162) {
                rect = rect3;
                rect = rect22;
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeZoomToSpan(tkVar.f33082e, rect, rect, z);
                }
            }
        });
    }

    private void a(float f16, float f17, float f18, float f19) {
        if (0 == this.f33082e) {
            return;
        }
        a(new AnonymousClass170(f16, f17, f18, f19));
    }

    private void a(String[] strArr) {
        if (this.f33082e == 0) {
            return;
        }
        a(new AnonymousClass173(strArr));
    }

    public final int a(String str, float f16, float f17) {
        if (0 == this.f33082e) {
            return 0;
        }
        return ((Integer) a((CallbackRunnable<AnonymousClass174>) new CallbackRunnable<Integer>() { // from class: com.tencent.mapsdk.internal.tk.174

            /* renamed from: a */
            final /* synthetic */ String f33284a;

            /* renamed from: b */
            final /* synthetic */ float f33285b;

            /* renamed from: c */
            final /* synthetic */ float f33286c;

            public AnonymousClass174(String str2, float f162, float f172) {
                str = str2;
                f = f162;
                f = f172;
            }

            private Integer a() {
                if (0 == tk.this.f33082e) {
                    return 0;
                }
                tk tkVar = tk.this;
                return Integer.valueOf(tkVar.f33081d.nativeSetLocationMarkerImage(tkVar.f33082e, str, f, f));
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ Integer run() {
                if (0 == tk.this.f33082e) {
                    return 0;
                }
                tk tkVar = tk.this;
                return Integer.valueOf(tkVar.f33081d.nativeSetLocationMarkerImage(tkVar.f33082e, str, f, f));
            }
        }, (AnonymousClass174) 0)).intValue();
    }

    public final void a(int i16) {
        if (0 == this.f33082e) {
            return;
        }
        b(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.175

            /* renamed from: a */
            final /* synthetic */ int f33288a;

            public AnonymousClass175(int i162) {
                i = i162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (0 == tk.this.f33082e) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetLocationMarkerLevel(tkVar.f33082e, i);
            }
        });
    }

    public final void a(String str, String str2, String str3, String str4, String str5) {
        if (0 == this.f33082e) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.181

            /* renamed from: a */
            final /* synthetic */ String f33303a;

            /* renamed from: b */
            final /* synthetic */ String f33304b;

            /* renamed from: c */
            final /* synthetic */ String f33305c;

            /* renamed from: d */
            final /* synthetic */ String f33306d;

            /* renamed from: e */
            final /* synthetic */ String f33307e;

            public AnonymousClass181(String str6, String str22, String str32, String str42, String str52) {
                str = str6;
                str = str22;
                str = str32;
                str = str42;
                str = str52;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetLocationCompassGroupImages(tkVar.f33082e, str, str, str, str, str);
                }
            }
        });
    }

    public final void a(float f16, int i16, LatLng latLng) {
        if (0 == this.f33082e) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.185

            /* renamed from: a */
            final /* synthetic */ float f33318a;

            /* renamed from: b */
            final /* synthetic */ int f33319b;

            /* renamed from: c */
            final /* synthetic */ LatLng f33320c;

            public AnonymousClass185(float f162, int i162, LatLng latLng2) {
                f = f162;
                i = i162;
                latLng = latLng2;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetLocationRedLineInfo(tkVar.f33082e, f, i, latLng);
                }
            }
        });
    }

    public final void a(GeoPoint geoPoint, boolean z16) {
        ne neVar;
        if (0 == this.f33082e || (neVar = this.f33087j) == null) {
            return;
        }
        neVar.a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.187

            /* renamed from: a */
            final /* synthetic */ GeoPoint f33326a;

            /* renamed from: b */
            final /* synthetic */ boolean f33327b;

            public AnonymousClass187(GeoPoint geoPoint2, boolean z162) {
                geoPoint = geoPoint2;
                z = z162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetCenter(tkVar.f33082e, geoPoint, z);
                }
            }
        });
    }

    public final void a(GeoPoint geoPoint, int i16) {
        ne neVar;
        if (0 == this.f33082e || (neVar = this.f33087j) == null) {
            return;
        }
        neVar.a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.189

            /* renamed from: a */
            final /* synthetic */ GeoPoint f33331a;

            /* renamed from: b */
            final /* synthetic */ int f33332b;

            /* renamed from: c */
            final /* synthetic */ boolean f33333c = true;

            public AnonymousClass189(GeoPoint geoPoint2, int i162) {
                geoPoint = geoPoint2;
                i = i162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetCenterMapPointAndScaleLevel(tkVar.f33082e, geoPoint, i, this.f33333c);
                }
            }
        });
    }

    private void a(double d16) {
        ne neVar;
        if (0 == this.f33082e || (neVar = this.f33087j) == null) {
            return;
        }
        neVar.a(new AnonymousClass191(d16));
    }

    private void a(GeoPoint geoPoint, RectF rectF, int i16, int i17, boolean z16) {
        ne neVar;
        if (0 == this.f33082e || (neVar = this.f33087j) == null) {
            return;
        }
        neVar.a(new AnonymousClass6(rectF, geoPoint, i16, i17, z16));
    }

    public final void a(float f16, float f17, boolean z16) {
        if (0 == this.f33082e || this.f33087j == null) {
            return;
        }
        e((CallbackRunnable<AnonymousClass7>) new CallbackRunnable<Boolean>() { // from class: com.tencent.mapsdk.internal.tk.7

            /* renamed from: a */
            final /* synthetic */ boolean f33480a;

            /* renamed from: b */
            final /* synthetic */ float f33481b;

            /* renamed from: c */
            final /* synthetic */ float f33482c;

            public AnonymousClass7(boolean z162, float f162, float f172) {
                z = z162;
                f = f162;
                f = f172;
            }

            private Boolean a() {
                if (tk.this.f33082e == 0) {
                    return Boolean.FALSE;
                }
                if (z) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetScreenCenterOffset(tkVar.f33082e, f, f, true);
                } else {
                    tk tkVar2 = tk.this;
                    ey eyVar = tkVar2.f33087j.f31954p;
                    fu fuVarA = eyVar.a(tkVar2.o());
                    tk tkVar3 = tk.this;
                    tkVar3.f33081d.nativeSetScreenCenterOffset(tkVar3.f33082e, f, f, false);
                    fu fuVarA2 = eyVar.a(tk.this.o());
                    double d16 = fuVarA2.f30905a;
                    double d17 = d16 - fuVarA.f30905a;
                    double d18 = fuVarA2.f30906b;
                    GeoPoint geoPointA = eyVar.a(new fu(d16 + d17, d18 + (d18 - fuVarA.f30906b)));
                    tk tkVar4 = tk.this;
                    tkVar4.f33081d.nativeSetCenter(tkVar4.f33082e, geoPointA, false);
                }
                return Boolean.TRUE;
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ Boolean run() {
                if (tk.this.f33082e == 0) {
                    return Boolean.FALSE;
                }
                if (z) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetScreenCenterOffset(tkVar.f33082e, f, f, true);
                } else {
                    tk tkVar2 = tk.this;
                    ey eyVar = tkVar2.f33087j.f31954p;
                    fu fuVarA = eyVar.a(tkVar2.o());
                    tk tkVar3 = tk.this;
                    tkVar3.f33081d.nativeSetScreenCenterOffset(tkVar3.f33082e, f, f, false);
                    fu fuVarA2 = eyVar.a(tk.this.o());
                    double d16 = fuVarA2.f30905a;
                    double d17 = d16 - fuVarA.f30905a;
                    double d18 = fuVarA2.f30906b;
                    GeoPoint geoPointA = eyVar.a(new fu(d16 + d17, d18 + (d18 - fuVarA.f30906b)));
                    tk tkVar4 = tk.this;
                    tkVar4.f33081d.nativeSetCenter(tkVar4.f33082e, geoPointA, false);
                }
                return Boolean.TRUE;
            }
        }, (AnonymousClass7) Boolean.FALSE);
    }

    public final void a(int i16, int i17, int i18, int i19) {
        if (0 == this.f33082e || this.f33087j == null) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.8

            /* renamed from: a */
            final /* synthetic */ int f33508a;

            /* renamed from: b */
            final /* synthetic */ int f33509b;

            /* renamed from: c */
            final /* synthetic */ int f33510c;

            /* renamed from: d */
            final /* synthetic */ int f33511d;

            public AnonymousClass8(int i162, int i172, int i182, int i192) {
                i = i162;
                i = i172;
                i = i182;
                i = i192;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetViewport(tkVar.f33082e, i, i, i, i);
                }
            }
        });
    }

    private int a(TileOverlayCallback tileOverlayCallback, boolean z16, boolean z17, int i16) {
        return ((Integer) a((CallbackRunnable<AnonymousClass17>) new AnonymousClass17(tileOverlayCallback, z16, z17, i16), (AnonymousClass17) (-1))).intValue();
    }

    public final void a(int i16, int i17, int i18) {
        if (this.f33082e == 0 || this.f33087j == null) {
            return;
        }
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.19

            /* renamed from: a */
            final /* synthetic */ int f33335a;

            /* renamed from: b */
            final /* synthetic */ int f33336b;

            /* renamed from: c */
            final /* synthetic */ int f33337c;

            public AnonymousClass19(int i162, int i172, int i182) {
                i = i162;
                i = i172;
                i = i182;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e != 0) {
                    tk tkVar = tk.this;
                    tkVar.f33081d.nativeSetTileOverlayDataLevelRange(tkVar.f33082e, i, i, i);
                }
            }
        });
    }

    private void a(oy oyVar) {
        this.f33081d.setMapCallbackGetGLContext(oyVar);
    }

    public final void a(int i16, float f16) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.30

            /* renamed from: a */
            final /* synthetic */ int f33385a;

            /* renamed from: b */
            final /* synthetic */ float f33386b;

            public AnonymousClass30(int i162, float f162) {
                i = i162;
                f = f162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetPriority(tkVar.f33082e, i, f);
            }
        });
    }

    public final void a(List<MapRouteSection> list, List<GeoPoint> list2) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.31

            /* renamed from: a */
            final /* synthetic */ List f33388a;

            /* renamed from: b */
            final /* synthetic */ List f33389b;

            public AnonymousClass31(List list3, List list22) {
                list = list3;
                list = list22;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                List list3;
                List list22;
                if (0 == tk.this.f33082e || (list3 = list) == null || list3.isEmpty() || (list22 = list) == null || list22.isEmpty()) {
                    return;
                }
                int size = list.size();
                byte[][] bArr = new byte[size][];
                for (int i16 = 0; i16 < size; i16++) {
                    MapRouteSection mapRouteSection = (MapRouteSection) list.get(i16);
                    if (mapRouteSection != null) {
                        bArr[i16] = mapRouteSection.toBytes();
                    }
                }
                int size2 = list.size();
                tk tkVar = tk.this;
                tkVar.f33081d.nativeAddRouteNameSegments(tkVar.f33082e, bArr, size, (GeoPoint[]) list.toArray(new GeoPoint[size2]), size2);
            }
        });
    }

    private AnnocationTextResult a(AnnocationText annocationText) {
        return (AnnocationTextResult) a(new AnonymousClass33(annocationText), (AnonymousClass33) null);
    }

    private List<Integer> a(Rect rect, int i16) {
        return (List) a(new AnonymousClass34(rect, i16), (AnonymousClass34) null);
    }

    private void a(String str, String str2, String str3) {
        a(new AnonymousClass37(str, str2, str3));
    }

    public final void a(String str, String str2) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.49

            /* renamed from: a */
            final /* synthetic */ String f33426a;

            /* renamed from: b */
            final /* synthetic */ String f33427b;

            public AnonymousClass49(String str3, String str22) {
                str = str3;
                str = str22;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.nativeSetBuildingToSpecificFloor(tkVar.f33082e, str, str);
                ox oxVar = tk.this.f33086i;
                if (oxVar != null) {
                    oxVar.e();
                }
            }
        });
    }

    public final void a(double[] dArr, double[] dArr2, int i16) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.54

            /* renamed from: a */
            final /* synthetic */ double[] f33436a;

            /* renamed from: b */
            final /* synthetic */ double[] f33437b;

            /* renamed from: c */
            final /* synthetic */ int f33438c;

            public AnonymousClass54(double[] dArr3, double[] dArr22, int i162) {
                dArr = dArr3;
                dArr = dArr22;
                i = i162;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.setRestrictBounds(tkVar.f33082e, dArr, dArr, i);
            }
        });
    }

    private int a(GeoPoint[] geoPointArr, PolylineOptions.Text text) {
        return ((Integer) a((CallbackRunnable<AnonymousClass55>) new AnonymousClass55(geoPointArr, text), (AnonymousClass55) (-1))).intValue();
    }

    private void a(int i16, PolylineOptions.Text text) {
        a(new AnonymousClass58(i16, text));
    }

    public final long a(MarkerInfo markerInfo) {
        return ((Long) a((CallbackRunnable<AnonymousClass60>) new CallbackRunnable<Long>() { // from class: com.tencent.mapsdk.internal.tk.60

            /* renamed from: a */
            final /* synthetic */ MarkerInfo f33457a;

            public AnonymousClass60(MarkerInfo markerInfo2) {
                markerInfo = markerInfo2;
            }

            private Long a() {
                if (tk.this.f33082e == 0) {
                    return 0L;
                }
                tk tkVar = tk.this;
                return Long.valueOf(tkVar.f33081d.nativeAddMarker2(tkVar.f33082e, markerInfo));
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ Long run() {
                if (tk.this.f33082e == 0) {
                    return 0L;
                }
                tk tkVar = tk.this;
                return Long.valueOf(tkVar.f33081d.nativeAddMarker2(tkVar.f33082e, markerInfo));
            }
        }, (AnonymousClass60) 0L)).longValue();
    }

    public final int a(long j16) {
        return ((Integer) a((CallbackRunnable<AnonymousClass61>) new CallbackRunnable<Integer>() { // from class: com.tencent.mapsdk.internal.tk.61

            /* renamed from: a */
            final /* synthetic */ long f33459a;

            public AnonymousClass61(long j162) {
                j = j162;
            }

            private Integer a() {
                if (tk.this.f33082e == 0) {
                    return 0;
                }
                return Integer.valueOf(tk.this.f33081d.nativeGetEngineId(j));
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final /* synthetic */ Integer run() {
                if (tk.this.f33082e == 0) {
                    return 0;
                }
                return Integer.valueOf(tk.this.f33081d.nativeGetEngineId(j));
            }
        }, (AnonymousClass61) 0)).intValue();
    }

    public final void a(long j16, MarkerInfo markerInfo) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.62

            /* renamed from: a */
            final /* synthetic */ long f33461a;

            /* renamed from: b */
            final /* synthetic */ MarkerInfo f33462b;

            public AnonymousClass62(long j162, MarkerInfo markerInfo2) {
                j = j162;
                markerInfo = markerInfo2;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk.this.f33081d.nativeUpdateMarker(j, markerInfo);
            }
        });
    }

    public final void a(int i16, int i17, boolean z16) {
        if (this.f33082e == 0) {
            return;
        }
        this.f33081d.nativeSetMarkerMainSubRelation(this.f33082e, i16, i17, z16);
    }

    private long a(AggregationOverlayInfo aggregationOverlayInfo) {
        return ((Long) a((CallbackRunnable<AnonymousClass65>) new AnonymousClass65(aggregationOverlayInfo), (AnonymousClass65) 0L)).longValue();
    }

    private void a(long j16, AggregationOverlayInfo aggregationOverlayInfo) {
        a(new AnonymousClass66(j16, aggregationOverlayInfo));
    }

    private long a(HeatmapInfo heatmapInfo) {
        return ((Long) a((CallbackRunnable<AnonymousClass67>) new AnonymousClass67(heatmapInfo), (AnonymousClass67) 0L)).longValue();
    }

    private void a(long j16, HeatmapInfo heatmapInfo) {
        a(new AnonymousClass69(j16, heatmapInfo));
    }

    private VectorHeatAggregationUnit a(long j16, LatLng latLng) {
        return (VectorHeatAggregationUnit) a(new AnonymousClass71(j16, latLng), (AnonymousClass71) null);
    }

    private long a(ArcLineOverlayInfo arcLineOverlayInfo) {
        return ((Long) a((CallbackRunnable<AnonymousClass72>) new AnonymousClass72(arcLineOverlayInfo), (AnonymousClass72) 0L)).longValue();
    }

    private void a(long j16, ArcLineOverlayInfo arcLineOverlayInfo) {
        a(new AnonymousClass73(j16, arcLineOverlayInfo));
    }

    private long a(ScatterPlotInfo scatterPlotInfo) {
        return ((Long) a((CallbackRunnable<AnonymousClass74>) new AnonymousClass74(scatterPlotInfo), (AnonymousClass74) 0L)).longValue();
    }

    private void a(long j16, ScatterPlotInfo scatterPlotInfo) {
        a(new AnonymousClass75(j16, scatterPlotInfo));
    }

    private long a(TrailOverlayInfo trailOverlayInfo) {
        return ((Long) a((CallbackRunnable<AnonymousClass76>) new AnonymousClass76(trailOverlayInfo), (AnonymousClass76) 0L)).longValue();
    }

    private void a(long j16, TrailOverlayInfo trailOverlayInfo) {
        a(new AnonymousClass77(j16, trailOverlayInfo));
    }

    private long a(GroundOverlayInfo groundOverlayInfo) {
        return ((Long) a((CallbackRunnable<AnonymousClass80>) new AnonymousClass80(groundOverlayInfo), (AnonymousClass80) 0L)).longValue();
    }

    private void a(long j16, GroundOverlayInfo groundOverlayInfo) {
        a(new AnonymousClass81(j16, groundOverlayInfo));
    }

    private long a(IntersectionOverlayInfo intersectionOverlayInfo) {
        return ((Long) a((CallbackRunnable<AnonymousClass82>) new AnonymousClass82(intersectionOverlayInfo), (AnonymousClass82) 0L)).longValue();
    }

    private void a(long j16, IntersectionOverlayInfo intersectionOverlayInfo) {
        a(new AnonymousClass83(j16, intersectionOverlayInfo));
    }

    private long a(GLModelInfo gLModelInfo) {
        return ((Long) a((CallbackRunnable<AnonymousClass84>) new AnonymousClass84(gLModelInfo), (AnonymousClass84) 0L)).longValue();
    }

    private void a(long j16, GLModelInfo gLModelInfo) {
        a(new AnonymousClass85(j16, gLModelInfo));
    }

    private void a(long j16, int i16, float f16, boolean z16) {
        a(new AnonymousClass86(j16, i16, f16, z16));
    }

    private void a(long j16, int i16) {
        a(new AnonymousClass94(j16, i16));
    }

    private void a(long j16, float f16, float f17, float f18) {
        a(new AnonymousClass95(j16, f16, f17, f18));
    }

    private void a(LightColor lightColor, float f16) {
        a(new AnonymousClass97(lightColor, f16));
    }

    private void a(LightType lightType, LightColor lightColor, LightDirection lightDirection, float f16) {
        a(new AnonymousClass98(lightType, lightColor, lightDirection, f16));
    }

    public final void a(TrafficStyle trafficStyle) {
        a(new ne.a() { // from class: com.tencent.mapsdk.internal.tk.99

            /* renamed from: a */
            final /* synthetic */ TrafficStyle f33566a;

            public AnonymousClass99(TrafficStyle trafficStyle2) {
                trafficStyle = trafficStyle2;
            }

            @Override // com.tencent.mapsdk.internal.ne.a
            public final void a(GL10 gl10) {
                if (tk.this.f33082e == 0) {
                    return;
                }
                tk tkVar = tk.this;
                tkVar.f33081d.setTrafficStyle(tkVar.f33082e, trafficStyle);
            }
        });
    }

    private CameraPosition a(RectF rectF, RectF rectF2, float f16, float f17) {
        if (this.f33082e == 0) {
            return null;
        }
        return this.f33081d.nativeCalcMapOverLook(this.f33082e, rectF, rectF2, f16, f17);
    }

    public final void a(String str, byte[] bArr) {
        if (this.f33082e == 0) {
            return;
        }
        this.f33081d.nativeWriteMapDataBlock(this.f33082e, str, bArr);
    }

    @Override // com.tencent.mapsdk.internal.bq
    public final void a(String str) {
        this.f33092y = str;
    }

    @Override // com.tencent.mapsdk.internal.bq
    public final String a() {
        String str = this.f33092y;
        this.f33092y = null;
        return str;
    }

    @Override // com.tencent.mapsdk.internal.pe
    public final void a(float f16, float f17, long j16, String str, String str2) {
        Pair<VectorOverlay, TencentMap.IClickedObject> pair;
        TencentMap.OnVectorOverlayClickListener onVectorOverlayClickListener;
        ne neVar = this.f33087j;
        if (neVar != null) {
            if (j16 > 0) {
                LatLng latLngFromScreenLocation = neVar.f31954p.fromScreenLocation(new Point((int) f16, (int) f17));
                nh<?> nhVar = neVar.f31951m.f30403e.get(nr.class);
                if (nhVar != null) {
                    pair = nhVar.a(latLngFromScreenLocation, j16, str, str2);
                } else {
                    pair = new Pair<>(null, null);
                }
                Object obj = pair.first;
                if (obj != null && (onVectorOverlayClickListener = neVar.O) != null) {
                    onVectorOverlayClickListener.onClicked((VectorOverlay) obj, (TencentMap.IClickedObject) pair.second);
                }
            } else {
                neVar.P.b(f16, f17);
            }
            neVar.P = null;
        }
    }

    private static void a(double[] dArr, double d16, double d17) {
        for (int i16 = 0; i16 < 4; i16++) {
            int i17 = i16 + 0;
            int i18 = i17 + 12;
            dArr[i18] = dArr[i18] + (dArr[i17] * d16) + (dArr[i17 + 4] * d17) + (dArr[i17 + 8] * 0.0d);
        }
    }

    public final void a(ne.a aVar) {
        if (this.f33087j == null || this.f33082e == 0) {
            return;
        }
        c(new CallbackRunnable<Object>() { // from class: com.tencent.mapsdk.internal.tk.103

            /* renamed from: a */
            final /* synthetic */ ne.a f33101a;

            public AnonymousClass103(ne.a aVar2) {
                aVar = aVar2;
            }

            @Override // com.tencent.map.tools.CallbackRunnable
            public final Object run() {
                aVar.a(null);
                return null;
            }
        }, (AnonymousClass103) null);
    }

    public final <T> T a(CallbackRunnable<T> callbackRunnable, T t16) {
        if (this.f33087j != null && this.f33082e != 0) {
            try {
                return (T) b((CallbackRunnable<CallbackRunnable<T>>) callbackRunnable, (CallbackRunnable<T>) t16);
            } catch (Exception e16) {
                LogUtil.c(kx.f31644g, "safeCallSyncEngine", e16);
            }
        }
        return t16;
    }

    @Override // com.tencent.mapsdk.internal.pc
    public final void a(int[] iArr, int[] iArr2) {
        LogUtil.b("Marker", "dispatchMarkerCollisionChanged hidden = " + Arrays.toString(iArr) + " shown = " + Arrays.toString(iArr2));
        if (iArr == null && iArr2 == null) {
            return;
        }
        List<Marker> listB = this.f33087j.M.b();
        ArrayList arrayList = new ArrayList();
        Iterator<Marker> it = listB.iterator();
        while (it.hasNext()) {
            av avVar = (av) it.next();
            if (!avVar.f30302b.n()) {
                arrayList.add(avVar.f30302b);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            ((an) it5.next()).a(iArr, iArr2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ int a(com.tencent.mapsdk.internal.tk r13, com.tencent.mapsdk.internal.qv r14) {
        /*
            com.tencent.mapsdk.internal.fy r0 = r14.f32504b
            int r1 = r0.C
            r2 = 3
            r3 = 1
            r4 = 0
            if (r1 != r2) goto Lc
            r9 = r3
            r1 = r4
            goto Ld
        Lc:
            r9 = r4
        Ld:
            int[] r2 = r14.f32506p
            r2 = r2[r4]
            r5 = 33
            if (r2 != r5) goto L18
            r1 = 2
            r8 = r1
            goto L1f
        L18:
            r5 = 20
            r8 = r1
            if (r2 != r5) goto L1f
            r10 = r3
            goto L20
        L1f:
            r10 = r4
        L20:
            int[] r1 = new int[r4]
            java.util.List<java.lang.Integer> r0 = r0.L
            if (r0 == 0) goto L4c
            int r0 = r0.size()
            int[] r0 = new int[r0]
            r1 = r4
        L2d:
            com.tencent.mapsdk.internal.fy r2 = r14.f32504b
            java.util.List<java.lang.Integer> r2 = r2.L
            int r2 = r2.size()
            if (r1 >= r2) goto L4a
            com.tencent.mapsdk.internal.fy r2 = r14.f32504b
            java.util.List<java.lang.Integer> r2 = r2.L
            java.lang.Object r2 = r2.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0[r1] = r2
            int r1 = r1 + 1
            goto L2d
        L4a:
            r12 = r0
            goto L4d
        L4c:
            r12 = r1
        L4d:
            int[] r0 = new int[r4]
            com.tencent.mapsdk.internal.fy r1 = r14.f32504b
            int[] r1 = r1.f30958t
            if (r1 == 0) goto L66
            int r0 = r1.length
            int[] r0 = new int[r0]
        L58:
            com.tencent.mapsdk.internal.fy r1 = r14.f32504b
            int[] r1 = r1.f30958t
            int r2 = r1.length
            if (r4 >= r2) goto L66
            r1 = r1[r4]
            r0[r4] = r1
            int r4 = r4 + 1
            goto L58
        L66:
            r11 = r0
            com.tencent.mapsdk.internal.tk$126 r0 = new com.tencent.mapsdk.internal.tk$126
            r5 = r0
            r6 = r13
            r7 = r14
            r5.<init>(r7, r8, r9, r10, r11, r12)
            r14 = -1
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r13 = r13.c(r0, r14)
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.tk.a(com.tencent.mapsdk.internal.tk, com.tencent.mapsdk.internal.qv):int");
    }
}
