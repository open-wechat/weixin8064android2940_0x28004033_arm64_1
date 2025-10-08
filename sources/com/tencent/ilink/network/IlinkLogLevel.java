package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum IlinkLogLevel implements h {
    kIlinkLogLevelVerbose(0),
    kIlinkLogLevelDebug(1),
    kIlinkLogLevelInfo(2),
    kIlinkLogLevelWarn(3),
    kIlinkLogLevelError(4),
    kIlinkLogLevelFatal(5),
    kIlinkLogLevelNone(6);

    public static final int kIlinkLogLevelDebug_VALUE = 1;
    public static final int kIlinkLogLevelError_VALUE = 4;
    public static final int kIlinkLogLevelFatal_VALUE = 5;
    public static final int kIlinkLogLevelInfo_VALUE = 2;
    public static final int kIlinkLogLevelNone_VALUE = 6;
    public static final int kIlinkLogLevelVerbose_VALUE = 0;
    public static final int kIlinkLogLevelWarn_VALUE = 3;
    public final int value;

    IlinkLogLevel(int i16) {
        this.value = i16;
    }

    public static IlinkLogLevel forNumber(int i16) {
        switch (i16) {
            case 0:
                return kIlinkLogLevelVerbose;
            case 1:
                return kIlinkLogLevelDebug;
            case 2:
                return kIlinkLogLevelInfo;
            case 3:
                return kIlinkLogLevelWarn;
            case 4:
                return kIlinkLogLevelError;
            case 5:
                return kIlinkLogLevelFatal;
            case 6:
                return kIlinkLogLevelNone;
            default:
                return null;
        }
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkLogLevel valueOf(int i16) {
        return forNumber(i16);
    }
}
