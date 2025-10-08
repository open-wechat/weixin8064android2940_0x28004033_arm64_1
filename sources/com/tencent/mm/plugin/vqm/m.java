package com.tencent.mm.plugin.vqm;

/* loaded from: classes14.dex */
public enum m implements com.tencent.mm.protobuf.h {
    VQMProfileInfoCommonKernalNull(0),
    VQMProfileInfoCommonKernalNormal(10000),
    VQMProfileInfoCommonKernalIlink(10001);


    /* renamed from: d, reason: collision with root package name */
    public final int f167387d;

    m(int i16) {
        this.f167387d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f167387d;
    }
}
