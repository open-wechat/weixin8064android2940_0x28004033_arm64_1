package com.tencent.liteav.videobase.common;

/* loaded from: classes13.dex */
public enum d {
    UNKNOWN(0),
    BASELINE(1),
    MAIN(2),
    HIGH(3),
    BASELINE_RPS(11),
    MAIN_RPS(12),
    HIGH_RPS(13);


    /* renamed from: h, reason: collision with root package name */
    private static final d[] f28264h = values();
    public final int mValue;

    d(int i16) {
        this.mValue = i16;
    }

    public static d a(int i16) {
        for (d dVar : f28264h) {
            if (dVar.mValue == i16) {
                return dVar;
            }
        }
        return UNKNOWN;
    }
}
