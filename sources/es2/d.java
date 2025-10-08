package es2;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class d {

    /* renamed from: n, reason: collision with root package name */
    public static final Map f223667n;

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f223669p;

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f223670q;

    /* renamed from: r, reason: collision with root package name */
    public static final String f223671r;

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f223654a = {65536};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f223655b = {196608};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f223656c = {262144};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f223657d = {393216};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f223658e = {524288};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f223659f = {589824};

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f223660g = {655360};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f223661h = {131073, 131074};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f223662i = {131072, 131075, 131076, 2097171, 131081};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f223663j = {131072};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f223664k = {131073, 131074};

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f223665l = {131090, 131089};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f223666m = {5, 6, 7, 1, 2, 3};

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f223668o = {29, 30, 31, 34, 35, 36, 33, 32, 37};

    static {
        int[] iArr = {131072, 131073, 131074, 131075, 131076, 2097171, 131077, 131078, 131079, 131080};
        int[] iArr2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 17, 18, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 0};
        int[] iArr3 = {1, 2, 3, 4, 5, 6, 8, 19, 20, 21, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 7, 0};
        HashMap map = new HashMap();
        for (int i16 = 0; i16 < 10; i16++) {
            map.put(Integer.valueOf(iArr[i16]), Integer.valueOf(i16));
        }
        f223667n = Collections.unmodifiableMap(map);
        f223669p = new int[43];
        for (int i17 = 0; i17 < 43; i17++) {
            f223669p[iArr2[i17]] = i17;
        }
        f223670q = new int[27];
        for (int i18 = 0; i18 < 27; i18++) {
            f223670q[iArr3[i18]] = i18;
        }
        f223671r = vj0.b.D() + "fts/";
    }
}
