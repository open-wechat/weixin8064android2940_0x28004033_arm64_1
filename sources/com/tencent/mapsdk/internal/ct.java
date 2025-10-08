package com.tencent.mapsdk.internal;

import java.io.Serializable;

/* loaded from: classes6.dex */
public final class ct implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final int f30598a = 29;

    /* renamed from: b, reason: collision with root package name */
    public static final int f30599b = 1;

    /* renamed from: c, reason: collision with root package name */
    public static final int f30600c = 8;

    /* renamed from: e, reason: collision with root package name */
    static final /* synthetic */ boolean f30602e = true;

    /* renamed from: g, reason: collision with root package name */
    private int f30604g;

    /* renamed from: h, reason: collision with root package name */
    private String f30605h;

    /* renamed from: f, reason: collision with root package name */
    private static ct[] f30603f = new ct[28];

    /* renamed from: d, reason: collision with root package name */
    public static final ct f30601d = new ct("REQ_CONFIG");

    private ct(String str) {
        new String();
        this.f30605h = str;
        this.f30604g = 29;
        f30603f[26] = this;
    }

    private static ct a(int i16) {
        int i17 = 0;
        while (true) {
            ct[] ctVarArr = f30603f;
            if (i17 >= ctVarArr.length) {
                if (f30602e) {
                    return null;
                }
                throw new AssertionError();
            }
            ct ctVar = ctVarArr[i17];
            if (ctVar.f30604g == i16) {
                return ctVar;
            }
            i17++;
        }
    }

    public final String toString() {
        return this.f30605h;
    }

    private static ct a(String str) {
        int i16 = 0;
        while (true) {
            ct[] ctVarArr = f30603f;
            if (i16 < ctVarArr.length) {
                if (ctVarArr[i16].toString().equals(str)) {
                    return f30603f[i16];
                }
                i16++;
            } else {
                if (f30602e) {
                    return null;
                }
                throw new AssertionError();
            }
        }
    }

    private int a() {
        return this.f30604g;
    }
}
