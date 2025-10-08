package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum IlinkCryptoAlgo implements h {
    kIlinkNoCrypto(0),
    kIlinkSession(1),
    kIlinkHybridEcdh(2),
    kIlinkEcdh(3);

    public static final int kIlinkEcdh_VALUE = 3;
    public static final int kIlinkHybridEcdh_VALUE = 2;
    public static final int kIlinkNoCrypto_VALUE = 0;
    public static final int kIlinkSession_VALUE = 1;
    public final int value;

    IlinkCryptoAlgo(int i16) {
        this.value = i16;
    }

    public static IlinkCryptoAlgo forNumber(int i16) {
        if (i16 == 0) {
            return kIlinkNoCrypto;
        }
        if (i16 == 1) {
            return kIlinkSession;
        }
        if (i16 == 2) {
            return kIlinkHybridEcdh;
        }
        if (i16 != 3) {
            return null;
        }
        return kIlinkEcdh;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkCryptoAlgo valueOf(int i16) {
        return forNumber(i16);
    }
}
