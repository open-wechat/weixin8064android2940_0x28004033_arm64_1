package com.tencent.mapsdk.internal;

import java.io.Serializable;

/* loaded from: classes6.dex */
public final class cv implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final int f30618a = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final int f30620c = 1;

    /* renamed from: e, reason: collision with root package name */
    public static final int f30622e = 2;

    /* renamed from: g, reason: collision with root package name */
    public static final int f30624g = 3;

    /* renamed from: i, reason: collision with root package name */
    public static final int f30626i = 4;

    /* renamed from: k, reason: collision with root package name */
    public static final int f30628k = 5;

    /* renamed from: m, reason: collision with root package name */
    public static final int f30630m = 6;

    /* renamed from: o, reason: collision with root package name */
    public static final int f30632o = 7;

    /* renamed from: q, reason: collision with root package name */
    static final /* synthetic */ boolean f30634q = true;

    /* renamed from: s, reason: collision with root package name */
    private int f30636s;

    /* renamed from: t, reason: collision with root package name */
    private String f30637t;

    /* renamed from: r, reason: collision with root package name */
    private static cv[] f30635r = new cv[8];

    /* renamed from: b, reason: collision with root package name */
    public static final cv f30619b = new cv(0, 0, "RST_SUCC");

    /* renamed from: d, reason: collision with root package name */
    public static final cv f30621d = new cv(1, 1, "RST_DECODE_FAIL");

    /* renamed from: f, reason: collision with root package name */
    public static final cv f30623f = new cv(2, 2, "RST_SYS_ERR");

    /* renamed from: h, reason: collision with root package name */
    public static final cv f30625h = new cv(3, 3, "RST_INVALID_USER");

    /* renamed from: j, reason: collision with root package name */
    public static final cv f30627j = new cv(4, 4, "RST_USE_INVALID_KEY");

    /* renamed from: l, reason: collision with root package name */
    public static final cv f30629l = new cv(5, 5, "RST_INVALID_UIN");

    /* renamed from: n, reason: collision with root package name */
    public static final cv f30631n = new cv(6, 6, "RST_INVALID_CMD");

    /* renamed from: p, reason: collision with root package name */
    public static final cv f30633p = new cv(7, 7, "RST_PACKAGE_ERR");

    private cv(int i16, int i17, String str) {
        new String();
        this.f30637t = str;
        this.f30636s = i17;
        f30635r[i16] = this;
    }

    private static cv a(int i16) {
        int i17 = 0;
        while (true) {
            cv[] cvVarArr = f30635r;
            if (i17 >= cvVarArr.length) {
                if (f30634q) {
                    return null;
                }
                throw new AssertionError();
            }
            cv cvVar = cvVarArr[i17];
            if (cvVar.f30636s == i16) {
                return cvVar;
            }
            i17++;
        }
    }

    public final String toString() {
        return this.f30637t;
    }

    private static cv a(String str) {
        int i16 = 0;
        while (true) {
            cv[] cvVarArr = f30635r;
            if (i16 < cvVarArr.length) {
                if (cvVarArr[i16].toString().equals(str)) {
                    return f30635r[i16];
                }
                i16++;
            } else {
                if (f30634q) {
                    return null;
                }
                throw new AssertionError();
            }
        }
    }

    private int a() {
        return this.f30636s;
    }
}
