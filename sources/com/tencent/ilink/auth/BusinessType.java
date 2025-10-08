package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum BusinessType implements h {
    kBusinessTypeUnknown(-1),
    kBusinessTypeWxBase(0),
    kBusinessTypeWxPay(1);

    public static final int kBusinessTypeUnknown_VALUE = -1;
    public static final int kBusinessTypeWxBase_VALUE = 0;
    public static final int kBusinessTypeWxPay_VALUE = 1;
    public final int value;

    BusinessType(int i16) {
        this.value = i16;
    }

    public static BusinessType forNumber(int i16) {
        if (i16 == -1) {
            return kBusinessTypeUnknown;
        }
        if (i16 == 0) {
            return kBusinessTypeWxBase;
        }
        if (i16 != 1) {
            return null;
        }
        return kBusinessTypeWxPay;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static BusinessType valueOf(int i16) {
        return forNumber(i16);
    }
}
