package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.h;

/* loaded from: classes8.dex */
public enum FaceDataType implements h {
    kFaceDataType_3D(1),
    kFaceDataType_2D_Video(2);

    public static final int kFaceDataType_2D_Video_VALUE = 2;
    public static final int kFaceDataType_3D_VALUE = 1;
    public final int value;

    FaceDataType(int i16) {
        this.value = i16;
    }

    public static FaceDataType forNumber(int i16) {
        if (i16 == 1) {
            return kFaceDataType_3D;
        }
        if (i16 != 2) {
            return null;
        }
        return kFaceDataType_2D_Video;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static FaceDataType valueOf(int i16) {
        return forNumber(i16);
    }
}
