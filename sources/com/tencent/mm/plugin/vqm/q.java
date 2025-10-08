package com.tencent.mm.plugin.vqm;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes14.dex */
public enum q implements com.tencent.mm.protobuf.h {
    VQMProfileInfoMatrixBatteryStateNull(0),
    VQMProfileInfoMatrixBatteryStateUnplugged(10001),
    VQMProfileInfoMatrixBatteryStateCharging(10002),
    VQMProfileInfoMatrixBatteryStateFull(CodecError.CONFIG_SURFACE_NULL);


    /* renamed from: d, reason: collision with root package name */
    public final int f167437d;

    q(int i16) {
        this.f167437d = i16;
    }

    public static q a(int i16) {
        if (i16 == 0) {
            return VQMProfileInfoMatrixBatteryStateNull;
        }
        switch (i16) {
            case 10001:
                return VQMProfileInfoMatrixBatteryStateUnplugged;
            case 10002:
                return VQMProfileInfoMatrixBatteryStateCharging;
            case CodecError.CONFIG_SURFACE_NULL /* 10003 */:
                return VQMProfileInfoMatrixBatteryStateFull;
            default:
                return null;
        }
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f167437d;
    }
}
