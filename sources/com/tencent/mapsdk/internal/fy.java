package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.tools.Util;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes11.dex */
public final class fy {

    /* renamed from: a, reason: collision with root package name */
    public static final int f30938a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final int f30939b = 1;

    /* renamed from: c, reason: collision with root package name */
    public static final int f30940c = 2;

    /* renamed from: d, reason: collision with root package name */
    public static final int f30941d = 3;

    /* renamed from: e, reason: collision with root package name */
    public static final int f30942e = 9;

    /* renamed from: f, reason: collision with root package name */
    public static final int f30943f = -1;

    /* renamed from: g, reason: collision with root package name */
    public static final float f30944g = 200.0f;

    /* renamed from: h, reason: collision with root package name */
    public static final float f30945h = 60.0f;

    /* renamed from: i, reason: collision with root package name */
    public static final String f30946i = "color_texture_flat_style.png";

    /* renamed from: j, reason: collision with root package name */
    public static final String f30947j = "color_point_texture.png";

    /* renamed from: k, reason: collision with root package name */
    public static final String f30948k = "color_texture_line_v2.png";
    public boolean O;

    /* renamed from: l, reason: collision with root package name */
    public ArrayList<GeoPoint> f30950l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList<GeoPoint> f30951m;

    /* renamed from: n, reason: collision with root package name */
    public int[] f30952n;

    /* renamed from: o, reason: collision with root package name */
    public int[] f30953o;

    /* renamed from: p, reason: collision with root package name */
    public String[] f30954p;

    /* renamed from: q, reason: collision with root package name */
    public int[] f30955q;

    /* renamed from: r, reason: collision with root package name */
    public int[] f30956r;

    /* renamed from: s, reason: collision with root package name */
    public int[] f30957s;

    /* renamed from: t, reason: collision with root package name */
    public int[] f30958t;

    /* renamed from: u, reason: collision with root package name */
    public float f30959u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f30960v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f30961w;

    /* renamed from: x, reason: collision with root package name */
    public float f30962x = 9.0f;

    /* renamed from: y, reason: collision with root package name */
    public String f30963y = "";

    /* renamed from: z, reason: collision with root package name */
    public boolean f30964z = true;
    public float A = 1.0f;
    public boolean B = true;
    public int C = 0;
    public boolean D = false;
    public boolean E = false;
    public Rect F = new Rect();
    public int G = 0;
    public String H = "";
    public float I = -1.0f;

    /* renamed from: J, reason: collision with root package name */
    public int f30949J = -1;
    public int K = -15248742;
    public List<Integer> L = null;
    public int M = 2;
    public int N = -7829368;

    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final int f30965a = 0;

        /* renamed from: b, reason: collision with root package name */
        public static final int f30966b = 1;

        /* renamed from: c, reason: collision with root package name */
        public static final int f30967c = 2;

        /* renamed from: d, reason: collision with root package name */
        public static final int f30968d = 3;

        /* renamed from: e, reason: collision with root package name */
        public static final int f30969e = 4;

        /* renamed from: f, reason: collision with root package name */
        public static final int f30970f = 5;

        /* renamed from: g, reason: collision with root package name */
        public static final int f30971g = 6;

        /* renamed from: h, reason: collision with root package name */
        public static final int f30972h = 7;

        /* renamed from: i, reason: collision with root package name */
        public static final int f30973i = 8;

        /* renamed from: j, reason: collision with root package name */
        public static final int f30974j = 9;

        /* renamed from: k, reason: collision with root package name */
        public static final int f30975k = 33;

        /* renamed from: l, reason: collision with root package name */
        public static final int f30976l = 19;

