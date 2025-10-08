package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes8.dex */
public enum H5TransferReqType implements h {
    kH5TransferReqType_UnKnown(0),
    kH5TransferReqType_Weixin(1),
    kH5TransferReqType_ILink(2);

    public static final int kH5TransferReqType_ILink_VALUE = 2;
    public static final int kH5TransferReqType_UnKnown_VALUE = 0;
    public static final int kH5TransferReqType_Weixin_VALUE = 1;
    public final int value;

    H5TransferReqType(int i16) {
        this.value = i16;
    }

    public static H5TransferReqType forNumber(int i16) {
        if (i16 == 0) {
            return kH5TransferReqType_UnKnown;
        }
        if (i16 == 1) {
            return kH5TransferReqType_Weixin;
        }
        if (i16 != 2) {
            return null;
        }
        return kH5TransferReqType_ILink;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static H5TransferReqType valueOf(int i16) {
        return forNumber(i16);
    }
}
