package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum IlinkContentType implements h {
    kIlinkContentTypeDefault(0),
    kIlinkContentTypeProtobuf(1),
    kIlinkContentTypeJson(2);

    public static final int kIlinkContentTypeDefault_VALUE = 0;
    public static final int kIlinkContentTypeJson_VALUE = 2;
    public static final int kIlinkContentTypeProtobuf_VALUE = 1;
    public final int value;

    IlinkContentType(int i16) {
        this.value = i16;
    }

    public static IlinkContentType forNumber(int i16) {
        if (i16 == 0) {
            return kIlinkContentTypeDefault;
        }
        if (i16 == 1) {
            return kIlinkContentTypeProtobuf;
        }
        if (i16 != 2) {
            return null;
        }
        return kIlinkContentTypeJson;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkContentType valueOf(int i16) {
        return forNumber(i16);
    }
}