        /* renamed from: m, reason: collision with root package name */
        public static final int f30977m = 20;
    }

    public class b {

        /* renamed from: a, reason: collision with root package name */
        public int f30978a;

        /* renamed from: b, reason: collision with root package name */
        public int f30979b;

        public b(int i16, int i17) {
            this.f30979b = i16;
            this.f30978a = i17;
        }

        public final boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            b bVar = (b) obj;
            return bVar.f30978a == this.f30978a && bVar.f30979b == this.f30979b;
        }
    }

    private fy b(String str) {
        this.f30963y = str;
        return this;
    }

    private fy c(float f16) {
        this.f30962x = f16;
        return this;
    }

    private fy d(float f16) {
        this.f30959u = f16;
        return this;
    }

    private fy e(boolean z16) {
        this.E = z16;
        return this;
    }

    private int f() {
        return this.M;
    }

    public final fy a(List<GeoPoint> list) {
        if (list == null || list.size() < 2) {
            LogUtil.c("\u53c2\u6570points\u4e0d\u80fd\u5c0f\u4e8e2!");
            return this;
        }
        ArrayList<GeoPoint> arrayList = new ArrayList<>(list.size());
        this.f30951m = arrayList;
        arrayList.addAll(list);
        if (this.f30951m.size() < 2) {
            LogUtil.c("\u53c2\u6570points\u5b58\u5728null\u503c");
            return this;
        }
        ArrayList<GeoPoint> arrayList2 = new ArrayList<>(list.size());
        this.f30950l = arrayList2;
        arrayList2.addAll(this.f30951m);
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fy.class == obj.getClass()) {
            fy fyVar = (fy) obj;
            if (Float.compare(fyVar.f30959u, this.f30959u) == 0 && this.f30960v == fyVar.f30960v && this.f30961w == fyVar.f30961w && Float.compare(fyVar.f30962x, this.f30962x) == 0 && this.f30964z == fyVar.f30964z && Float.compare(fyVar.A, this.A) == 0 && this.B == fyVar.B && this.C == fyVar.C && this.D == fyVar.D && this.E == fyVar.E && this.G == fyVar.G && Float.compare(fyVar.I, this.I) == 0 && this.f30949J == fyVar.f30949J && this.K == fyVar.K && this.M == fyVar.M && this.N == fyVar.N && this.O == fyVar.O && Util.equals(this.f30950l, fyVar.f30950l) && Util.equals(this.f30951m, fyVar.f30951m) && Arrays.equals(this.f30952n, fyVar.f30952n) && Arrays.equals(this.f30953o, fyVar.f30953o) && Arrays.equals(this.f30954p, fyVar.f30954p) && Arrays.equals(this.f30955q, fyVar.f30955q) && Arrays.equals(this.f30956r, fyVar.f30956r) && Arrays.equals(this.f30957s, fyVar.f30957s) && Arrays.equals(this.f30958t, fyVar.f30958t) && Util.equals(this.f30963y, fyVar.f30963y) && Util.equals(this.F, fyVar.F) && Util.equals(this.H, fyVar.H) && Util.equals(this.L, fyVar.L)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((((((((((Util.hash(this.f30950l, this.f30951m, Float.valueOf(this.f30959u), Boolean.valueOf(this.f30960v), Boolean.valueOf(this.f30961w), Float.valueOf(this.f30962x), this.f30963y, Boolean.valueOf(this.f30964z), Float.valueOf(this.A), Boolean.valueOf(this.B), Integer.valueOf(this.C), Boolean.valueOf(this.D), Boolean.valueOf(this.E), this.F, Integer.valueOf(this.G), this.H, Float.valueOf(this.I), Integer.valueOf(this.f30949J), Integer.valueOf(this.K), this.L, Integer.valueOf(this.M), Integer.valueOf(this.N), Boolean.valueOf(this.O)) * 31) + Arrays.hashCode(this.f30952n)) * 31) + Arrays.hashCode(this.f30953o)) * 31) + Arrays.hashCode(this.f30954p)) * 31) + Arrays.hashCode(this.f30955q)) * 31) + Arrays.hashCode(this.f30956r)) * 31) + Arrays.hashCode(this.f30957s)) * 31) + Arrays.hashCode(this.f30958t);
    }

    @Deprecated
    private void b(float f16) {
        this.A = f16;
    }

    private fy c(boolean z16) {
        this.B = z16;
        return this;
    }

    private fy d(boolean z16) {
        this.D = z16;
        return this;
    }

    private fy e(float f16) {
        this.I = f16;
        return this;
    }

    private int c() {
        return this.C;
    }

    private fy d(int[] iArr) {
        if (iArr != null && iArr.length > 0) {
            this.f30953o = iArr;
            return this;
        }
        LogUtil.c("\u53c2\u6570endNums\u4e0d\u80fd\u4e3a\u7a7a!");
        return this;
    }

    private float e() {
        return this.I;
    }

    public final fy b(int[] iArr) {
        if (iArr != null && iArr.length > 0) {
            if (!this.f30960v) {
                this.f30956r = iArr;
                return this;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.N));
            for (int i16 = 0; i16 < iArr.length; i16++) {
                if (!arrayList.contains(Integer.valueOf(iArr[i16]))) {
                    arrayList.add(Integer.valueOf(iArr[i16]));
                }
                iArr[i16] = arrayList.indexOf(Integer.valueOf(iArr[i16]));
            }
            this.f30956r = iArr;
            int size = arrayList.size();
            this.f30957s = new int[size];
            for (int i17 = 0; i17 < size; i17++) {
                this.f30957s[i17] = ((Integer) arrayList.get(i17)).intValue();
            }
            return this;
        }
        LogUtil.c("\u53c2\u6570colors\u4e0d\u80fd\u4e3a\u7a7a!");
        return this;
    }

    private fy c(int i16) {
        this.G = i16;
        return this;
    }

    private fy c(String str) {
        this.H = str;
        return this;
    }

    private fy c(int[] iArr) {
        if (iArr != null && iArr.length > 0) {
            this.f30952n = iArr;
            return this;
        }
        LogUtil.c("\u53c2\u6570startNums\u4e0d\u80fd\u4e3a\u7a7a!");
        return this;
    }

    private int[] d() {
        return new int[]{this.f30949J, this.K};
    }

    private void d(int i16) {
        this.M = i16;
    }

    public final fy a(int[] iArr) {
        if (iArr != null && iArr.length > 0) {
            this.f30955q = iArr;
            return this;
        }
        LogUtil.c("\u53c2\u6570startIndexes\u4e0d\u80fd\u4e3a\u7a7a!");
        return this;
    }

    private fy a(int i16) {
        this.N = i16;
        return this;
    }

    @Deprecated
    private void a(String str) {
        this.f30963y = str;
    }

    @Deprecated
    private void a(boolean z16) {
        this.f30964z = z16;
    }

    private fy a(float f16) {
        this.A = f16;
        return this;
    }

    public final fy a(int[] iArr, int[] iArr2) {
        if (iArr != null && iArr.length > 0 && iArr2 != null && iArr2.length > 0) {
            if (!this.f30960v) {
                this.f30956r = iArr;
                return this;
            }
            if (iArr2.length < iArr.length) {
                int[] iArr3 = new int[iArr.length];
                for (int i16 = 0; i16 < iArr.length; i16++) {
                    if (i16 < iArr2.length) {
                        iArr3[i16] = iArr2[i16];
                    } else {
                        iArr3[i16] = iArr2[iArr2.length - 1];
                    }
                }
                iArr2 = iArr3;
            }
            ArrayList arrayList = new ArrayList();
            int i17 = this.N;
            arrayList.add(new b(i17, i17));
            this.f30956r = new int[iArr.length];
            for (int i18 = 0; i18 < iArr.length; i18++) {
                b bVar = new b(iArr[i18], iArr2[i18]);
                if (!arrayList.contains(bVar)) {
                    arrayList.add(bVar);
                }
                this.f30956r[i18] = arrayList.indexOf(bVar);
            }
            int size = arrayList.size();
            this.f30957s = new int[size];
            this.f30958t = new int[size];
            for (int i19 = 0; i19 < size; i19++) {
                this.f30957s[i19] = ((b) arrayList.get(i19)).f30979b;
                this.f30958t[i19] = ((b) arrayList.get(i19)).f30978a;
            }
            return this;
        }
        LogUtil.c("\u53c2\u6570colors \u3001borderColors\u4e3a\u7a7a\uff0c\u6216\u8005\u4e24\u8005\u957f\u5ea6\u4e0d\u540c");
        return this;
    }

    private fy b() {
        this.f30960v = true;
        return this;
    }

    private fy b(boolean z16) {
        this.f30961w = z16;
        return this;
    }

    private fy b(int i16) {
        this.C = i16;
        return this;
    }

    public final fy b(List<Integer> list) {
        if (list != null && list.size() % 2 != 0) {
            list.add(list.get(list.size() - 1));
        }
        this.L = list;
        return this;
    }

    private fy a(String[] strArr) {
        if (strArr != null && strArr.length > 0) {
            this.f30954p = strArr;
            return this;
        }
        LogUtil.c("\u53c2\u6570roadNames\u4e0d\u80fd\u4e3a\u7a7a!");
        return this;
    }

    private fy a(int i16, int i17) {
        this.f30949J = i16;
        this.K = i17;
        return this;
    }

    public final boolean a() {
        ArrayList<GeoPoint> arrayList = this.f30951m;
        if (arrayList != null && arrayList.size() >= 2) {
            int[] iArr = this.f30955q;
            if (iArr != null && iArr.length > 0) {
                int[] iArr2 = this.f30956r;
                if (iArr2 != null && iArr2.length > 0) {
                    return true;
                }
                LogUtil.c("\u53c2\u6570colors\u4e0d\u80fd\u4e3a\u7a7a!");
                return false;
            }
            LogUtil.c("\u53c2\u6570startIndexes\u4e0d\u80fd\u4e3a\u7a7a!");
            return false;
        }
        LogUtil.c("LineOptions\u4e2d\u70b9\u7684\u4e2a\u6570\u4e0d\u80fd\u5c0f\u4e8e2");
        return false;
    }
}
