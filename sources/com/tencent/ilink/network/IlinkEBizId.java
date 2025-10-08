package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes.dex */
public enum IlinkEBizId implements h {
    kBizSns(3);

    public static final int kBizSns_VALUE = 3;
    public final int value;

    IlinkEBizId(int i16) {
        this.value = i16;
    }

    public static IlinkEBizId forNumber(int i16) {
        if (i16 != 3) {
            return null;
        }
        return kBizSns;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkEBizId valueOf(int i16) {
        return forNumber(i16);
    }
}
