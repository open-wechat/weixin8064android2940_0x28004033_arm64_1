package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.h;

/* loaded from: classes8.dex */
public enum FaceRecognizeType implements h {
    kFaceRecognizeType_WxPayOnly(1),
    kFaceRecognizeType_Both_WxPayMain(2),
    kFaceRecognizeType_WxBaseOnly(3),
    kFaceRecognizeType_Both_WxBaseMain(4);

    public static final int kFaceRecognizeType_Both_WxBaseMain_VALUE = 4;
    public static final int kFaceRecognizeType_Both_WxPayMain_VALUE = 2;
    public static final int kFaceRecognizeType_WxBaseOnly_VALUE = 3;
    public static final int kFaceRecognizeType_WxPayOnly_VALUE = 1;
    public final int value;

    FaceRecognizeType(int i16) {
        this.value = i16;
    }

    public static FaceRecognizeType forNumber(int i16) {
        if (i16 == 1) {
            return kFaceRecognizeType_WxPayOnly;
        }
        if (i16 == 2) {
            return kFaceRecognizeType_Both_WxPayMain;
        }
        if (i16 == 3) {
            return kFaceRecognizeType_WxBaseOnly;
        }
        if (i16 != 4) {
            return null;
        }
        return kFaceRecognizeType_Both_WxBaseMain;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static FaceRecognizeType valueOf(int i16) {
        return forNumber(i16);
    }
}
