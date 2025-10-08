package com.tencent.ilink.network;

import com.tencent.mm.protobuf.h;

/* loaded from: classes8.dex */
public enum ResourceRequestScene implements h {
    kNormal(0),
    kBatch(1),
    kPeriod(2),
    kSpecified(3);

    public static final int kBatch_VALUE = 1;
    public static final int kNormal_VALUE = 0;
    public static final int kPeriod_VALUE = 2;
    public static final int kSpecified_VALUE = 3;
    public final int value;

    ResourceRequestScene(int i16) {
        this.value = i16;
    }

    public static ResourceRequestScene forNumber(int i16) {
        if (i16 == 0) {
            return kNormal;
        }
        if (i16 == 1) {
            return kBatch;
        }
        if (i16 == 2) {
            return kPeriod;
        }
        if (i16 != 3) {
            return null;
        }
        return kSpecified;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.value;
    }

    public static ResourceRequestScene valueOf(int i16) {
        return forNumber(i16);
    }
}
