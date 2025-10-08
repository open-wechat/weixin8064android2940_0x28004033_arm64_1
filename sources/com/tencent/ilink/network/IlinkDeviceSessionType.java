package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes.dex */
public enum IlinkDeviceSessionType implements h {
    kIlinkDeviceAuth(0),
    kIlinkDeviceGetSession(1);

    public static final int kIlinkDeviceAuth_VALUE = 0;
    public static final int kIlinkDeviceGetSession_VALUE = 1;
    public final int value;

    IlinkDeviceSessionType(int i16) {
        this.value = i16;
    }

    public static IlinkDeviceSessionType forNumber(int i16) {
        if (i16 == 0) {
            return kIlinkDeviceAuth;
        }
        if (i16 != 1) {
            return null;
        }
        return kIlinkDeviceGetSession;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkDeviceSessionType valueOf(int i16) {
        return forNumber(i16);
    }
}
