package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes8.dex */
public enum IlinkCdnDownloadMode implements h {
    kModeStorage(0),
    kModeStreaming(1),
    kModePreload(2),
    kModeQueryInfo(3);

    public static final int kModePreload_VALUE = 2;
    public static final int kModeQueryInfo_VALUE = 3;
    public static final int kModeStorage_VALUE = 0;
    public static final int kModeStreaming_VALUE = 1;
    public final int value;

    IlinkCdnDownloadMode(int i16) {
        this.value = i16;
    }

    public static IlinkCdnDownloadMode forNumber(int i16) {
        if (i16 == 0) {
            return kModeStorage;
        }
        if (i16 == 1) {
            return kModeStreaming;
        }
        if (i16 == 2) {
            return kModePreload;
        }
        if (i16 != 3) {
            return null;
        }
        return kModeQueryInfo;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkCdnDownloadMode valueOf(int i16) {
        return forNumber(i16);
    }
}
