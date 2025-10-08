package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.lib.models.PolygonInfo;
import com.tencent.map.tools.Callback;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.ec;
import com.tencent.mapsdk.internal.fs;
import com.tencent.mapsdk.internal.ko;
import com.tencent.mapsdk.internal.px;
import com.tencent.tencentmap.mapsdk.maps.model.AoiLayer;
import com.tencent.tencentmap.mapsdk.maps.model.AoiLayerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.SubPoi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class pw implements AoiLayer {

    /* renamed from: c, reason: collision with root package name */
    private static final String f32224c = "AoiLayer";

    /* renamed from: a, reason: collision with root package name */
    public py f32225a;

    /* renamed from: b, reason: collision with root package name */
    public px f32226b;

    /* renamed from: d, reason: collision with root package name */
    private String f32227d;

    /* renamed from: g, reason: collision with root package name */
    private boolean f32230g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f32231h;

    /* renamed from: j, reason: collision with root package name */
    private int[] f32233j;

    /* renamed from: k, reason: collision with root package name */
    private int[] f32234k;

    /* renamed from: l, reason: collision with root package name */
    private AoiLayer.OnAoiLayerLoadListener f32235l;

    /* renamed from: e, reason: collision with root package name */
    private int f32228e = 20;

    /* renamed from: f, reason: collision with root package name */
    private int f32229f = -1;

    /* renamed from: i, reason: collision with root package name */
    private boolean f32232i = true;

    /* renamed from: com.tencent.mapsdk.internal.pw$3, reason: invalid class name */
    public class AnonymousClass3 extends ko.a<Object> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f32238a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f32239b;

        public AnonymousClass3(List list, List list2) {
            this.f32238a = list;
            this.f32239b = list2;
        }

        @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
        public final void callback(Object obj) {
            if (pw.this.f32231h) {
                return;
            }
            int size = this.f32238a.size();
            int size2 = this.f32239b.size();
            if (size != size2) {
                LogUtil.d(pw.f32224c, "PoiLayer\u7684\u5b50\u70b9\u6e32\u67d3\u7f3a\u5931\uff01\uff01count:" + size2 + "/" + size);
            }
            pw.a(pw.this, this.f32239b);
            if (pw.this.f32235l != null) {
                pw.this.f32235l.onAoiLayerLoaded(true, pw.this);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.pw$4, reason: invalid class name */
    public class AnonymousClass4 extends ko.g<Object> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f32241a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f32242b;

        public AnonymousClass4(List list, List list2) {
            this.f32241a = list;
            this.f32242b = list2;
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            if (pw.this.f32231h) {
                return null;
            }
            pw.a(pw.this, this.f32241a, new Callback<px.d>() { // from class: com.tencent.mapsdk.internal.pw.4.1
                private void a(px.d dVar) {
                    if (dVar != null) {
                        AnonymousClass4.this.f32242b.add(dVar);
                    }
                }

                @Override // com.tencent.map.tools.Callback
                public final /* synthetic */ void callback(px.d dVar) {
                    px.d dVar2 = dVar;
                    if (dVar2 != null) {
                        AnonymousClass4.this.f32242b.add(dVar2);
                    }
                }
            });
            return null;
        }
    }

    public pw(py pyVar, String str, AoiLayerOptions aoiLayerOptions, AoiLayer.OnAoiLayerLoadListener onAoiLayerLoadListener) {
        this.f32225a = pyVar;
        this.f32227d = str;
        this.f32235l = onAoiLayerLoadListener;
        a(aoiLayerOptions);
    }

    public static /* synthetic */ boolean e(pw pwVar) {
        pwVar.f32230g = false;
        return false;
    }

    public static /* synthetic */ px f(pw pwVar) {
        ne neVar;
        String str = f32224c;
        LogUtil.c(str, "\u8bf7\u6c42poiDetail[" + pwVar.f32227d + "]");
        py pyVar = pwVar.f32225a;
        if (pyVar == null || (neVar = pyVar.f32277b) == null) {
            return null;
        }
        NetResponse netResponsePoiDetail = ((db) ((dq) cp.a(dq.class)).i()).poiDetail(pwVar.f32227d, neVar.F().f30447a);
        netResponsePoiDetail.charset = rv.f32703b;
        ec.a aVar = new ec.a(netResponsePoiDetail, px.class);
        LogUtil.c(str, "poiDetail[" + pwVar.f32227d + "] resp:" + aVar.available());
        if (aVar.available()) {
            return (px) aVar.f30674b;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pw)) {
            return false;
        }
        String str = this.f32227d;
        String str2 = ((pw) obj).f32227d;
        return str != null ? str.equals(str2) : str2 == null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.AoiLayer, com.tencent.tencentmap.mapsdk.maps.model.IOverlay
    public final String getId() {
        return this.f32227d;
    }

    public final int hashCode() {
        String str = this.f32227d;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.AoiLayer
    public final LatLng location() {
        px.d dVar;
        px pxVar = this.f32226b;
        if (pxVar == null || (dVar = pxVar.f32245a) == null) {
            return null;
        }
        return dVar.f32261h;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.AoiLayer
    public final String name() {
        px.d dVar;
        px pxVar = this.f32226b;
        if (pxVar == null || (dVar = pxVar.f32245a) == null) {
            return null;
        }
        return dVar.f32256c;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.AoiLayer
    public final boolean remove() {
        ne neVar;
        boolean z16;
        ng ngVarA;
        py pyVar = this.f32225a;
        if (pyVar == null || this.f32231h || (neVar = pyVar.f32277b) == null) {
            return false;
        }
        int[] iArr = this.f32234k;
        if (iArr != null) {
            for (int i16 : iArr) {
                bi biVar = neVar.f31951m;
                if (biVar != null && (ngVarA = biVar.a((Class<ng>) oc.class, i16)) != null) {
                    ngVarA.remove();
                }
            }
            this.f32234k = null;
            z16 = true;
        } else {
            z16 = false;
        }
        int[] iArr2 = this.f32233j;
        if (iArr2 != null) {
            for (int i17 : iArr2) {
                neVar.a(i17);
            }
            this.f32233j = null;
            z16 = true;
        }
        this.f32226b = null;
        this.f32225a.f32276a.remove(this);
        this.f32231h = true;
        LogUtil.c(f32224c, "\u79fb\u9664poiLayer[" + this.f32227d + "]");
        return z16;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.AoiLayer
    public final void showSubPois(boolean z16) {
        px.d dVar;
        List<px.d> list;
        py pyVar;
        ne neVar;
        if (this.f32232i == z16) {
            return;
        }
        this.f32232i = z16;
        px pxVar = this.f32226b;
        if (pxVar == null || (dVar = pxVar.f32245a) == null || (list = dVar.f32263j) == null || (pyVar = this.f32225a) == null || (neVar = pyVar.f32277b) == null) {
            return;
        }
        for (px.d dVar2 : list) {
            fw fwVarA = a(d(dVar2.f32259f), dVar2);
            fwVarA.f30911a = dVar2.f32254a;
            if (!this.f32232i) {
                fwVarA.f30918h = "";
            }
            neVar.a(fwVarA);
            oc ocVar = (oc) neVar.f31951m.a(oc.class, fwVarA.f30911a);
            if (ocVar != null) {
                oe oeVar = (oe) ocVar.f32005d;
                oeVar.visible(this.f32232i);
                ocVar.a((oc) oeVar);
                LogUtil.c(f32224c, "\u663e\u793a/\u9690\u85cf\u5b50\u70b9\u6210\u529f\uff01" + dVar2.a() + "\u663e\u793a\u72b6\u6001: " + this.f32232i);
            }
        }
    }

    private LatLngBounds b() {
        px pxVar = this.f32226b;
        if (pxVar != null) {
            return a(pxVar.f32245a);
        }
        return null;
    }

    private static Point[] c(List<LatLng> list) {
        if (list == null || list.isEmpty()) {
            return new Point[0];
        }
        int size = list.size();
        Point[] pointArr = new Point[size];
        for (int i16 = 0; i16 < size; i16++) {
            pointArr[i16] = GeoPoint.from(list.get(i16)).toPoint();
        }
        return pointArr;
    }

    private px.e d(List<px.e> list) {
        py pyVar;
        ne neVar;
        px.e eVar = new px.e();
        if (list == null || (pyVar = this.f32225a) == null || (neVar = pyVar.f32277b) == null) {
            return eVar;
        }
        boolean zO = neVar.o();
        for (px.e eVar2 : list) {
            if ((zO && eVar2.f32266c == 1) || (!zO && eVar2.f32266c == 0)) {
                return eVar2;
            }
        }
        return eVar;
    }

    private px.c e(List<px.e> list) {
        return d(list).f32275l;
    }

    private void b(px pxVar) {
        px.d dVar;
        boolean z16;
        px.b bVar;
        List<List<LatLng>> list;
        if (pxVar == null || (dVar = pxVar.f32245a) == null) {
            return;
        }
        px.c cVar = d(dVar.f32259f).f32275l;
        px.a aVar = pxVar.f32245a.f32262i;
        String str = f32224c;
        LogUtil.c(str, "\u7ed8\u5236PoiLayer\u7684\u9762\uff0caoiStyle:" + cVar + "|poiArea:" + aVar);
        if (aVar != null && (bVar = aVar.f32248c) != null && "Polygon".equalsIgnoreCase(bVar.f32249a) && (list = aVar.f32248c.f32250b) != null) {
            a(cVar, list);
            z16 = true;
        } else {
            LogUtil.d(str, "PoiLayer\u7684\u9762\u6e32\u67d3\u5931\u8d25\uff01");
            z16 = false;
        }
        this.f32226b = pxVar;
        if (!z16) {
            AoiLayer.OnAoiLayerLoadListener onAoiLayerLoadListener = this.f32235l;
            if (onAoiLayerLoadListener != null) {
                onAoiLayerLoadListener.onAoiLayerLoaded(false, this);
                return;
            }
            return;
        }
        List<px.d> list2 = pxVar.f32245a.f32263j;
        ArrayList arrayList = new ArrayList();
        LogUtil.c(str, "\u7ed8\u5236PoiLayer\u7684\u5b50\u70b9\uff0cremotePois:".concat(String.valueOf(list2)));
        ko.a((ko.g) new AnonymousClass4(list2, arrayList)).a((ko.b.a) null, (ko.a<ko.b.a>) new AnonymousClass3(list2, arrayList));
    }

    public final void a(AoiLayerOptions aoiLayerOptions) {
        if (aoiLayerOptions != null) {
            if (aoiLayerOptions.getMaxLevel() != -1) {
                this.f32228e = aoiLayerOptions.getMaxLevel();
            }
            if (aoiLayerOptions.getMinLevel() != -1) {
                this.f32229f = aoiLayerOptions.getMinLevel();
            }
        }
        if (this.f32230g) {
            return;
        }
        LogUtil.c(f32224c, "\u5f00\u59cb\u66f4\u65b0POI[" + this.f32227d + "]\u7684\u8be6\u60c5\u6570\u636e");
        this.f32230g = true;
        ko.a((ko.g) new ko.g<px>() { // from class: com.tencent.mapsdk.internal.pw.2
            private px a() {
                if (pw.this.f32231h) {
                    return null;
                }
                return pw.f(pw.this);
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                if (pw.this.f32231h) {
                    return null;
                }
                return pw.f(pw.this);
            }
        }).a((ko.b.a) null, (ko.a<ko.b.a>) new ko.a<px>() { // from class: com.tencent.mapsdk.internal.pw.1
            private void a(px pxVar) {
                LogUtil.c(pw.f32224c, "POI[" + pw.this.f32227d + "]\u7684\u8be6\u60c5\u6570\u636e\uff1a" + pxVar);
                if (pxVar != null && !pw.this.f32231h) {
                    if (pw.this.f32229f < 0) {
                        pw pwVar = pw.this;
                        pwVar.f32229f = pw.a(pwVar, pxVar);
                    }
                    pw.b(pw.this, pxVar);
                } else if (pw.this.f32235l != null) {
                    pw.this.f32235l.onAoiLayerLoaded(false, pw.this);
                }
                pw.e(pw.this);
                LogUtil.c(pw.f32224c, "\u7ed3\u675fPOI[" + pw.this.f32227d + "]\u8be6\u60c5\u6570\u636e\u7684\u66f4\u65b0");
            }

            @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
            public final /* synthetic */ void callback(Object obj) {
                px pxVar = (px) obj;
                LogUtil.c(pw.f32224c, "POI[" + pw.this.f32227d + "]\u7684\u8be6\u60c5\u6570\u636e\uff1a" + pxVar);
                if (pxVar != null && !pw.this.f32231h) {
                    if (pw.this.f32229f < 0) {
                        pw pwVar = pw.this;
                        pwVar.f32229f = pw.a(pwVar, pxVar);
                    }
                    pw.b(pw.this, pxVar);
                } else if (pw.this.f32235l != null) {
                    pw.this.f32235l.onAoiLayerLoaded(false, pw.this);
                }
                pw.e(pw.this);
                LogUtil.c(pw.f32224c, "\u7ed3\u675fPOI[" + pw.this.f32227d + "]\u8be6\u60c5\u6570\u636e\u7684\u66f4\u65b0");
            }
        });
    }

    private px c() {
        ne neVar;
        String str = f32224c;
        LogUtil.c(str, "\u8bf7\u6c42poiDetail[" + this.f32227d + "]");
        py pyVar = this.f32225a;
        if (pyVar == null || (neVar = pyVar.f32277b) == null) {
            return null;
        }
        NetResponse netResponsePoiDetail = ((db) ((dq) cp.a(dq.class)).i()).poiDetail(this.f32227d, neVar.F().f30447a);
        netResponsePoiDetail.charset = rv.f32703b;
        ec.a aVar = new ec.a(netResponsePoiDetail, px.class);
        LogUtil.c(str, "poiDetail[" + this.f32227d + "] resp:" + aVar.available());
        if (aVar.available()) {
            return (px) aVar.f30674b;
        }
        return null;
    }

    private int a(px pxVar) {
        ne neVar;
        LatLngBounds latLngBoundsA;
        py pyVar = this.f32225a;
        if (pyVar == null || (neVar = pyVar.f32277b) == null || pxVar == null || (latLngBoundsA = a(pxVar.f32245a)) == null) {
            return 0;
        }
        return ((int) neVar.f31954p.a(latLngBoundsA.getSouthWest(), latLngBoundsA.getNorthEast(), 0, 0, 0, 0, null)) - 2;
    }

    private void a(px.c cVar, List<List<LatLng>> list) {
        ne neVar;
        py pyVar = this.f32225a;
        if (pyVar == null || (neVar = pyVar.f32277b) == null) {
            return;
        }
        int i16 = 0;
        if (this.f32233j == null) {
            this.f32233j = new int[list.size()];
            Iterator<List<LatLng>> it = list.iterator();
            while (it.hasNext()) {
                PolygonInfo polygonInfoB = b(cVar, it.next());
                if (!this.f32231h) {
                    int i17 = i16 + 1;
                    this.f32233j[i16] = neVar.a(polygonInfoB);
                    LogUtil.c(f32224c, "\u6dfb\u52a0PoiLayer\u6210\u529f,ID=" + this.f32233j[i17 - 1] + "|model:" + polygonInfoB);
                    i16 = i17;
                }
            }
            return;
        }
        Iterator<List<LatLng>> it5 = list.iterator();
        while (it5.hasNext()) {
            PolygonInfo polygonInfoB2 = b(cVar, it5.next());
            int i18 = i16 + 1;
            polygonInfoB2.polygonId = this.f32233j[i16];
            if (!this.f32231h) {
                neVar.b(polygonInfoB2);
                LogUtil.c(f32224c, "\u66f4\u65b0PoiLayer\u6210\u529f");
            }
            i16 = i18;
        }
    }

    private void b(List<px.d> list) {
        ne neVar;
        py pyVar = this.f32225a;
        if (pyVar == null || (neVar = pyVar.f32277b) == null) {
            return;
        }
        for (px.d dVar : list) {
            fw fwVarA = a(d(dVar.f32259f), dVar);
            fwVarA.f30911a = dVar.f32254a;
            if (!this.f32232i) {
                fwVarA.f30918h = "";
            }
            neVar.a(fwVarA);
            oc ocVar = (oc) neVar.f31951m.a(oc.class, fwVarA.f30911a);
            if (ocVar != null) {
                oe oeVar = (oe) ocVar.f32005d;
                oeVar.visible(this.f32232i);
                ocVar.a((oc) oeVar);
                LogUtil.c(f32224c, "\u663e\u793a/\u9690\u85cf\u5b50\u70b9\u6210\u529f\uff01" + dVar.a() + "\u663e\u793a\u72b6\u6001: " + this.f32232i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.util.List<com.tencent.mapsdk.internal.px.d> r11) {
        /*
            r10 = this;
            com.tencent.mapsdk.internal.py r0 = r10.f32225a
            if (r0 != 0) goto L5
            return
        L5:
            com.tencent.mapsdk.internal.ne r0 = r0.f32277b
            if (r0 != 0) goto La
            return
        La:
            int r1 = r11.size()
            int[] r2 = new int[r1]
            java.util.Iterator r11 = r11.iterator()
            r3 = 0
            r4 = r3
        L16:
            boolean r5 = r11.hasNext()
            if (r5 == 0) goto L95
            java.lang.Object r5 = r11.next()
            com.tencent.mapsdk.internal.px$d r5 = (com.tencent.mapsdk.internal.px.d) r5
            java.util.List<com.tencent.mapsdk.internal.px$e> r6 = r5.f32259f
            com.tencent.mapsdk.internal.px$e r6 = r10.d(r6)
            com.tencent.mapsdk.internal.fw r6 = r10.a(r6, r5)
            int r7 = r5.f32254a
            if (r7 >= 0) goto L77
            com.tencent.mapsdk.internal.bi r7 = r0.f31951m
            if (r7 == 0) goto L4b
            com.tencent.tencentmap.mapsdk.maps.model.LatLng r7 = r6.f30931u
            if (r7 == 0) goto L4b
            com.tencent.mapsdk.internal.oe r7 = com.tencent.mapsdk.internal.ne.b(r6)
            com.tencent.mapsdk.internal.bi r8 = r0.f31951m
            com.tencent.mapsdk.internal.ng r7 = r8.a(r7)
            com.tencent.mapsdk.internal.oc r7 = (com.tencent.mapsdk.internal.oc) r7
            if (r7 == 0) goto L4b
            int r7 = r7.b()
            goto L4c
        L4b:
            r7 = -1
        L4c:
            r5.f32254a = r7
            int r8 = r4 + 1
            r2[r4] = r7
            java.lang.String r4 = com.tencent.mapsdk.internal.pw.f32224c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "\u6dfb\u52a0\u5b50\u70b9\u6210\u529f\uff01"
            r7.<init>(r9)
            java.lang.String r5 = r5.a()
            r7.append(r5)
            java.lang.String r5 = "|id:"
            r7.append(r5)
            java.lang.String r5 = r6.f30918h
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            com.tencent.mapsdk.core.utils.log.LogUtil.c(r4, r5)
            r4 = r8
            goto L16
        L77:
            r6.f30911a = r7
            r0.a(r6)
            java.lang.String r6 = com.tencent.mapsdk.internal.pw.f32224c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "\u66f4\u65b0\u5b50\u70b9\u6210\u529f\uff01"
            r7.<init>(r8)
            java.lang.String r5 = r5.a()
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            com.tencent.mapsdk.core.utils.log.LogUtil.c(r6, r5)
            goto L16
        L95:
            int[] r11 = new int[r1]
            r10.f32234k = r11
            java.lang.System.arraycopy(r2, r3, r11, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.pw.a(java.util.List):void");
    }

    private PolygonInfo b(px.c cVar, List<LatLng> list) {
        ne neVar;
        Context context;
        PolygonInfo polygonInfo = new PolygonInfo();
        py pyVar = this.f32225a;
        if (pyVar == null || (neVar = pyVar.f32277b) == null || (context = neVar.getContext()) == null) {
            return polygonInfo;
        }
        hs.a(context);
        polygonInfo.points = (LatLng[]) list.toArray(new LatLng[0]);
        if (cVar != null) {
            polygonInfo.borderWidth = cVar.f32253c;
            polygonInfo.borderColor = Color.parseColor(cVar.f32252b);
            polygonInfo.color = Color.parseColor(cVar.f32251a);
            polygonInfo.level = 1;
            polygonInfo.minScaleLevel = this.f32229f;
            polygonInfo.maxScaleLevel = this.f32228e;
        }
        return polygonInfo;
    }

    public static /* synthetic */ void b(pw pwVar, px pxVar) {
        px.d dVar;
        boolean z16;
        px.b bVar;
        List<List<LatLng>> list;
        if (pxVar == null || (dVar = pxVar.f32245a) == null) {
            return;
        }
        px.c cVar = pwVar.d(dVar.f32259f).f32275l;
        px.a aVar = pxVar.f32245a.f32262i;
        String str = f32224c;
        LogUtil.c(str, "\u7ed8\u5236PoiLayer\u7684\u9762\uff0caoiStyle:" + cVar + "|poiArea:" + aVar);
        if (aVar != null && (bVar = aVar.f32248c) != null && "Polygon".equalsIgnoreCase(bVar.f32249a) && (list = aVar.f32248c.f32250b) != null) {
            pwVar.a(cVar, list);
            z16 = true;
        } else {
            LogUtil.d(str, "PoiLayer\u7684\u9762\u6e32\u67d3\u5931\u8d25\uff01");
            z16 = false;
        }
        pwVar.f32226b = pxVar;
        if (!z16) {
            AoiLayer.OnAoiLayerLoadListener onAoiLayerLoadListener = pwVar.f32235l;
            if (onAoiLayerLoadListener != null) {
                onAoiLayerLoadListener.onAoiLayerLoaded(false, pwVar);
                return;
            }
            return;
        }
        List<px.d> list2 = pxVar.f32245a.f32263j;
        ArrayList arrayList = new ArrayList();
        LogUtil.c(str, "\u7ed8\u5236PoiLayer\u7684\u5b50\u70b9\uff0cremotePois:".concat(String.valueOf(list2)));
        ko.a((ko.g) pwVar.new AnonymousClass4(list2, arrayList)).a((ko.b.a) null, (ko.a<ko.b.a>) pwVar.new AnonymousClass3(list2, arrayList));
    }

    private static LatLngBounds a(px.d dVar) {
        px.a aVar;
        px.b bVar;
        List<List<LatLng>> list;
        if (dVar != null && (aVar = dVar.f32262i) != null && (bVar = aVar.f32248c) != null && (list = bVar.f32250b) != null) {
            LatLngBounds.Builder builder = new LatLngBounds.Builder();
            Iterator<List<LatLng>> it = list.iterator();
            while (it.hasNext()) {
                builder.include(it.next());
            }
            try {
                return builder.build();
            } catch (Exception e16) {
                LogUtil.b(Log.getStackTraceString(e16));
            }
        }
        return null;
    }

    private void a(List<px.d> list, Callback<px.d> callback) {
        ne neVar;
        Context context;
        ne neVar2;
        Context context2;
        py pyVar = this.f32225a;
        if (pyVar == null || (neVar = pyVar.f32277b) == null || (context = neVar.getContext()) == null || list == null || list.isEmpty()) {
            return;
        }
        for (int i16 = 0; i16 < list.size() && !this.f32231h; i16++) {
            px.d dVar = list.get(i16);
            px.e eVarD = d(dVar.f32259f);
            String strReplace = eVarD.f32267d;
            if (!TextUtils.isEmpty(strReplace)) {
                new fw();
                py pyVar2 = this.f32225a;
                if (pyVar2 != null && (neVar2 = pyVar2.f32277b) != null && (context2 = neVar2.getContext()) != null) {
                    int iA = (int) hs.a(context2);
                    strReplace = iA <= 1 ? strReplace.replace("{density}", "") : iA <= 2 ? strReplace.replace("{density}", "@2x") : strReplace.replace("{density}", "@3x");
                }
            }
            String str = f32224c;
            LogUtil.c(str, "\u8bf7\u6c42\u5b50\u70b9[" + dVar.a() + "]icon url:" + strReplace);
            if (!TextUtils.isEmpty(strReplace)) {
                BitmapDescriptor bitmapDescriptorCreateBitmapDescriptor = neVar.createBitmapDescriptor(strReplace, 8);
                eVarD.f32264a = bitmapDescriptorCreateBitmapDescriptor;
                bitmapDescriptorCreateBitmapDescriptor.getFormater().setScale(2);
                if (eVarD.f32264a.getBitmap(context) != null) {
                    LogUtil.c(str, "\u5b50\u70b9[" + dVar.a() + "]icon\u4e0b\u8f7d\u6210\u529f");
                    if (eVarD.f32268e == 1) {
                        fs.a aVar = new fs.a(dVar.a(), eVarD.f32270g, Color.parseColor(eVarD.f32269f));
                        aVar.f30897f = neVar.getTypeface();
                        aVar.f30896e = Color.parseColor(eVarD.f32271h);
                        aVar.f30895d = eVarD.f32272i;
                        aVar.f30898g = hs.a(context) / 2.0f;
                        BitmapDescriptor bitmapDescriptorCreateBitmapDescriptor2 = neVar.createBitmapDescriptor(aVar, 9);
                        eVarD.f32265b = bitmapDescriptorCreateBitmapDescriptor2;
                        if (bitmapDescriptorCreateBitmapDescriptor2.getBitmap(context) != null) {
                            LogUtil.c(str, "\u5b50\u70b9[" + dVar.a() + "]\u6587\u672c\u56fe\u7247\u521b\u5efa\u6210\u529f");
                        } else {
                            LogUtil.d(str, "\u5b50\u70b9[" + dVar.a() + "]\u6587\u672c\u56fe\u7247\u521b\u5efa\u5931\u8d25\uff01");
                        }
                    }
                    if (callback != null) {
                        callback.callback(dVar);
                    }
                } else {
                    LogUtil.d(str, "\u5b50\u70b9[" + dVar.a() + "]icon\u4e0b\u8f7d\u5931\u8d25\uff01");
                }
            }
        }
    }

    private String a(String str) {
        ne neVar;
        Context context;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        new fw();
        py pyVar = this.f32225a;
        if (pyVar == null || (neVar = pyVar.f32277b) == null || (context = neVar.getContext()) == null) {
            return str;
        }
        int iA = (int) hs.a(context);
        if (iA <= 1) {
            return str.replace("{density}", "");
        }
        if (iA <= 2) {
            return str.replace("{density}", "@2x");
        }
        return str.replace("{density}", "@3x");
    }

    private fw a(px.e eVar, px.d dVar) {
        ne neVar;
        Context context;
        fw fwVar = new fw();
        py pyVar = this.f32225a;
        if (pyVar == null || (neVar = pyVar.f32277b) == null || (context = neVar.getContext()) == null || eVar == null) {
            return fwVar;
        }
        int i16 = eVar.f32268e;
        if (i16 == 0) {
            fwVar.f30921k = "";
        } else if (i16 == 1) {
            fwVar.f30921k = dVar.a();
            BitmapDescriptor bitmapDescriptor = eVar.f32265b;
            if (bitmapDescriptor != null) {
                fwVar.f30918h = bitmapDescriptor.getFormater().getBitmapId();
                Bitmap bitmap = bitmapDescriptor.getBitmap(context);
                if (bitmap != null) {
                    fwVar.f30919i = bitmap.getWidth();
                    fwVar.f30920j = bitmap.getHeight();
                }
            }
        }
        BitmapDescriptor bitmapDescriptor2 = eVar.f32264a;
        if (bitmapDescriptor2 == null) {
            return fwVar;
        }
        fwVar.f30912b = bitmapDescriptor2.getFormater().getBitmapId();
        Bitmap bitmap2 = bitmapDescriptor2.getBitmap(context);
        if (bitmap2 != null) {
            fwVar.f30913c = bitmap2.getWidth();
            fwVar.f30914d = bitmap2.getHeight();
        }
        fwVar.f30926p = 2;
        int i17 = eVar.f32274k;
        fwVar.f30927q = i17;
        fwVar.f30928r = ((eVar.f32273j + 1) * 10000) + i17;
        fwVar.f30931u = dVar.f32261h;
        fwVar.f30929s = this.f32229f;
        fwVar.f30930t = this.f32228e;
        fwVar.f30917g = 1.0f;
        return fwVar;
    }

    private px.d a(long j16) {
        px.d dVar;
        List<px.d> list;
        px pxVar = this.f32226b;
        if (pxVar == null || (dVar = pxVar.f32245a) == null || (list = dVar.f32263j) == null) {
            return null;
        }
        for (px.d dVar2 : list) {
            if (((oc) this.f32225a.f32277b.f31951m.a(oc.class, dVar2.f32254a)) != null && r2.a() == j16) {
                return dVar2;
            }
        }
        return null;
    }

    public static SubPoi a(String str, px.d dVar) {
        SubPoi subPoi = new SubPoi();
        subPoi.setParentId(str);
        subPoi.setId(dVar.f32255b);
        subPoi.setName(dVar.a());
        subPoi.setPosition(dVar.f32261h);
        return subPoi;
    }

    public static /* synthetic */ int a(pw pwVar, px pxVar) {
        ne neVar;
        LatLngBounds latLngBoundsA;
        py pyVar = pwVar.f32225a;
        if (pyVar == null || (neVar = pyVar.f32277b) == null || pxVar == null || (latLngBoundsA = a(pxVar.f32245a)) == null) {
            return 0;
        }
        return ((int) neVar.f31954p.a(latLngBoundsA.getSouthWest(), latLngBoundsA.getNorthEast(), 0, 0, 0, 0, null)) - 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(com.tencent.mapsdk.internal.pw r10, java.util.List r11) {
        /*
            com.tencent.mapsdk.internal.py r0 = r10.f32225a
            if (r0 == 0) goto L9a
            com.tencent.mapsdk.internal.ne r0 = r0.f32277b
            if (r0 == 0) goto L9a
            int r1 = r11.size()
            int[] r2 = new int[r1]
            java.util.Iterator r11 = r11.iterator()
            r3 = 0
            r4 = r3
        L14:
            boolean r5 = r11.hasNext()
            if (r5 == 0) goto L93
            java.lang.Object r5 = r11.next()
            com.tencent.mapsdk.internal.px$d r5 = (com.tencent.mapsdk.internal.px.d) r5
            java.util.List<com.tencent.mapsdk.internal.px$e> r6 = r5.f32259f
            com.tencent.mapsdk.internal.px$e r6 = r10.d(r6)
            com.tencent.mapsdk.internal.fw r6 = r10.a(r6, r5)
            int r7 = r5.f32254a
            if (r7 >= 0) goto L75
            com.tencent.mapsdk.internal.bi r7 = r0.f31951m
            if (r7 == 0) goto L49
            com.tencent.tencentmap.mapsdk.maps.model.LatLng r7 = r6.f30931u
            if (r7 == 0) goto L49
            com.tencent.mapsdk.internal.oe r7 = com.tencent.mapsdk.internal.ne.b(r6)
            com.tencent.mapsdk.internal.bi r8 = r0.f31951m
            com.tencent.mapsdk.internal.ng r7 = r8.a(r7)
            com.tencent.mapsdk.internal.oc r7 = (com.tencent.mapsdk.internal.oc) r7
            if (r7 == 0) goto L49
            int r7 = r7.b()
            goto L4a
        L49:
            r7 = -1
        L4a:
            r5.f32254a = r7
            int r8 = r4 + 1
            r2[r4] = r7
            java.lang.String r4 = com.tencent.mapsdk.internal.pw.f32224c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "\u6dfb\u52a0\u5b50\u70b9\u6210\u529f\uff01"
            r7.<init>(r9)
            java.lang.String r5 = r5.a()
            r7.append(r5)
            java.lang.String r5 = "|id:"
            r7.append(r5)
            java.lang.String r5 = r6.f30918h
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            com.tencent.mapsdk.core.utils.log.LogUtil.c(r4, r5)
            r4 = r8
            goto L14
        L75:
            r6.f30911a = r7
            r0.a(r6)
            java.lang.String r6 = com.tencent.mapsdk.internal.pw.f32224c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "\u66f4\u65b0\u5b50\u70b9\u6210\u529f\uff01"
            r7.<init>(r8)
            java.lang.String r5 = r5.a()
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            com.tencent.mapsdk.core.utils.log.LogUtil.c(r6, r5)
            goto L14
        L93:
            int[] r11 = new int[r1]
            r10.f32234k = r11
            java.lang.System.arraycopy(r2, r3, r11, r3, r1)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.pw.a(com.tencent.mapsdk.internal.pw, java.util.List):void");
    }

    public static /* synthetic */ void a(pw pwVar, List list, Callback callback) {
        ne neVar;
        Context context;
        ne neVar2;
        Context context2;
        py pyVar = pwVar.f32225a;
        if (pyVar == null || (neVar = pyVar.f32277b) == null || (context = neVar.getContext()) == null || list == null || list.isEmpty()) {
            return;
        }
        for (int i16 = 0; i16 < list.size() && !pwVar.f32231h; i16++) {
            px.d dVar = (px.d) list.get(i16);
            px.e eVarD = pwVar.d(dVar.f32259f);
            String strReplace = eVarD.f32267d;
            if (!TextUtils.isEmpty(strReplace)) {
                new fw();
                py pyVar2 = pwVar.f32225a;
                if (pyVar2 != null && (neVar2 = pyVar2.f32277b) != null && (context2 = neVar2.getContext()) != null) {
                    int iA = (int) hs.a(context2);
                    strReplace = iA <= 1 ? strReplace.replace("{density}", "") : iA <= 2 ? strReplace.replace("{density}", "@2x") : strReplace.replace("{density}", "@3x");
                }
            }
            String str = f32224c;
            LogUtil.c(str, "\u8bf7\u6c42\u5b50\u70b9[" + dVar.a() + "]icon url:" + strReplace);
            if (!TextUtils.isEmpty(strReplace)) {
                BitmapDescriptor bitmapDescriptorCreateBitmapDescriptor = neVar.createBitmapDescriptor(strReplace, 8);
                eVarD.f32264a = bitmapDescriptorCreateBitmapDescriptor;
                bitmapDescriptorCreateBitmapDescriptor.getFormater().setScale(2);
                if (eVarD.f32264a.getBitmap(context) != null) {
                    LogUtil.c(str, "\u5b50\u70b9[" + dVar.a() + "]icon\u4e0b\u8f7d\u6210\u529f");
                    if (eVarD.f32268e == 1) {
                        fs.a aVar = new fs.a(dVar.a(), eVarD.f32270g, Color.parseColor(eVarD.f32269f));
                        aVar.f30897f = neVar.getTypeface();
                        aVar.f30896e = Color.parseColor(eVarD.f32271h);
                        aVar.f30895d = eVarD.f32272i;
                        aVar.f30898g = hs.a(context) / 2.0f;
                        BitmapDescriptor bitmapDescriptorCreateBitmapDescriptor2 = neVar.createBitmapDescriptor(aVar, 9);
                        eVarD.f32265b = bitmapDescriptorCreateBitmapDescriptor2;
                        if (bitmapDescriptorCreateBitmapDescriptor2.getBitmap(context) != null) {
                            LogUtil.c(str, "\u5b50\u70b9[" + dVar.a() + "]\u6587\u672c\u56fe\u7247\u521b\u5efa\u6210\u529f");
                        } else {
                            LogUtil.d(str, "\u5b50\u70b9[" + dVar.a() + "]\u6587\u672c\u56fe\u7247\u521b\u5efa\u5931\u8d25\uff01");
                        }
                    }
                    callback.callback(dVar);
                } else {
                    LogUtil.d(str, "\u5b50\u70b9[" + dVar.a() + "]icon\u4e0b\u8f7d\u5931\u8d25\uff01");
                }
            }
        }
    }
}
