package com.tencent.ilink.base;

import com.tencent.mm.protobuf.h;

/* loaded from: classes.dex */
public enum IlinkDomainType implements h {
    ILINK_DOMAIN_WEIXIN_COM(0),
    ILINK_DOMAIN_IOT_TENCENT_COM(1),
    ILINK_DOMAIN_WECHATPAY_CN(2);

    public static final int ILINK_DOMAIN_IOT_TENCENT_COM_VALUE = 1;
    public static final int ILINK_DOMAIN_WECHATPAY_CN_VALUE = 2;
    public static final int ILINK_DOMAIN_WEIXIN_COM_VALUE = 0;
    public final int value;

    IlinkDomainType(int i16) {
        this.value = i16;
    }

    public static IlinkDomainType forNumber(int i16) {
        if (i16 == 0) {
            return ILINK_DOMAIN_WEIXIN_COM;
        }
        if (i16 == 1) {
            return ILINK_DOMAIN_IOT_TENCENT_COM;
        }
        if (i16 != 2) {
            return null;
        }
        return ILINK_DOMAIN_WECHATPAY_CN;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkDomainType valueOf(int i16) {
        return forNumber(i16);
    }
}
