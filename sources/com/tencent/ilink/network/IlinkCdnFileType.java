package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes.dex */
public enum IlinkCdnFileType implements h {
    kMediaTypeFile(5),
    kMediaTypeAppImageStorage(20304);

    public static final int kMediaTypeAppImageStorage_VALUE = 20304;
    public static final int kMediaTypeFile_VALUE = 5;
    public final int value;

    IlinkCdnFileType(int i16) {
        this.value = i16;
    }

    public static IlinkCdnFileType forNumber(int i16) {
        if (i16 == 5) {
            return kMediaTypeFile;
        }
        if (i16 != 20304) {
            return null;
        }
        return kMediaTypeAppImageStorage;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkCdnFileType valueOf(int i16) {
        return forNumber(i16);
    }
}
