package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum FaceRecognizeResType implements h {
    kFaceRecognizeTypeRes_Non(0),
    kFaceRecognizeTypeRes_WxPay(1),
    kFaceRecognizeTypeRes_WxBase(2),
    kFaceRecognizeTypeRes_WxPayBaseAll(3);

    public static final int kFaceRecognizeTypeRes_Non_VALUE = 0;
    public static final int kFaceRecognizeTypeRes_WxBase_VALUE = 2;
    public static final int kFaceRecognizeTypeRes_WxPayBaseAll_VALUE = 3;
    public static final int kFaceRecognizeTypeRes_WxPay_VALUE = 1;
    public final int value;

    FaceRecognizeResType(int i16) {
        this.value = i16;
    }

    public static FaceRecognizeResType forNumber(int i16) {
        if (i16 == 0) {
            return kFaceRecognizeTypeRes_Non;
        }
        if (i16 == 1) {
            return kFaceRecognizeTypeRes_WxPay;
        }
        if (i16 == 2) {
            return kFaceRecognizeTypeRes_WxBase;
        }
        if (i16 != 3) {
            return null;
        }
        return kFaceRecognizeTypeRes_WxPayBaseAll;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static FaceRecognizeResType valueOf(int i16) {
        return forNumber(i16);
    }
}
