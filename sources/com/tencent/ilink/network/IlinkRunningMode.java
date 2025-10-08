package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum IlinkRunningMode implements h {
    kIlinkDeviceMode(0),
    kIlinkAppMode(1);

    public static final int kIlinkAppMode_VALUE = 1;
    public static final int kIlinkDeviceMode_VALUE = 0;
    public final int value;

    IlinkRunningMode(int i16) {
        this.value = i16;
    }

    public static IlinkRunningMode forNumber(int i16) {
        if (i16 == 0) {
            return kIlinkDeviceMode;
        }
        if (i16 != 1) {
            return null;
        }
        return kIlinkAppMode;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkRunningMode valueOf(int i16) {
        return forNumber(i16);
    }
}
