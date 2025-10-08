package com.tencent.liteav.base.util;

/* loaded from: classes13.dex */
public enum k {
    NORMAL(0),
    ROTATION_90(90),
    ROTATION_180(180),
    ROTATION_270(270);


    /* renamed from: e, reason: collision with root package name */
    private static final k[] f27977e = values();
    public final int mValue;

    k(int i16) {
        this.mValue = i16;
    }

    public static k a(int i16) {
        for (k kVar : f27977e) {
            if (kVar.mValue == i16) {
                return kVar;
            }
        }
        return NORMAL;
    }

    public static boolean b(int i16) {
        return i16 == 0 || i16 == 90 || i16 == 180 || i16 == 270;
    }

    public static int a(k kVar) {
        if (kVar != null) {
            return kVar.mValue;
        }
        return NORMAL.mValue;
    }
}
