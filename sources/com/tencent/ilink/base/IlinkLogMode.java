package com.tencent.ilink.base;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum IlinkLogMode implements h {
    kIlinkLogModeSync(0),
    kIlinkLogModeAsync(1);

    public static final int kIlinkLogModeAsync_VALUE = 1;
    public static final int kIlinkLogModeSync_VALUE = 0;
    public final int value;

    IlinkLogMode(int i16) {
        this.value = i16;
    }

    public static IlinkLogMode forNumber(int i16) {
        if (i16 == 0) {
            return kIlinkLogModeSync;
        }
        if (i16 != 1) {
            return null;
        }
        return kIlinkLogModeAsync;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkLogMode valueOf(int i16) {
        return forNumber(i16);
    }
}
