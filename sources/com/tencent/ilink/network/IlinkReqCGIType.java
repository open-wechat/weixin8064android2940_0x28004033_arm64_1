package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum IlinkReqCGIType implements h {
    kIlinkCGITypeDirect(0),
    kIlinkCGITypeH5Transfer(1);

    public static final int kIlinkCGITypeDirect_VALUE = 0;
    public static final int kIlinkCGITypeH5Transfer_VALUE = 1;
    public final int value;

    IlinkReqCGIType(int i16) {
        this.value = i16;
    }

    public static IlinkReqCGIType forNumber(int i16) {
        if (i16 == 0) {
            return kIlinkCGITypeDirect;
        }
        if (i16 != 1) {
            return null;
        }
        return kIlinkCGITypeH5Transfer;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkReqCGIType valueOf(int i16) {
        return forNumber(i16);
    }
}
