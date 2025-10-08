package com.tencent.liteav.videobase.common;

/* loaded from: classes13.dex */
public enum CodecType {
    UNKNOWN(-1),
    H264(0),
    H265(1),
    VP8(2),
    KAV1(3);


    /* renamed from: f, reason: collision with root package name */
    private static final CodecType[] f28237f = values();
    public final int mValue;

    CodecType(int i16) {
        this.mValue = i16;
    }

    public static CodecType a(int i16) {
        for (CodecType codecType : f28237f) {
            if (i16 == codecType.mValue) {
                return codecType;
            }
        }
        return H264;
    }
}
