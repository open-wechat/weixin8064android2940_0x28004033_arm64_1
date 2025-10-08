package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.h;

/* loaded from: classes8.dex */
public enum IlinkLoginQrCodeStatus implements h {
    kLoginQrCodeStatus_NoScan(0),
    kLoginQrCodeStatus_Scanned(1),
    kLoginQrCodeStatus_Confirmed(2),
    kLoginQrCodeStatus_Canceled(3),
    kLoginQrCodeStatus_Expired(4);

    public static final int kLoginQrCodeStatus_Canceled_VALUE = 3;
    public static final int kLoginQrCodeStatus_Confirmed_VALUE = 2;
    public static final int kLoginQrCodeStatus_Expired_VALUE = 4;
    public static final int kLoginQrCodeStatus_NoScan_VALUE = 0;
    public static final int kLoginQrCodeStatus_Scanned_VALUE = 1;
    public final int value;

    IlinkLoginQrCodeStatus(int i16) {
        this.value = i16;
    }

    public static IlinkLoginQrCodeStatus forNumber(int i16) {
        if (i16 == 0) {
            return kLoginQrCodeStatus_NoScan;
        }
        if (i16 == 1) {
            return kLoginQrCodeStatus_Scanned;
        }
        if (i16 == 2) {
            return kLoginQrCodeStatus_Confirmed;
        }
        if (i16 == 3) {
            return kLoginQrCodeStatus_Canceled;
        }
        if (i16 != 4) {
            return null;
        }
        return kLoginQrCodeStatus_Expired;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkLoginQrCodeStatus valueOf(int i16) {
        return forNumber(i16);
    }
}
