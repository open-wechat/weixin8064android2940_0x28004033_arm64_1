package com.tencent.mapsdk.internal;

import java.io.Serializable;

/* loaded from: classes6.dex */
public final class cu implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final int f30606b = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final int f30608d = 1;

    /* renamed from: f, reason: collision with root package name */
    public static final int f30610f = 2;

    /* renamed from: h, reason: collision with root package name */
    public static final int f30612h = 3;

    /* renamed from: j, reason: collision with root package name */
    static final /* synthetic */ boolean f30614j = true;

    /* renamed from: a, reason: collision with root package name */
    public int f30616a;

    /* renamed from: l, reason: collision with root package name */
    private String f30617l;

    /* renamed from: k, reason: collision with root package name */
    private static cu[] f30615k = new cu[4];

    /* renamed from: c, reason: collision with root package name */
    public static final cu f30607c = new cu(0, 0, "DT_NORMAL");

    /* renamed from: e, reason: collision with root package name */
    public static final cu f30609e = new cu(1, 1, "DT_ONLY_LINK");

    /* renamed from: g, reason: collision with root package name */
    public static final cu f30611g = new cu(2, 2, "DT_ONLY_STATUS");

    /* renamed from: i, reason: collision with root package name */
    public static final cu f30613i = new cu(3, 3, "DT_LINK_AND_STATUS");

    private cu(int i16, int i17, String str) {
        new String();
        this.f30617l = str;
        this.f30616a = i17;
        f30615k[i16] = this;
    }

    private static cu a(int i16) {
        int i17 = 0;
        while (true) {
            cu[] cuVarArr = f30615k;
            if (i17 >= cuVarArr.length) {
                if (f30614j) {
                    return null;
                }
                throw new AssertionError();
            }
            cu cuVar = cuVarArr[i17];
            if (cuVar.f30616a == i16) {
                return cuVar;
            }
            i17++;
        }
    }

    public final String toString() {
        return this.f30617l;
    }

    private static cu a(String str) {
        int i16 = 0;
        while (true) {
            cu[] cuVarArr = f30615k;
            if (i16 < cuVarArr.length) {
                if (cuVarArr[i16].toString().equals(str)) {
                    return f30615k[i16];
                }
                i16++;
            } else {
                if (f30614j) {
                    return null;
                }
                throw new AssertionError();
            }
        }
    }

    private int a() {
        return this.f30616a;
    }
}
