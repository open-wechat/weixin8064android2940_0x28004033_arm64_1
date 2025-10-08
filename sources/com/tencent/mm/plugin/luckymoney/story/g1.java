package com.tencent.mm.plugin.luckymoney.story;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public abstract class g1 {

    /* renamed from: a, reason: collision with root package name */
    public static String f137171a;

    /* renamed from: b, reason: collision with root package name */
    public static int f137172b;

    /* renamed from: c, reason: collision with root package name */
    public static final Set f137173c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public static int f137174d;

    /* renamed from: e, reason: collision with root package name */
    public static int f137175e;

    /* renamed from: f, reason: collision with root package name */
    public static int f137176f;

    /* renamed from: g, reason: collision with root package name */
    public static int f137177g;

    /* renamed from: h, reason: collision with root package name */
    public static String f137178h;

    /* renamed from: i, reason: collision with root package name */
    public static String f137179i;

    /* renamed from: j, reason: collision with root package name */
    public static long f137180j;

    /* renamed from: k, reason: collision with root package name */
    public static int f137181k;

    /* renamed from: l, reason: collision with root package name */
    public static int f137182l;

    /* renamed from: m, reason: collision with root package name */
    public static int f137183m;

    /* renamed from: n, reason: collision with root package name */
    public static int f137184n;

    public static void a(int i16) {
        if (x8.K0(f137179i) || x8.K0(f137178h)) {
            return;
        }
        long jElapsedRealtime = (SystemClock.elapsedRealtime() / 1000) - f137180j;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(i16);
        String str = f137171a;
        Integer numValueOf2 = Integer.valueOf(f137172b);
        Set set = f137173c;
        g0Var.c(18994, numValueOf, str, 0, numValueOf2, Integer.valueOf(((HashSet) set).size()), Integer.valueOf(f137174d), Integer.valueOf(f137175e), Integer.valueOf(f137176f), Integer.valueOf(f137177g), f137178h, f137179i, Long.valueOf(jElapsedRealtime), Integer.valueOf(f137181k), Integer.valueOf(f137182l), Integer.valueOf(f137183m), Integer.valueOf(f137184n));
        f137171a = null;
        f137172b = 0;
        ((HashSet) set).clear();
        f137174d = 0;
        f137175e = 0;
        f137176f = 0;
        f137177g = 0;
        f137179i = null;
        f137180j = 0L;
        f137181k = 0;
        f137182l = 0;
        f137183m = 0;
        f137184n = 0;
        f137178h = null;
    }
}
