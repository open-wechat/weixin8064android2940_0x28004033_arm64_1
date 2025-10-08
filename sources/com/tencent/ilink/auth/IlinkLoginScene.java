package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum IlinkLoginScene implements h {
    kIlinkLoginSceneNone(0),
    kIlinkLoginSceneFace(1),
    kIlinkLoginSceneQrCode(2),
    kIlinkLoginSceneThirdApp(5),
    kIlinkLoginSceneOAuth(6),
    kIlinkLoginSceneVisitor(7);

    public static final int kIlinkLoginSceneFace_VALUE = 1;
    public static final int kIlinkLoginSceneNone_VALUE = 0;
    public static final int kIlinkLoginSceneOAuth_VALUE = 6;
    public static final int kIlinkLoginSceneQrCode_VALUE = 2;
    public static final int kIlinkLoginSceneThirdApp_VALUE = 5;
    public static final int kIlinkLoginSceneVisitor_VALUE = 7;
    public final int value;

    IlinkLoginScene(int i16) {
        this.value = i16;
    }

    public static IlinkLoginScene forNumber(int i16) {
        if (i16 == 0) {
            return kIlinkLoginSceneNone;
        }
        if (i16 == 1) {
            return kIlinkLoginSceneFace;
        }
        if (i16 == 2) {
            return kIlinkLoginSceneQrCode;
        }
        if (i16 == 5) {
            return kIlinkLoginSceneThirdApp;
        }
        if (i16 == 6) {
            return kIlinkLoginSceneOAuth;
        }
        if (i16 != 7) {
            return null;
        }
        return kIlinkLoginSceneVisitor;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkLoginScene valueOf(int i16) {
        return forNumber(i16);
    }
}
