package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes.dex */
public enum IlinkPullLogNetType implements h {
    kIlinkLan(0),
    kIlinkAny(1);

    public static final int kIlinkAny_VALUE = 1;
    public static final int kIlinkLan_VALUE = 0;
    public final int value;

    IlinkPullLogNetType(int i16) {
        this.value = i16;
    }

    public static IlinkPullLogNetType forNumber(int i16) {
        if (i16 == 0) {
            return kIlinkLan;
        }
        if (i16 != 1) {
            return null;
        }
        return kIlinkAny;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkPullLogNetType valueOf(int i16) {
        return forNumber(i16);
    }
}
