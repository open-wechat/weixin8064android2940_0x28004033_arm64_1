package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum CloudCgiType implements h {
    kAuthRequest(1),
    kTransferRequest(2);

    public static final int kAuthRequest_VALUE = 1;
    public static final int kTransferRequest_VALUE = 2;
    public final int value;

    CloudCgiType(int i16) {
        this.value = i16;
    }

    public static CloudCgiType forNumber(int i16) {
        if (i16 == 1) {
            return kAuthRequest;
        }
        if (i16 != 2) {
            return null;
        }
        return kTransferRequest;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static CloudCgiType valueOf(int i16) {
        return forNumber(i16);
    }
}
