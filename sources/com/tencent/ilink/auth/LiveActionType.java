package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.h;

/* loaded from: classes8.dex */
public enum LiveActionType implements h {
    ENUM_EYE_BLINK(0),
    ENUM_HEAD_SHAKE(1),
    ENUM_MOUTH_OPEN(2);

    public static final int ENUM_EYE_BLINK_VALUE = 0;
    public static final int ENUM_HEAD_SHAKE_VALUE = 1;
    public static final int ENUM_MOUTH_OPEN_VALUE = 2;
    public final int value;

    LiveActionType(int i16) {
        this.value = i16;
    }

    public static LiveActionType forNumber(int i16) {
        if (i16 == 0) {
            return ENUM_EYE_BLINK;
        }
        if (i16 == 1) {
            return ENUM_HEAD_SHAKE;
        }
        if (i16 != 2) {
            return null;
        }
        return ENUM_MOUTH_OPEN;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static LiveActionType valueOf(int i16) {
        return forNumber(i16);
    }
}
