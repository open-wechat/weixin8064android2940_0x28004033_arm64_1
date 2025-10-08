package com.tencent.mapsdk.internal;

import android.util.Pair;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.mapsdk.internal.cc;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import java.util.Objects;

/* loaded from: classes11.dex */
public class ri extends JsonComposer implements cc {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "project_id")
    String f32593a;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "min_level")
    int f32594b;

    /* renamed from: c, reason: collision with root package name */
    @Json(name = "max_level")
    int f32595c;

    /* renamed from: d, reason: collision with root package name */
    @Json(name = "marker_width")
    int f32596d;

    /* renamed from: e, reason: collision with root package name */
    @Json(name = "marker_height")
    int f32597e;

    /* renamed from: f, reason: collision with root package name */
    @Json(name = "day_pic_url")
    String f32598f;

    /* renamed from: g, reason: collision with root package name */
    @Json(name = "offline_time")
    String f32599g;

    /* renamed from: h, reason: collision with root package name */
    @Json(name = "online_time")
    String f32600h;

    /* renamed from: i, reason: collision with root package name */
    @Json(name = "latitude")
    private double f32601i;

    /* renamed from: j, reason: collision with root package name */
    @Json(name = "longitude")
    private double f32602j;

    /* renamed from: k, reason: collision with root package name */
    @Json(name = "marker_anchor_x")
    private float f32603k;

    /* renamed from: l, reason: collision with root package name */
    @Json(name = "marker_anchor_y")
    private float f32604l;

    /* renamed from: m, reason: collision with root package name */
    @Json(name = "night_pic_url")
    private String f32605m;

    /* renamed from: n, reason: collision with root package name */
    @Json(name = "rank")
    private int f32606n;

    /* renamed from: o, reason: collision with root package name */
    @Json(ignore = true)
    private cc.a f32607o = cc.a.IDLE;

    /* renamed from: p, reason: collision with root package name */
    @Json(ignore = true)
    private BitmapDescriptor f32608p;

    /* renamed from: q, reason: collision with root package name */
    @Json(ignore = true)
    private BitmapDescriptor f32609q;

    /* renamed from: com.tencent.mapsdk.internal.ri$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32610a;

        static {
            int[] iArr = new int[cc.a.values().length];
            f32610a = iArr;
            try {
                iArr[cc.a.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32610a[cc.a.PREPARING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32610a[cc.a.WILL_ADD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32610a[cc.a.WILL_UPDATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32610a[cc.a.WILL_REMOVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32610a[cc.a.ADD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f32610a[cc.a.SHOWING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f32610a[cc.a.REMOVE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.cc
    public final String a() {
        return this.f32593a;
    }

    @Override // com.tencent.mapsdk.internal.cc
    public final LatLng b() {
        return new LatLng(this.f32601i, this.f32602j);
    }

    @Override // com.tencent.mapsdk.internal.cc
    public final int c() {
        return this.f32606n;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(cc ccVar) {
        cc ccVar2 = ccVar;
        if (this.f32593a == null) {
            this.f32593a = "";
        }
        return this.f32593a.compareTo(ccVar2.a());
    }

    @Override // com.tencent.mapsdk.internal.cc
    public final ge d() {
        return ge.a(this.f32594b, this.f32595c);
    }

    @Override // com.tencent.mapsdk.internal.cc
    public final Pair<Integer, Integer> e() {
        return new Pair<>(Integer.valueOf(this.f32596d), Integer.valueOf(this.f32597e));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ri riVar = (ri) obj;
            if (Double.compare(riVar.f32601i, this.f32601i) == 0 && Double.compare(riVar.f32602j, this.f32602j) == 0 && this.f32594b == riVar.f32594b && this.f32595c == riVar.f32595c && this.f32596d == riVar.f32596d && this.f32597e == riVar.f32597e && Float.compare(riVar.f32603k, this.f32603k) == 0 && Float.compare(riVar.f32604l, this.f32604l) == 0 && this.f32606n == riVar.f32606n && Objects.equals(this.f32593a, riVar.f32593a) && Objects.equals(this.f32598f, riVar.f32598f) && Objects.equals(this.f32605m, riVar.f32605m) && Objects.equals(this.f32599g, riVar.f32599g) && Objects.equals(this.f32600h, riVar.f32600h)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.cc
    public final Pair<Float, Float> f() {
        return new Pair<>(Float.valueOf(this.f32603k), Float.valueOf(this.f32604l));
    }

    @Override // com.tencent.mapsdk.internal.cc
    public final cc.a g() {
        return this.f32607o;
    }

    public int hashCode() {
        return Objects.hash(this.f32593a, Double.valueOf(this.f32601i), Double.valueOf(this.f32602j), Integer.valueOf(this.f32594b), Integer.valueOf(this.f32595c), Integer.valueOf(this.f32596d), Integer.valueOf(this.f32597e), Float.valueOf(this.f32603k), Float.valueOf(this.f32604l), this.f32598f, this.f32605m, this.f32599g, this.f32600h, Integer.valueOf(this.f32606n));
    }

    public String toString() {
        return "PromoteImageImpl{id='" + this.f32593a + "', latitude=" + this.f32601i + ", longitude=" + this.f32602j + ", minLevel=" + this.f32594b + ", maxLevel=" + this.f32595c + ", width=" + this.f32596d + ", height=" + this.f32597e + ", anchorX=" + this.f32603k + ", anchorY=" + this.f32604l + ", dayPicUrl='" + this.f32598f + "', nightPicUrl='" + this.f32605m + "', offlineTime='" + this.f32599g + "', onlineTime='" + this.f32600h + "', rank=" + this.f32606n + ", thisImageStatus=" + this.f32607o + '}';
    }

    @Override // com.tencent.mapsdk.internal.cc
    public final String a(boolean z16) {
        return z16 ? "" : this.f32598f;
    }

    @Override // com.tencent.mapsdk.internal.cc
    public final BitmapDescriptor b(boolean z16) {
        return z16 ? this.f32609q : this.f32608p;
    }

    @Override // com.tencent.mapsdk.internal.cc
    public final boolean a(int i16, int i17) {
        int i18;
        int i19;
        int i26;
        int i27;
        return b().latitude != 0.0d && b().longitude != 0.0d && Integer.parseInt(this.f32599g) >= Integer.parseInt(this.f32600h) && !hr.a(this.f32593a) && !hr.a(this.f32598f) && (i18 = this.f32596d) > 0 && (i19 = this.f32597e) > 0 && i18 <= 32 && i19 <= 32 && i18 % 4 == 0 && i19 % 4 == 0 && (i26 = this.f32594b) <= (i27 = this.f32595c) && i27 <= i17 && i26 >= i16;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0077  */
    @Override // com.tencent.mapsdk.internal.cc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(com.tencent.mapsdk.internal.cc.a r4) {
        /*
            r3 = this;
            com.tencent.mapsdk.internal.cc$a r0 = r3.f32607o
            if (r0 == r4) goto L77
            int[] r0 = com.tencent.mapsdk.internal.ri.AnonymousClass1.f32610a
            int r1 = r4.ordinal()
            r0 = r0[r1]
            r1 = 0
            switch(r0) {
                case 1: goto L6c;
                case 2: goto L5d;
                case 3: goto L52;
                case 4: goto L43;
                case 5: goto L38;
                case 6: goto L29;
                case 7: goto L1a;
                case 8: goto L12;
                default: goto L10;
            }
        L10:
            goto L77
        L12:
            com.tencent.mapsdk.internal.cc$a r0 = r3.f32607o
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.WILL_REMOVE
            if (r0 == r2) goto L77
            goto L78
        L1a:
            com.tencent.mapsdk.internal.cc$a r0 = r3.f32607o
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.ADD
            if (r0 == r2) goto L77
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.WILL_ADD
            if (r0 == r2) goto L77
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.WILL_UPDATE
            if (r0 == r2) goto L77
            goto L78
        L29:
            com.tencent.mapsdk.internal.cc$a r0 = r3.f32607o
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.WILL_ADD
            if (r0 == r2) goto L77
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.WILL_UPDATE
            if (r0 == r2) goto L77
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.SHOWING
            if (r0 == r2) goto L77
            goto L78
        L38:
            com.tencent.mapsdk.internal.cc$a r0 = r3.f32607o
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.ADD
            if (r0 == r2) goto L77
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.SHOWING
            if (r0 == r2) goto L77
            goto L78
        L43:
            com.tencent.mapsdk.internal.cc$a r0 = r3.f32607o
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.ADD
            if (r0 == r2) goto L77
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.PREPARING
            if (r0 == r2) goto L77
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.SHOWING
            if (r0 == r2) goto L77
            goto L78
        L52:
            com.tencent.mapsdk.internal.cc$a r0 = r3.f32607o
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.IDLE
            if (r0 == r2) goto L77
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.PREPARING
            if (r0 == r2) goto L77
            goto L78
        L5d:
            com.tencent.mapsdk.internal.cc$a r0 = r3.f32607o
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.IDLE
            if (r0 == r2) goto L77
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.WILL_ADD
            if (r0 == r2) goto L77
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.WILL_UPDATE
            if (r0 == r2) goto L77
            goto L78
        L6c:
            com.tencent.mapsdk.internal.cc$a r0 = r3.f32607o
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.REMOVE
            if (r0 == r2) goto L77
            com.tencent.mapsdk.internal.cc$a r2 = com.tencent.mapsdk.internal.cc.a.PREPARING
            if (r0 == r2) goto L77
            goto L78
        L77:
            r1 = 1
        L78:
            if (r1 == 0) goto L7d
            r3.f32607o = r4
            goto L9f
        L7d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "setStatus ["
            r0.<init>(r2)
            com.tencent.mapsdk.internal.cc$a r2 = r3.f32607o
            r0.append(r2)
            java.lang.String r2 = "] => ["
            r0.append(r2)
            r0.append(r4)
            java.lang.String r4 = "] fail."
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "PromoteImage"
            com.tencent.mapsdk.core.utils.log.LogUtil.e(r0, r4)
        L9f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.ri.a(com.tencent.mapsdk.internal.cc$a):boolean");
    }

    @Override // com.tencent.mapsdk.internal.cc
    public final void a(BitmapDescriptor bitmapDescriptor, boolean z16) {
        if (z16) {
            this.f32609q = bitmapDescriptor;
        } else {
            this.f32608p = bitmapDescriptor;
        }
    }

    private int a(cc ccVar) {
        if (this.f32593a == null) {
            this.f32593a = "";
        }
        return this.f32593a.compareTo(ccVar.a());
    }
}
