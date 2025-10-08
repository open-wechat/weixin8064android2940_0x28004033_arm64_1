package com.tencent.wechat.mm.brand_service;

/* loaded from: classes4.dex */
public enum r0 implements com.tencent.mm.protobuf.h {
    TAB_TYPE_NONE(0),
    TAB_TYPE_FOLLOW(1),
    TAB_TYPE_RECOMMEND(2),
    TAB_TYPE_MACHINE(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f204013d;

    r0(int i16) {
        this.f204013d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f204013d;
    }
}
