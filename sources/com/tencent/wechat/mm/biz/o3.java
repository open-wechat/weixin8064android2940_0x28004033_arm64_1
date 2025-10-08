package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public enum o3 implements com.tencent.mm.protobuf.h {
    kDefault(0),
    kOpen(1),
    kClose(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f203375d;

    o3(int i16) {
        this.f203375d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f203375d;
    }
}
