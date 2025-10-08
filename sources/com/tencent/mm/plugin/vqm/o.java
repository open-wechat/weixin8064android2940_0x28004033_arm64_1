package com.tencent.mm.plugin.vqm;

/* loaded from: classes14.dex */
public enum o implements com.tencent.mm.protobuf.h {
    VQMProfileInfoCommonRoomTypeNull(0),
    VQMProfileInfoCommonRoomTypeVoice(10001),
    VQMProfileInfoCommonRoomTypeVideo(10002),
    VQMProfileInfoCommonRoomTypeUnknown(19999);


    /* renamed from: d, reason: collision with root package name */
    public final int f167410d;

    o(int i16) {
        this.f167410d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f167410d;
    }
}
