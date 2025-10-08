package com.tencent.wechat.mm.biz;

/* loaded from: classes12.dex */
public enum p0 implements com.tencent.mm.protobuf.h {
    ModeHide(0),
    ModeLiveEnd(1),
    ModeLiving(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f203380d;

    p0(int i16) {
        this.f203380d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f203380d;
    }
}
