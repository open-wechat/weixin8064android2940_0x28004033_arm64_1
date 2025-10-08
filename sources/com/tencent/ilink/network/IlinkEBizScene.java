package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes14.dex */
public enum IlinkEBizScene implements h {
    kC2CScene(0),
    kAppScene(2);

    public static final int kAppScene_VALUE = 2;
    public static final int kC2CScene_VALUE = 0;
    public final int value;

    IlinkEBizScene(int i16) {
        this.value = i16;
    }

    public static IlinkEBizScene forNumber(int i16) {
        if (i16 == 0) {
            return kC2CScene;
        }
        if (i16 != 2) {
            return null;
        }
        return kAppScene;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static IlinkEBizScene valueOf(int i16) {
        return forNumber(i16);
    }
}
