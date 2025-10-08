package com.tencent.mm.plugin.vqm;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes8.dex */
public enum k implements com.tencent.mm.protobuf.h {
    VQMProfileInfoAudioDeviceTypeNull(0),
    VQMProfileInfoAudioDeviceTypeSpeaker(10001),
    VQMProfileInfoAudioDeviceTypeEarpiece(10002),
    VQMProfileInfoAudioDeviceTypeHeadset(CodecError.CONFIG_SURFACE_NULL),
    VQMProfileInfoAudioDeviceTypeBluetooth(CodecError.CONFIG_SURFACE_NOT_VALID);


    /* renamed from: d, reason: collision with root package name */
    public final int f167362d;

    k(int i16) {
        this.f167362d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f167362d;
    }
}
