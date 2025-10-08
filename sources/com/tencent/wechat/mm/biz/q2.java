package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public enum q2 implements com.tencent.mm.protobuf.h {
    TAB_TYPE_NONE(0),
    TAB_TYPE_FOLLOW(1),
    TAB_TYPE_RECOMMEND(2),
    TAB_TYPE_MACHINE(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f203444d;

    q2(int i16) {
        this.f203444d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f203444d;
    }
}
