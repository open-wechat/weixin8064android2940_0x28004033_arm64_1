package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes8.dex */
public enum IlinkAppAuthFlag implements h {
    kIlinkAppNoSessionEncrypt(1);

    public static final int kIlinkAppNoSessionEncrypt_VALUE = 1;
    public final int value;

    IlinkAppAuthFlag(int i16) {
        this.value = i16;
    }

    public static IlinkAppAuthFlag forNumber(int i16) {
        if (i16 != 1) {
            return null;
        }
        return kIlinkAppNoSessionEncrypt;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkAppAuthFlag valueOf(int i16) {
        return forNumber(i16);
    }
}
