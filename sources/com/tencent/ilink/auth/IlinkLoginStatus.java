package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum IlinkLoginStatus implements h {
    kIlinkLoginUnknown(-1),
    kIlinkLoginSuccess(0),
    kIlinkRequireManualLogin(1),
    kIlinkRequireAutoLogin(2);

    public static final int kIlinkLoginSuccess_VALUE = 0;
    public static final int kIlinkLoginUnknown_VALUE = -1;
    public static final int kIlinkRequireAutoLogin_VALUE = 2;
    public static final int kIlinkRequireManualLogin_VALUE = 1;
    public final int value;

    IlinkLoginStatus(int i16) {
        this.value = i16;
    }

    public static IlinkLoginStatus forNumber(int i16) {
        if (i16 == -1) {
            return kIlinkLoginUnknown;
        }
        if (i16 == 0) {
            return kIlinkLoginSuccess;
        }
        if (i16 == 1) {
            return kIlinkRequireManualLogin;
        }
        if (i16 != 2) {
            return null;
        }
        return kIlinkRequireAutoLogin;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkLoginStatus valueOf(int i16) {
        return forNumber(i16);
    }
}
