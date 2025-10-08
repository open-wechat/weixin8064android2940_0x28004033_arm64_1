package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum IlinkNetType implements h {
    kIlinkShortlink(0),
    kIlinkLonglink(1);

    public static final int kIlinkLonglink_VALUE = 1;
    public static final int kIlinkShortlink_VALUE = 0;
    public final int value;

    IlinkNetType(int i16) {
        this.value = i16;
    }

    public static IlinkNetType forNumber(int i16) {
        if (i16 == 0) {
            return kIlinkShortlink;
        }
        if (i16 != 1) {
            return null;
        }
        return kIlinkLonglink;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkNetType valueOf(int i16) {
        return forNumber(i16);
    }
}
