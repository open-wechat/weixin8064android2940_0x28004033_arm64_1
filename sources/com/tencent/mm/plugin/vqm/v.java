package com.tencent.mm.plugin.vqm;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes14.dex */
public enum v implements com.tencent.mm.protobuf.h {
    VQMProfileInfoNotificationAuthorizationStatusNull(0),
    VQMProfileInfoNotificationAuthorizationStatusNotDetermined(10000),
    VQMProfileInfoNotificationAuthorizationStatusDenied(10001),
    VQMProfileInfoNotificationAuthorizationStatusAuthorized(10002),
    VQMProfileInfoNotificationAuthorizationStatusProvisional(CodecError.CONFIG_SURFACE_NULL),
    VQMProfileInfoNotificationAuthorizationStatusEphemeral(CodecError.CONFIG_SURFACE_NOT_VALID);


    /* renamed from: d, reason: collision with root package name */
    public final int f167491d;

    v(int i16) {
        this.f167491d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f167491d;
    }
}
