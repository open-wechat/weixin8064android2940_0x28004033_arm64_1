package com.tencent.mm.plugin.vqm;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes8.dex */
public enum s implements com.tencent.mm.protobuf.h {
    VQMProfileInfoMatrixThermalStateNull(0),
    VQMProfileInfoMatrixThermalStateNominal(10000),
    VQMProfileInfoMatrixThermalStateFair(10001),
    VQMProfileInfoMatrixThermalStateSerious(10002),
    VQMProfileInfoMatrixThermalStateCritical(CodecError.CONFIG_SURFACE_NULL);


    /* renamed from: d, reason: collision with root package name */
    public final int f167465d;

    s(int i16) {
        this.f167465d = i16;
    }

    public static s a(int i16) {
        if (i16 == 0) {
            return VQMProfileInfoMatrixThermalStateNull;
        }
        switch (i16) {
            case 10000:
                return VQMProfileInfoMatrixThermalStateNominal;
            case 10001:
                return VQMProfileInfoMatrixThermalStateFair;
            case 10002:
                return VQMProfileInfoMatrixThermalStateSerious;
            case CodecError.CONFIG_SURFACE_NULL /* 10003 */:
                return VQMProfileInfoMatrixThermalStateCritical;
            default:
                return null;
        }
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f167465d;
    }
}
