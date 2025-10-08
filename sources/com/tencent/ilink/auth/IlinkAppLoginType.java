package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.h;

/* loaded from: classes.dex */
public enum IlinkAppLoginType implements h {
    kILinkAppLoginType_WxPay(1),
    kILinkAppLoginType_WxBase(2),
    kILinkAppLoginType_WxOAuth(4);

    public static final int kILinkAppLoginType_WxBase_VALUE = 2;
    public static final int kILinkAppLoginType_WxOAuth_VALUE = 4;
    public static final int kILinkAppLoginType_WxPay_VALUE = 1;
    public final int value;

    IlinkAppLoginType(int i16) {
        this.value = i16;
    }

    public static IlinkAppLoginType forNumber(int i16) {
        if (i16 == 1) {
            return kILinkAppLoginType_WxPay;
        }
        if (i16 == 2) {
            return kILinkAppLoginType_WxBase;
        }
        if (i16 != 4) {
            return null;
        }
        return kILinkAppLoginType_WxOAuth;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkAppLoginType valueOf(int i16) {
        return forNumber(i16);
    }
}
