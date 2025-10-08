package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum IlinkLoginType implements h {
    kIlinkLoginTypeNone(0),
    kIlinkLoginTypeAuto(1),
    kIlinkLoginTypeFace(2),
    kIlinkLoginTypeQrCode(3),
    kIlinkLoginTypeOAuth(4),
    kIlinkLoginTypeThirdApp(5),
    kIlinkLoginTypeVisitor(6),
    kIlinkLoginTypeIEGGOAuth(7),
    kIlinkLoginTypeCustomAuth(8);

    public static final int kIlinkLoginTypeAuto_VALUE = 1;
    public static final int kIlinkLoginTypeCustomAuth_VALUE = 8;
    public static final int kIlinkLoginTypeFace_VALUE = 2;
    public static final int kIlinkLoginTypeIEGGOAuth_VALUE = 7;
    public static final int kIlinkLoginTypeNone_VALUE = 0;
    public static final int kIlinkLoginTypeOAuth_VALUE = 4;
    public static final int kIlinkLoginTypeQrCode_VALUE = 3;
    public static final int kIlinkLoginTypeThirdApp_VALUE = 5;
    public static final int kIlinkLoginTypeVisitor_VALUE = 6;
    public final int value;

    IlinkLoginType(int i16) {
        this.value = i16;
    }

    public static IlinkLoginType forNumber(int i16) {
        switch (i16) {
            case 0:
                return kIlinkLoginTypeNone;
            case 1:
                return kIlinkLoginTypeAuto;
            case 2:
                return kIlinkLoginTypeFace;
            case 3:
                return kIlinkLoginTypeQrCode;
            case 4:
                return kIlinkLoginTypeOAuth;
            case 5:
                return kIlinkLoginTypeThirdApp;
            case 6:
                return kIlinkLoginTypeVisitor;
            case 7:
                return kIlinkLoginTypeIEGGOAuth;
            case 8:
                return kIlinkLoginTypeCustomAuth;
            default:
                return null;
        }
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkLoginType valueOf(int i16) {
        return forNumber(i16);
    }
}
